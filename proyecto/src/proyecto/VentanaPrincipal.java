/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class VentanaPrincipal extends JFrame {
    private Empleado[] empleados;
    private int totalEmpleados;
    private String[] historial;
    private int totalHistorial;

    private Parqueo parqueo;
    private SalReunion salReunion;
    private Auditorio auditorio;
    private EspaciRecreacion recreacion;

    private ParqueoCanvas2D canvasParqueo;
    private JTextArea areaPantalla;
    private JComboBox<String> comboEmpleados;

    public VentanaPrincipal() {
        this.empleados = new Empleado[50];
        this.totalEmpleados = 0;
        this.historial = new String[200];
        this.totalHistorial = 0;

        this.parqueo = new Parqueo();
        this.salReunion = new SalReunion();
        this.auditorio = new Auditorio();
        this.recreacion = new EspaciRecreacion();

        cargarDatosIniciales();
        inicializarUI();
        actualizarVistaGeneral();
    }

    private void cargarDatosIniciales() {
        agregarEmpleadoDirecto("E01", "Carlos Méndez (Director)", true);
        agregarEmpleadoDirecto("E02", "Laura Gómez (Directora)", true);
        agregarEmpleadoDirecto("E03", "Andrés Vargas", false);
        agregarEmpleadoDirecto("E04", "Sofía Castro", false);
        agregarEmpleadoDirecto("E05", "Diego Rojas", false);
        agregarEmpleadoDirecto("E06", "Valeria Mora", false);
        agregarEmpleadoDirecto("E07", "Javier Solís", false);
        agregarEmpleadoDirecto("E08", "Camila Navarro", false);
        registrarHistorial("Sistema iniciado con información pre-cargada de empleados y espacios.");
    }

    private void agregarEmpleadoDirecto(String id, String nombre, boolean director) {
        if (totalEmpleados < empleados.length) {
            empleados[totalEmpleados] = new Empleado(id, nombre, director);
            totalEmpleados++;
        }
    }

    private void registrarHistorial(String evento) {
        if (totalHistorial < historial.length) {
            historial[totalHistorial] = (totalHistorial + 1) + ". " + evento;
            totalHistorial++;
        }
    }

    private String buscarNombrePorId(String id) {
        for (int i = 0; i < totalEmpleados; i++) {
            if (empleados[i] != null && empleados[i].getId().equals(id)) {
                return empleados[i].getNombre();
            }
        }
        return id;
    }

    private int convertirLetraFila(String letra) {
        String[] letras = {"A", "B", "C", "D", "E", "F"};
        for (int i = 0; i < letras.length; i++) {
            if (letras[i].equalsIgnoreCase(letra)) {
                return i;
            }
        }
        return -1;
    }

    private Empleado obtenerEmpleadoSeleccionado() {
        int idx = comboEmpleados.getSelectedIndex();
        if (idx >= 0 && idx < totalEmpleados) {
            return empleados[idx];
        }
        return null;
    }

    private void actualizarComboEmpleados() {
        comboEmpleados.removeAllItems();
        for (int i = 0; i < totalEmpleados; i++) {
            if (empleados[i] != null) {
                comboEmpleados.addItem(empleados[i].getId() + " - " + empleados[i].getNombre());
            }
        }
    }

    private void inicializarUI() {
        setTitle("Gestión de Espacios Corporativos - Recepción");
        setSize(1040, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));
        getContentPane().setBackground(new Color(28, 33, 40));

        // Barra superior oscura
        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        panelSuperior.setBackground(new Color(24, 28, 34));

        JLabel lblEmp = new JLabel("Empleado activo:");
        lblEmp.setForeground(new Color(245, 184, 46));
        lblEmp.setFont(new Font("SansSerif", Font.BOLD, 12));
        panelSuperior.add(lblEmp);

        comboEmpleados = new JComboBox<String>();
        actualizarComboEmpleados();
        panelSuperior.add(comboEmpleados);

        JButton btnVistaGeneral = crearBotonEstilo("Resumen y Reservas");
        btnVistaGeneral.addActionListener(e -> actualizarVistaGeneral());
        panelSuperior.add(btnVistaGeneral);

        JButton btnHistorial = crearBotonEstilo("Historial de Acciones");
        btnHistorial.addActionListener(e -> mostrarHistorial());
        panelSuperior.add(btnHistorial);

        add(panelSuperior, BorderLayout.NORTH);

        // Panel central dividido: arriba Canvas 2D animado del parqueo, abajo consola de reservas/reportes
        JPanel panelCentral = new JPanel(new GridLayout(2, 1, 6, 6));
        panelCentral.setBackground(new Color(28, 33, 40));

        canvasParqueo = new ParqueoCanvas2D(parqueo);
        panelCentral.add(canvasParqueo);

        areaPantalla = new JTextArea();
        areaPantalla.setEditable(false);
        areaPantalla.setBackground(new Color(24, 28, 34));
        areaPantalla.setForeground(new Color(230, 235, 240));
        areaPantalla.setFont(new Font("Monospaced", Font.PLAIN, 12));
        panelCentral.add(new JScrollPane(areaPantalla));

        add(panelCentral, BorderLayout.CENTER);

        // Pestanas inferiores por modulo
        JTabbedPane pestanas = new JTabbedPane();
        pestanas.addTab("1. Parqueos (S1-S3)", crearPanelParqueos());
        pestanas.addTab("2. Salas y Cubículos", crearPanelSalasCubiculos());
        pestanas.addTab("3. Auditorio", crearPanelAuditorio());
        pestanas.addTab("4. Recreación", crearPanelRecreacion());
        pestanas.addTab("5. Catálogo Empleados", crearPanelCatalogoEmpleados());

        add(pestanas, BorderLayout.SOUTH);
    }

    private JButton crearBotonEstilo(String texto) {
        JButton btn = new JButton(texto);
        btn.setBackground(new Color(245, 184, 46));
        btn.setForeground(Color.BLACK);
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        return btn;
    }

    private JPanel crearPanelParqueos() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JComboBox<String> cbNivel = new JComboBox<String>(new String[]{"S1 (4x5)", "S2 (5x5)", "S3 (6x5)"});
        JTextField txtFila = new JTextField(2);
        JTextField txtCol = new JTextField(2);
        JCheckBox chkDiscap = new JCheckBox("Discapacitado");

        JButton btnAsignar = crearBotonEstilo("Asignar Espacio");
        JButton btnLiberar = new JButton("Liberar Espacio");
        JButton btnMapaTexto = new JButton("Listar Ocupación");

        cbNivel.addActionListener(e -> canvasParqueo.setNivelSeleccionado(cbNivel.getSelectedIndex()));

        p.add(new JLabel("Nivel:"));
        p.add(cbNivel);
        p.add(new JLabel("Fila (A-F):"));
        p.add(txtFila);
        p.add(new JLabel("Col (1-5):"));
        p.add(txtCol);
        p.add(chkDiscap);
        p.add(btnAsignar);
        p.add(btnLiberar);
        p.add(btnMapaTexto);

        btnMapaTexto.addActionListener(e -> areaPantalla.setText(parqueo.generarMapaTexto(empleados)));

        btnAsignar.addActionListener(e -> {
            Empleado emp = obtenerEmpleadoSeleccionado();
            String fStr = txtFila.getText().toUpperCase();
            String cStr = txtCol.getText();
            if (emp == null || fStr.length() == 0 || cStr.length() == 0) {
                JOptionPane.showMessageDialog(this, "Complete fila y columna.");
                return;
            }
            int fila = convertirLetraFila(fStr);
            int col = Integer.parseInt(cStr) - 1;
            int nivelIdx = cbNivel.getSelectedIndex();

            boolean ok = parqueo.getNiveles()[nivelIdx].asignarEspacio(fila, col, emp.getId(), emp.isEsDirector(), chkDiscap.isSelected());
            if (ok) {
                registrarHistorial("Parqueo asignado: Nivel " + parqueo.getNiveles()[nivelIdx].getNivel() + " [" + fStr + (col + 1) + "] a " + emp.getNombre());
                canvasParqueo.repaint();
                areaPantalla.setText(parqueo.generarMapaTexto(empleados));
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo asignar (ocupado, fuera de rango o reservado para Director/Discapacitado).");
            }
        });

        btnLiberar.addActionListener(e -> {
            String fStr = txtFila.getText().toUpperCase();
            String cStr = txtCol.getText();
            if (fStr.length() == 0 || cStr.length() == 0) {
                JOptionPane.showMessageDialog(this, "Indique fila y columna a liberar.");
                return;
            }
            int fila = convertirLetraFila(fStr);
            int col = Integer.parseInt(cStr) - 1;
            int nivelIdx = cbNivel.getSelectedIndex();

            if (parqueo.getNiveles()[nivelIdx].liberarEspacio(fila, col)) {
                registrarHistorial("Parqueo liberado: Nivel " + parqueo.getNiveles()[nivelIdx].getNivel() + " [" + fStr + (col + 1) + "]");
                canvasParqueo.repaint();
                areaPantalla.setText(parqueo.generarMapaTexto(empleados));
            } else {
                JOptionPane.showMessageDialog(this, "El espacio ya estaba libre o es inválido.");
            }
        });

        return p;
    }

    private JPanel crearPanelSalasCubiculos() {
        JPanel contenedor = new JPanel(new GridLayout(2, 1));

        JPanel pSalas = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JComboBox<String> cbSalas = new JComboBox<String>(salReunion.getNombresSalas());
        JTextField txtPersonas = new JTextField(3);
        JButton btnResSala = crearBotonEstilo("Reservar Sala");
        JButton btnLibSala = new JButton("Liberar Sala");
        JButton btnModSala = new JButton("Modificar Capacidad");

        pSalas.add(new JLabel("Sala:"));
        pSalas.add(cbSalas);
        pSalas.add(new JLabel("Personas:"));
        pSalas.add(txtPersonas);
        pSalas.add(btnResSala);
        pSalas.add(btnLibSala);
        pSalas.add(btnModSala);

        btnResSala.addActionListener(e -> {
            Empleado emp = obtenerEmpleadoSeleccionado();
            if (emp == null || txtPersonas.getText().length() == 0) {
                JOptionPane.showMessageDialog(this, "Indique la cantidad de personas.");
                return;
            }
            int idx = cbSalas.getSelectedIndex();
            int cant = Integer.parseInt(txtPersonas.getText());
            if (salReunion.reservarSala(idx, emp.getId(), cant)) {
                registrarHistorial("Sala reservada: " + salReunion.getNombresSalas()[idx] + " (" + cant + " pers.) por " + emp.getNombre());
                actualizarVistaGeneral();
            } else {
                JOptionPane.showMessageDialog(this, "Sala ocupada o excede capacidad máxima (" + salReunion.getCapacidadesSalas()[idx] + ").");
            }
        });

        btnLibSala.addActionListener(e -> {
            int idx = cbSalas.getSelectedIndex();
            if (salReunion.liberarSala(idx)) {
                registrarHistorial("Sala liberada: " + salReunion.getNombresSalas()[idx]);
                actualizarVistaGeneral();
            } else {
                JOptionPane.showMessageDialog(this, "La sala ya estaba libre.");
            }
        });

        btnModSala.addActionListener(e -> {
            int idx = cbSalas.getSelectedIndex();
            String nuevoStr = JOptionPane.showInputDialog(this, "Nueva capacidad para " + salReunion.getNombresSalas()[idx] + ":");
            if (nuevoStr != null && nuevoStr.length() > 0) {
                int nuevaCap = Integer.parseInt(nuevoStr);
                salReunion.modificarCapacidadSala(idx, nuevaCap);
                registrarHistorial("Distribución modificada: " + salReunion.getNombresSalas()[idx] + " ahora tiene " + nuevaCap + " espacios.");
                actualizarVistaGeneral();
            }
        });

        JPanel pCub = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField txtNumCub = new JTextField("1", 2);
        String[] horas = {"9:00 AM", "10:00 AM", "11:00 AM", "12:00 PM", "1:00 PM", "2:00 PM", "3:00 PM", "4:00 PM", "5:00 PM"};
        JComboBox<String> cbHora = new JComboBox<String>(horas);
        JButton btnResCub = crearBotonEstilo("Reservar Cubículo");
        JButton btnLibCub = new JButton("Liberar Cubículo");
        JButton btnModCub = new JButton("Modificar # Cubículos");

        pCub.add(new JLabel("Cubículo (1-" + salReunion.getCantidadCubiculos() + "):"));
        pCub.add(txtNumCub);
        pCub.add(new JLabel("Turno (1h):"));
        pCub.add(cbHora);
        pCub.add(btnResCub);
        pCub.add(btnLibCub);
        pCub.add(btnModCub);

        btnResCub.addActionListener(e -> {
            Empleado emp = obtenerEmpleadoSeleccionado();
            if (emp == null || txtNumCub.getText().length() == 0) {
                return;
            }
            int cubIdx = Integer.parseInt(txtNumCub.getText()) - 1;
            int horaIdx = cbHora.getSelectedIndex();
            if (salReunion.reservarCubiculo(cubIdx, horaIdx, emp.getId())) {
                registrarHistorial("Cubículo #" + (cubIdx + 1) + " reservado a las " + horas[horaIdx] + " por " + emp.getNombre());
                actualizarVistaGeneral();
            } else {
                JOptionPane.showMessageDialog(this, "Cubículo inválido o ya reservado en ese horario.");
            }
        });

        btnLibCub.addActionListener(e -> {
            int cubIdx = Integer.parseInt(txtNumCub.getText()) - 1;
            int horaIdx = cbHora.getSelectedIndex();
            if (salReunion.liberarCubiculo(cubIdx, horaIdx)) {
                registrarHistorial("Cubículo #" + (cubIdx + 1) + " liberado en turno " + horas[horaIdx]);
                actualizarVistaGeneral();
            } else {
                JOptionPane.showMessageDialog(this, "Ese turno ya estaba libre.");
            }
        });

        btnModCub.addActionListener(e -> {
            String cantStr = JOptionPane.showInputDialog(this, "Nueva cantidad de cubículos (1 a 10):");
            if (cantStr != null && cantStr.length() > 0) {
                int cant = Integer.parseInt(cantStr);
                salReunion.modificarCantidadCubiculos(cant);
                registrarHistorial("Cantidad de cubículos modificada a: " + cant);
                actualizarVistaGeneral();
            }
        });

        contenedor.add(pSalas);
        contenedor.add(pCub);
        return contenedor;
    }

    private JPanel crearPanelAuditorio() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JComboBox<String> cbSesion = new JComboBox<String>(new String[]{"Charla 10:00 a. m.", "Capacitación 3:00 p. m."});
        JButton btnInscribir = crearBotonEstilo("Registrar Asistencia");
        JButton btnLiberar = new JButton("Cancelar Asistencia");

        p.add(new JLabel("Sesión Auditorio (Máx 50):"));
        p.add(cbSesion);
        p.add(btnInscribir);
        p.add(btnLiberar);

        btnInscribir.addActionListener(e -> {
            Empleado emp = obtenerEmpleadoSeleccionado();
            int sesion = cbSesion.getSelectedIndex();
            if (emp != null && auditorio.reservarAuditorio(sesion, emp.getId())) {
                registrarHistorial("Auditorio (" + cbSesion.getSelectedItem() + "): registrado " + emp.getNombre());
                actualizarVistaGeneral();
            } else {
                JOptionPane.showMessageDialog(this, "Auditorio lleno (50 máx) o el empleado ya está registrado.");
            }
        });

        btnLiberar.addActionListener(e -> {
            Empleado emp = obtenerEmpleadoSeleccionado();
            int sesion = cbSesion.getSelectedIndex();
            if (emp != null && auditorio.liberarAuditorio(sesion, emp.getId())) {
                registrarHistorial("Auditorio (" + cbSesion.getSelectedItem() + "): liberado cupo de " + emp.getNombre());
                actualizarVistaGeneral();
            } else {
                JOptionPane.showMessageDialog(this, "El empleado no tenía reserva en esta sesión.");
            }
        });

        return p;
    }

    private JPanel crearPanelRecreacion() {
        JPanel contenedor = new JPanel(new GridLayout(2, 1));

        JPanel pMesas = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JComboBox<String> cbMesa = new JComboBox<String>(new String[]{"Mesa Ping-Pong", "Mesa Billar"});
        String[] turnos30 = {
            "09:00", "09:30", "10:00", "10:30", "11:00", "11:30", "12:00", "12:30",
            "13:00", "13:30", "14:00", "14:30", "15:00", "15:30", "16:00", "16:30"
        };
        JComboBox<String> cbTurno = new JComboBox<String>(turnos30);
        JButton btnResMesa = crearBotonEstilo("Reservar Mesa (30m)");
        JButton btnLibMesa = new JButton("Liberar Mesa");

        pMesas.add(new JLabel("Mesa:"));
        pMesas.add(cbMesa);
        pMesas.add(new JLabel("Turno:"));
        pMesas.add(cbTurno);
        pMesas.add(btnResMesa);
        pMesas.add(btnLibMesa);

        btnResMesa.addActionListener(e -> {
            Empleado emp = obtenerEmpleadoSeleccionado();
            int mIdx = cbMesa.getSelectedIndex();
            int tIdx = cbTurno.getSelectedIndex();
            if (emp != null && recreacion.reservarMesa(mIdx, tIdx, emp.getId())) {
                registrarHistorial(cbMesa.getSelectedItem() + " reservada a las " + turnos30[tIdx] + " por " + emp.getNombre());
                actualizarVistaGeneral();
            } else {
                JOptionPane.showMessageDialog(this, "Turno ya reservado.");
            }
        });

        btnLibMesa.addActionListener(e -> {
            int mIdx = cbMesa.getSelectedIndex();
            int tIdx = cbTurno.getSelectedIndex();
            if (recreacion.liberarMesa(mIdx, tIdx)) {
                registrarHistorial(cbMesa.getSelectedItem() + " liberada en turno " + turnos30[tIdx]);
                actualizarVistaGeneral();
            } else {
                JOptionPane.showMessageDialog(this, "El turno ya estaba libre.");
            }
        });

        JPanel pCanchas = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JComboBox<String> cbCancha = new JComboBox<String>(recreacion.getNombresCanchas());
        JButton btnResCancha = crearBotonEstilo("Unirse a Cancha");
        JButton btnLibCancha = new JButton("Salir de Cancha");

        pCanchas.add(new JLabel("Cancha:"));
        pCanchas.add(cbCancha);
        pCanchas.add(btnResCancha);
        pCanchas.add(btnLibCancha);

        btnResCancha.addActionListener(e -> {
            Empleado emp = obtenerEmpleadoSeleccionado();
            int cIdx = cbCancha.getSelectedIndex();
            if (emp != null && recreacion.reservarCancha(cIdx, emp.getId())) {
                registrarHistorial("Cancha " + recreacion.getNombresCanchas()[cIdx] + ": ingresado " + emp.getNombre());
                actualizarVistaGeneral();
            } else {
                JOptionPane.showMessageDialog(this, "Cancha llena o el empleado ya está inscrito.");
            }
        });

        btnLibCancha.addActionListener(e -> {
            Empleado emp = obtenerEmpleadoSeleccionado();
            int cIdx = cbCancha.getSelectedIndex();
            if (emp != null && recreacion.liberarCancha(cIdx, emp.getId())) {
                registrarHistorial("Cancha " + recreacion.getNombresCanchas()[cIdx] + ": liberado espacio de " + emp.getNombre());
                actualizarVistaGeneral();
            } else {
                JOptionPane.showMessageDialog(this, "El empleado no estaba en esa cancha.");
            }
        });

        contenedor.add(pMesas);
        contenedor.add(pCanchas);
        return contenedor;
    }

    private JPanel crearPanelCatalogoEmpleados() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField txtId = new JTextField(5);
        JTextField txtNombre = new JTextField(14);
        JCheckBox chkDir = new JCheckBox("Es Director");
        JButton btnAgregar = crearBotonEstilo("Agregar");
        JButton btnModificar = new JButton("Modificar");
        JButton btnEliminar = new JButton("Eliminar");

        p.add(new JLabel("ID:"));
        p.add(txtId);
        p.add(new JLabel("Nombre:"));
        p.add(txtNombre);
        p.add(chkDir);
        p.add(btnAgregar);
        p.add(btnModificar);
        p.add(btnEliminar);

        btnAgregar.addActionListener(e -> {
            String id = txtId.getText();
            String nom = txtNombre.getText();
            if (id.length() == 0 || nom.length() == 0) {
                JOptionPane.showMessageDialog(this, "Ingrese ID y Nombre.");
                return;
            }
            agregarEmpleadoDirecto(id, nom, chkDir.isSelected());
            actualizarComboEmpleados();
            registrarHistorial("Catálogo Empleados - Agregado: " + id + " (" + nom + ")");
            actualizarVistaGeneral();
        });

        btnModificar.addActionListener(e -> {
            String id = txtId.getText();
            String nom = txtNombre.getText();
            for (int i = 0; i < totalEmpleados; i++) {
                if (empleados[i] != null && empleados[i].getId().equals(id)) {
                    empleados[i].setNombre(nom);
                    empleados[i].setEsDirector(chkDir.isSelected());
                    actualizarComboEmpleados();
                    registrarHistorial("Catálogo Empleados - Modificado: " + id);
                    actualizarVistaGeneral();
                    return;
                }
            }
            JOptionPane.showMessageDialog(this, "ID de empleado no encontrado.");
        });

        btnEliminar.addActionListener(e -> {
            String id = txtId.getText();
            for (int i = 0; i < totalEmpleados; i++) {
                if (empleados[i] != null && empleados[i].getId().equals(id)) {
                    for (int j = i; j < totalEmpleados - 1; j++) {
                        empleados[j] = empleados[j + 1];
                    }
                    empleados[totalEmpleados - 1] = null;
                    totalEmpleados--;
                    actualizarComboEmpleados();
                    registrarHistorial("Catálogo Empleados - Eliminado ID: " + id);
                    actualizarVistaGeneral();
                    return;
                }
            }
            JOptionPane.showMessageDialog(this, "ID de empleado no encontrado.");
        });

        return p;
    }

    private void actualizarVistaGeneral() {
        String reporte = "==================== ESTADO GENERAL Y RESERVAS ACTIVAS ====================\n\n";

        reporte += "--- SALAS DE REUNIONES ---\n";
        String[] nSalas = salReunion.getNombresSalas();
        int[] cSalas = salReunion.getCapacidadesSalas();
        String[] idSalas = salReunion.getIdEmpleadoSalas();
        int[] pSalas = salReunion.getPersonasAsignadasSalas();
        for (int i = 0; i < nSalas.length; i++) {
            if (idSalas[i].equals("")) {
                reporte += " * " + nSalas[i] + " [Cap: " + cSalas[i] + "] -> DISPONIBLE\n";
            } else {
                reporte += " * " + nSalas[i] + " [Cap: " + cSalas[i] + "] -> RESERVADA por "
                        + buscarNombrePorId(idSalas[i]) + " (" + pSalas[i] + " personas)\n";
            }
        }

        reporte += "\n--- CUBÍCULOS INSONORIZADOS (Total configurados: " + salReunion.getCantidadCubiculos() + ") ---\n";
        String[] horas = {"9:00 AM", "10:00 AM", "11:00 AM", "12:00 PM", "1:00 PM", "2:00 PM", "3:00 PM", "4:00 PM", "5:00 PM"};
        String[][] cubMat = salReunion.getReservasCubiculos();
        boolean hayCub = false;
        for (int c = 0; c < salReunion.getCantidadCubiculos(); c++) {
            for (int h = 0; h < 9; h++) {
                if (!cubMat[c][h].equals("")) {
                    reporte += " * Cubículo #" + (c + 1) + " [" + horas[h] + "] -> Reservado por: " + buscarNombrePorId(cubMat[c][h]) + "\n";
                    hayCub = true;
                }
            }
        }
        if (!hayCub) {
            reporte += " * Todos los cubículos disponibles en todos los horarios.\n";
        }

        reporte += "\n--- AUDITORIO (Capacidad 50 por sesión) ---\n";
        reporte += " * Sesión 10:00 a. m.: " + auditorio.getCont10AM() + "/50 asistentes.\n";
        reporte += " * Sesión 3:00 p. m.:  " + auditorio.getCont3PM() + "/50 asistentes.\n";

        reporte += "\n--- ESPACIOS DE RECREACIÓN ---\n";
        String[] nCanchas = recreacion.getNombresCanchas();
        int[] capCanchas = recreacion.getCapacidadCanchas();
        int[] insCanchas = recreacion.getInscritosCanchas();
        for (int i = 0; i < nCanchas.length; i++) {
            reporte += " * Cancha " + nCanchas[i] + ": " + insCanchas[i] + "/" + capCanchas[i] + " jugadores.\n";
        }

        String[][] mesas = recreacion.getReservasMesas();
        String[] turnos30 = {
            "09:00", "09:30", "10:00", "10:30", "11:00", "11:30", "12:00", "12:30",
            "13:00", "13:30", "14:00", "14:30", "15:00", "15:30", "16:00", "16:30"
        };
        for (int m = 0; m < 2; m++) {
            String nombreMesa = (m == 0) ? "Ping-Pong" : "Billar";
            for (int t = 0; t < 16; t++) {
                if (!mesas[m][t].equals("")) {
                    reporte += " * Mesa " + nombreMesa + " [" + turnos30[t] + "] -> " + buscarNombrePorId(mesas[m][t]) + "\n";
                }
            }
        }

        areaPantalla.setText(reporte);
    }

    private void mostrarHistorial() {
        String texto = "==================== HISTORIAL DE ACCIONES ====================\n\n";
        for (int i = 0; i < totalHistorial; i++) {
            texto += historial[i] + "\n";
        }
        areaPantalla.setText(texto);
    }
}
