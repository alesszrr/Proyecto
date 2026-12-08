/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto;

/**
 *
 * @author aless
 */
public class EspaciRecreacion {
    // Mesas: 0 = Ping-Pong, 1 = Billar (16 turnos de 30 min: 9:00 a 17:00)
    private String[][] reservasMesas;

    // Canchas: 0=Futbol 1 (12), 1=Futbol 2 (12), 2=Baloncesto (10), 3=Tenis 1 (2), 4=Tenis 2 (2)
    private String[] nombresCanchas;
    private int[] capacidadCanchas;
    private String[][] jugadoresCanchas;
    private int[] inscritosCanchas;

    public EspaciRecreacion() {
        this.reservasMesas = new String[2][16];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 16; j++) {
                this.reservasMesas[i][j] = "";
            }
        }
        this.nombresCanchas = new String[]{"Fútbol 1", "Fútbol 2", "Baloncesto", "Tenis 1", "Tenis 2"};
        this.capacidadCanchas = new int[]{12, 12, 10, 2, 2};
        this.jugadoresCanchas = new String[5][12];
        this.inscritosCanchas = new int[]{0, 0, 0, 0, 0};
    }

    /**
     * El tipo mesa significa si es de billar o de ping pong, este primer IF mantiene el parametro entre 0 y 1/ El índice de Turno cuenta de 0 a 15 (16 turnos de 30m repartidos en el día)
     * Y va viendo si la matriz en ese espacio específico (turno) ya tiene una reservación.
    */
    public boolean reservarMesa(int tipoMesa, int indiceTurno, String idEmpleado) {
        if (tipoMesa < 0 || tipoMesa >= 2 || indiceTurno < 0 || indiceTurno >= 16) {
            return false;
        }
        // La matriz "reservarMesas" funciona con el id de empleado, por lo que si está el espacio en blanco significa que no está reservado, y si NO está en blanco si está ocupado.
        if (!reservasMesas[tipoMesa][indiceTurno].equals("")) {
            return false;
        }
        reservasMesas[tipoMesa][indiceTurno] = idEmpleado;
        return true;
    }

    /**
     * Hace esencialmente lo mismo que el método anterior, solo que en vez de reservar el espacio lo libera.
     */
    public boolean liberarMesa(int tipoMesa, int indiceTurno) {
        if (tipoMesa < 0 || tipoMesa >= 2 || indiceTurno < 0 || indiceTurno >= 16) {
            return false;
        }
        if (reservasMesas[tipoMesa][indiceTurno].equals("")) {
            return false;
        }
        reservasMesas[tipoMesa][indiceTurno] = "";
        return true;
    }

    public boolean reservarCancha(int indiceCancha, String idEmpleado) {
        if (indiceCancha < 0 || indiceCancha >= 5) {
            return false;
        }
        if (inscritosCanchas[indiceCancha] >= capacidadCanchas[indiceCancha]) {
            return false;
        }
        for (int i = 0; i < inscritosCanchas[indiceCancha]; i++) {
            if (jugadoresCanchas[indiceCancha][i].equals(idEmpleado)) {
                return false;
            }
        }
        jugadoresCanchas[indiceCancha][inscritosCanchas[indiceCancha]] = idEmpleado;
        inscritosCanchas[indiceCancha]++;
        return true;
    }

    public boolean liberarCancha(int indiceCancha, String idEmpleado) {
        if (indiceCancha < 0 || indiceCancha >= 5) {
            return false;
        }
        int total = inscritosCanchas[indiceCancha];
        for (int i = 0; i < total; i++) {
            if (jugadoresCanchas[indiceCancha][i].equals(idEmpleado)) {
                for (int j = i; j < total - 1; j++) {
                    jugadoresCanchas[indiceCancha][j] = jugadoresCanchas[indiceCancha][j + 1];
                }
                jugadoresCanchas[indiceCancha][total - 1] = null;
                inscritosCanchas[indiceCancha]--;
                return true;
            }
        }
        return false;
    }

    public String[][] getReservasMesas() {
        return reservasMesas;
    }

    public String[] getNombresCanchas() {
        return nombresCanchas;
    }

    public int[] getCapacidadCanchas() {
        return capacidadCanchas;
    }

    public String[][] getJugadoresCanchas() {
        return jugadoresCanchas;
    }

    public int[] getInscritosCanchas() {
        return inscritosCanchas;
    }
}
