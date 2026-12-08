/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto;

/**
 *
 * @author aless
 */
public class Auditorio {
    private String[] asistentes10AM;
    private int cont10AM;
    private String[] asistentes3PM;
    private int cont3PM;

    public Auditorio() {
        this.asistentes10AM = new String[50];
        this.cont10AM = 0;
        this.asistentes3PM = new String[50];
        this.cont3PM = 0;
    }

    public boolean reservarAuditorio(int sesion, String idEmpleado) {
        // Si la sesión es 0 se reserva a las 10am, si es 1 a las 3pm
        if (sesion == 0) {
            //Se verifica que el aforo esté en lo permitido.
            if (cont10AM >= 50) {
                return false;
            }
            for (int i = 0; i < cont10AM; i++) {
                if (asistentes10AM[i].equals(idEmpleado)) {
                    return false;
                }
            }
            asistentes10AM[cont10AM] = idEmpleado;
            cont10AM++;
            return true;
        } else {
            if (cont3PM >= 50) {
                return false;
            }
            for (int i = 0; i < cont3PM; i++) {
                if (asistentes3PM[i].equals(idEmpleado)) {
                    return false;
                }
            }
            asistentes3PM[cont3PM] = idEmpleado;
            cont3PM++;
            return true;
        }
    }

    public boolean liberarAuditorio(int sesion, String idEmpleado) {
        if (sesion == 0) {
            for (int i = 0; i < cont10AM; i++) {
                if (asistentes10AM[i].equals(idEmpleado)) {
                    for (int j = i; j < cont10AM - 1; j++) {
                        asistentes10AM[j] = asistentes10AM[j + 1];
                    }
                    asistentes10AM[cont10AM - 1] = null;
                    cont10AM--;
                    return true;
                }
            }
        } else {
            for (int i = 0; i < cont3PM; i++) {
                if (asistentes3PM[i].equals(idEmpleado)) {
                    for (int j = i; j < cont3PM - 1; j++) {
                        asistentes3PM[j] = asistentes3PM[j + 1];
                    }
                    asistentes3PM[cont3PM - 1] = null;
                    cont3PM--;
                    return true;
                }
            }
        }
        return false;
    }

    public int getCont10AM() {
        return cont10AM;
    }

    public int getCont3PM() {
        return cont3PM;
    }

    public String[] getAsistentes10AM() {
        return asistentes10AM;
    }

    public String[] getAsistentes3PM() {
        return asistentes3PM;
    }
}
