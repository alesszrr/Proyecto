/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JPanel;
import javax.swing.Timer;

public class ParqueoCanvas2D extends JPanel {
    private Parqueo parqueo;
    private int nivelSeleccionado = 0; // 0 = S1, 1 = S2, 2 = S3
    private int carX = 35;
    private int direction = 4;
    private Color accentColor = new Color(245, 184, 46);
    private Timer timer;

    public ParqueoCanvas2D(Parqueo parqueo) {
        this.parqueo = parqueo;
        setBackground(new Color(28, 33, 40));
        timer = new Timer(55, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                moverVehiculoCarril();
            }
        });
        timer.start();
    }

    public void setNivelSeleccionado(int nivelSeleccionado) {
        this.nivelSeleccionado = nivelSeleccionado;
        repaint();
    }

    private void moverVehiculoCarril() {
        int w = getWidth();
        if (w <= 100) {
            return;
        }
        carX += direction;
        if (carX <= 25 || carX + 54 >= w - 25) {
            direction = -direction;
        }
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();

        // Fondo de asfalto interior
        g2.setColor(new Color(38, 44, 52));
        g2.fillRoundRect(14, 16, Math.max(120, w - 28), Math.max(120, h - 30), 14, 14);

        // Carril superior con linea amarilla discontinua
        int laneY = 38;
        g2.setColor(new Color(24, 28, 34));
        g2.fillRect(22, laneY - 12, Math.max(80, w - 44), 34);

        g2.setColor(accentColor);
        for (int x = 30; x < w - 40; x += 28) {
            g2.fillRect(x, laneY + 3, 14, 3);
        }

        // Vehiculo animado circulando por el carril
        g2.setColor(accentColor);
        g2.fillRoundRect(carX, laneY - 7, 50, 22, 8, 8);
        g2.setColor(Color.BLACK);
        g2.fillRect(carX + 10, laneY - 4, 26, 16);
        g2.drawRoundRect(carX, laneY - 7, 50, 22, 8, 8);

        // Dibujo de la matriz del nivel activo (S1, S2 o S3)
        Piso[] niveles = parqueo.getNiveles();
        Piso piso = niveles[nivelSeleccionado];
        String[][] matriz = piso.getEstadoMatriz();
        String[][] ids = piso.getIdEmpleadoMatriz();
        String[] letrasFilas = {"A", "B", "C", "D", "E", "F"};

        int filas = piso.getFilas();
        int cols = piso.getColumnas();

        g2.setColor(accentColor);
        g2.setFont(new Font("SansSerif", Font.BOLD, 13));
        g2.drawString("NIVEL " + piso.getNivel() + " (" + filas + "x" + cols + ")   |   [0] Libre   [P] Ocupado   [D] Director   [E] Discapacitado", 26, 82);

        int startY = 94;
        int startX = 52;
        int slotWidth = Math.max(70, (w - startX - 30 - ((cols - 1) * 8)) / cols);
        int slotHeight = Math.max(40, (h - startY - 26 - ((filas - 1) * 8)) / filas);

        for (int i = 0; i < filas; i++) {
            int y = startY + i * (slotHeight + 8);

            // Etiqueta de fila (A, B, C...)
            g2.setColor(accentColor);
            g2.setFont(new Font("SansSerif", Font.BOLD, 13));
            g2.drawString(letrasFilas[i], 28, y + (slotHeight / 2) + 5);

            for (int j = 0; j < cols; j++) {
                int x = startX + j * (slotWidth + 8);
                String estado = matriz[i][j];

                if (estado.equals("P")) {
                    g2.setColor(new Color(190, 52, 52));
                } else if (estado.equals("D")) {
                    g2.setColor(new Color(180, 125, 25));
                } else if (estado.equals("E")) {
                    g2.setColor(new Color(38, 110, 185));
                } else {
                    g2.setColor(new Color(42, 135, 75));
                }

                g2.fillRoundRect(x, y, slotWidth, slotHeight, 8, 8);

                g2.setColor(Color.WHITE);
                g2.drawRoundRect(x, y, slotWidth, slotHeight, 8, 8);

                g2.setFont(new Font("Monospaced", Font.BOLD, 11));
                String coord = letrasFilas[i] + (j + 1) + " [" + estado + "]";
                g2.drawString(coord, x + 8, y + 16);

                String detalle = estado.equals("P") ? "ID: " + ids[i][j] : "LIBRE";
                if (estado.equals("D")) {
                    detalle = "DIRECTOR";
                }
                if (estado.equals("E")) {
                    detalle = "DISCAP.";
                }
                g2.drawString(detalle, x + 8, y + 32);
            }
        }
    }
}
