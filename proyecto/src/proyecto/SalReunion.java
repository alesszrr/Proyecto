/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto;

/**
 *
 * @author aless
 */
public class SalReunion {
    private String[] nombresSalas;
    private int[] capacidadesSalas;
    private String[] idEmpleadoSalas;
    private int[] personasAsignadasSalas;

    // Cubiculos privados: 4 cubiculos x 9 turnos (9am a 6pm -> 9,10,11,12,13,14,15,16,17)
    private String[][] reservasCubiculos;
    private int cantidadCubiculos;

    public SalReunion() {
        this.nombresSalas = new String[]{"Sala Ejecutiva A", "Sala Reuniones B", "Sala Clientes C", "Sala Conferencias D"};
        this.capacidadesSalas = new int[]{5, 10, 15, 20};
        this.idEmpleadoSalas = new String[]{"", "", "", ""};
        this.personasAsignadasSalas = new int[]{0, 0, 0, 0};

        this.cantidadCubiculos = 4;
        this.reservasCubiculos = new String[10][9]; // Maximo 10 cubiculos modificables, 9 horas
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 9; j++) {
                this.reservasCubiculos[i][j] = "";
            }
        }
    }

    public boolean reservarSala(int indiceSala, String idEmpleado, int cantidadPersonas) {
        if (indiceSala < 0 || indiceSala >= nombresSalas.length) {
            return false;
        }
        //Si la sala ya tiene id asignado (no tiene campo vacío) devuelve falso.
        if (!idEmpleadoSalas[indiceSala].equals("")) {
            return false;
        }
        //Verifica que la cantidad de personas sea válida y dentro del rango permitido.
        if (cantidadPersonas <= 0 || cantidadPersonas > capacidadesSalas[indiceSala]) {
            return false;
        }
        //Reserva la sala.
        idEmpleadoSalas[indiceSala] = idEmpleado;
        personasAsignadasSalas[indiceSala] = cantidadPersonas;
        return true;
    }

    //Hace lo mismo que el método de arriba pero libera en vez de llenar xd
    public boolean liberarSala(int indiceSala) {
        if (indiceSala < 0 || indiceSala >= nombresSalas.length) {
            return false;
        }
        if (idEmpleadoSalas[indiceSala].equals("")) {
            return false;
        }
        idEmpleadoSalas[indiceSala] = "";
        personasAsignadasSalas[indiceSala] = 0;
        return true;
    }

    public void modificarCapacidadSala(int indiceSala, int nuevaCapacidad) {
        //Se verifica que el número nuevo de capacidad sea válido.
        if (indiceSala >= 0 && indiceSala < capacidadesSalas.length && nuevaCapacidad > 0) {
            capacidadesSalas[indiceSala] = nuevaCapacidad;
        }
    }

    public boolean reservarCubiculo(int indiceCubiculo, int indiceHora, String idEmpleado) {
        //Se verifica que el index y la hora sean correctos.
        if (indiceCubiculo < 0 || indiceCubiculo >= cantidadCubiculos || indiceHora < 0 || indiceHora >= 9) {
            return false;
        }
        //Verifica que sea un espacio vacío, de lo contrario ya está reservado.
        if (!reservasCubiculos[indiceCubiculo][indiceHora].equals("")) {
            return false;
        }
        reservasCubiculos[indiceCubiculo][indiceHora] = idEmpleado;
        return true;
    }

    //Hace esencialmente lo mismo que el método de arriba pero libera espacios en vez de reservarlos.
    public boolean liberarCubiculo(int indiceCubiculo, int indiceHora) {
        if (indiceCubiculo < 0 || indiceCubiculo >= cantidadCubiculos || indiceHora < 0 || indiceHora >= 9) {
            return false;
        }
        if (reservasCubiculos[indiceCubiculo][indiceHora].equals("")) {
            return false;
        }
        reservasCubiculos[indiceCubiculo][indiceHora] = "";
        return true;
    }

    //Modifica la cantidad de cubículos activos están habilitados.
    public void modificarCantidadCubiculos(int nuevaCantidad) {
        if (nuevaCantidad >= 1 && nuevaCantidad <= 10) {
            this.cantidadCubiculos = nuevaCantidad;
        }
    }

    public String[] getNombresSalas() {
        return nombresSalas;
    }

    public int[] getCapacidadesSalas() {
        return capacidadesSalas;
    }

    public String[] getIdEmpleadoSalas() {
        return idEmpleadoSalas;
    }

    public int[] getPersonasAsignadasSalas() {
        return personasAsignadasSalas;
    }

    public String[][] getReservasCubiculos() {
        return reservasCubiculos;
    }

    public int getCantidadCubiculos() {
        return cantidadCubiculos;
    }
}