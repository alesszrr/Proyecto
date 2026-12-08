/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto;

/**
 *
 * @author aless
 */
public class Piso {
    private String nivel;
    private int filas;
    private int columnas;
    private String[][] estadoMatriz; // "0" libre, "P" ocupado, "D" director, "E" discapacitado
    private String[][] tipoOriginal; // Guarda si el campo originalmente es normal ("0"), "D" o "E"
    private String[][] idEmpleadoMatriz;

    public Piso(String nivel, int filas, int columnas) {
        this.nivel = nivel;
        this.filas = filas;
        this.columnas = columnas;
        this.estadoMatriz = new String[filas][columnas];
        this.tipoOriginal = new String[filas][columnas];
        this.idEmpleadoMatriz = new String[filas][columnas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                this.estadoMatriz[i][j] = "0";
                this.tipoOriginal[i][j] = "0";
                this.idEmpleadoMatriz[i][j] = "";
            }
        }
    }

    // Marca celdas específicas como D o E, tanto en la matriz como en el atributo tipoOriginal.
    public void definirEspecial(int fila, int col, String tipo) {
        if (fila >= 0 && fila < filas && col >= 0 && col < columnas) {
            this.estadoMatriz[fila][col] = tipo;
            this.tipoOriginal[fila][col] = tipo;
        }
    }

    //Valida la asignación de espacios.
    public boolean asignarEspacio(int fila, int col, String idEmpleado, boolean esDirector, boolean esDiscapacitado) {
        //Valida que la coordenada exista.
        if (fila < 0 || fila >= filas || col < 0 || col >= columnas) {
            return false;
        }
        //Si el espacio está ocupado, o se intenta ocupar un espacio especial sin tener los requisitos, devuelve falso.
        String estadoActual = this.estadoMatriz[fila][col];
        if (estadoActual.equals("P")) {
            return false;
        }
        if (estadoActual.equals("D") && !esDirector) {
            return false;
        }
        if (estadoActual.equals("E") && !esDiscapacitado) {
            return false;
        }

        this.estadoMatriz[fila][col] = "P";
        this.idEmpleadoMatriz[fila][col] = idEmpleado;
        return true;
    }

    //Libera espacios ocupados.
    public boolean liberarEspacio(int fila, int col) {
        //Valida que la coordenada dentro de la matriz sea correcta.
        if (fila < 0 || fila >= filas || col < 0 || col >= columnas) {
            return false;
        }
        //Si el espacio está ocupado, lo libera, si no, devuelve falso.
        if (this.estadoMatriz[fila][col].equals("P")) {
            this.estadoMatriz[fila][col] = this.tipoOriginal[fila][col];
            this.idEmpleadoMatriz[fila][col] = "";
            return true;
        }
        return false;
    }

    public String getNivel() {
        return nivel;
    }

    public int getFilas() {
        return filas;
    }

    public int getColumnas() {
        return columnas;
    }

    public String[][] getEstadoMatriz() {
        return estadoMatriz;
    }

    public String[][] getIdEmpleadoMatriz() {
        return idEmpleadoMatriz;
    }
}