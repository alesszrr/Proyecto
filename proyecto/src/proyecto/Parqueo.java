/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto;

/**
 *
 * @author aless
 */
public class Parqueo {
    private Piso[] niveles;

    public Parqueo() {
        this.niveles = new Piso[3];
        // S1 (4x5), S2 (5x5), S3 (6x5)
        this.niveles[0] = new Piso("S1", 4, 5);
        this.niveles[1] = new Piso("S2", 5, 5);
        this.niveles[2] = new Piso("S3", 6, 5);

        configurarPredeterminados();
    }

    private void configurarPredeterminados() {
        // S1: 2 Directores y 3 Discapacitados
        niveles[0].definirEspecial(0, 0, "D");
        niveles[0].definirEspecial(3, 4, "D");
        niveles[0].definirEspecial(3, 0, "E");
        niveles[0].definirEspecial(3, 1, "E");
        niveles[0].definirEspecial(3, 2, "E");

        // S2: 1 Director y 3 Discapacitados
        niveles[1].definirEspecial(1, 1, "D");
        niveles[1].definirEspecial(4, 0, "E");
        niveles[1].definirEspecial(4, 1, "E");
        niveles[1].definirEspecial(4, 2, "E");

        // S3: 2 Directores y 3 Discapacitados
        niveles[2].definirEspecial(4, 2, "D");
        niveles[2].definirEspecial(5, 4, "D");
        niveles[2].definirEspecial(5, 0, "E");
        niveles[2].definirEspecial(5, 1, "E");
        niveles[2].definirEspecial(5, 2, "E");
    }

    public Piso[] getNiveles() {
        return niveles;
    }

    public String generarMapaTexto(Empleado[] empleados) {
        String[] letrasFilas = {"A", "B", "C", "D", "E", "F"};
        String texto = "";

        for (int n = 0; n < niveles.length; n++) {
            Piso p = niveles[n];
            texto += "=== Nivel " + p.getNivel() + " (" + p.getFilas() + "x" + p.getColumnas() + ") ===\n";
            texto += "    1 | 2 | 3 | 4 | 5\n";
            String[][] mat = p.getEstadoMatriz();
            String[][] ids = p.getIdEmpleadoMatriz();

            for (int i = 0; i < p.getFilas(); i++) {
                texto += letrasFilas[i] + " | ";
                for (int j = 0; j < p.getColumnas(); j++) {
                    texto += mat[i][j] + " | ";
                }
                texto += "\n";
            }

            // Mostrar nombres de empleados asignados en este nivel
            for (int i = 0; i < p.getFilas(); i++) {
                for (int j = 0; j < p.getColumnas(); j++) {
                    if (mat[i][j].equals("P")) {
                        String nombre = buscarNombreEmpleado(ids[i][j], empleados);
                        texto += "   -> [" + letrasFilas[i] + (j + 1) + "] Ocupado por: " + nombre + " (ID: " + ids[i][j] + ")\n";
                    }
                }
            }
            texto += "\n";
        }
        texto += "Leyenda: P=Ocupado | 0=Libre | D=Director | E=Discapacitados\n";
        return texto;
    }

    private String buscarNombreEmpleado(String id, Empleado[] empleados) {
        for (int i = 0; i < empleados.length; i++) {
            if (empleados[i] != null && empleados[i].getId().equals(id)) {
                return empleados[i].getNombre();
            }
        }
        return "Desconocido";
    }
}
