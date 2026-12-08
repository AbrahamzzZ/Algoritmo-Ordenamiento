package Vista;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.RoundRectangle2D;
import javax.swing.JPanel;

public class PanelBarras extends JPanel {

    private static final Color FONDO = new Color(22, 23, 31);
    private static final int MARGEN = 8;

    private final Color colorNormal;

    // Estado que se dibuja
    private int[] datos = new int[0];
    private int marcaI = -1;
    private int marcaJ = -1;
    private boolean terminado = false;

    public PanelBarras(Color colorNormal) {
        this.colorNormal = colorNormal;
        setOpaque(false);
        setPreferredSize(new Dimension(400, 220));
    }

    /**
     * Actualiza lo que se dibuja y pide repintar (se llama desde otro hilo).
     * @param nuevosDatos arreglo a dibujar
     * @param i índice a resaltar en amarillo (-1 = ninguno)
     * @param j índice a resaltar en rojo (-1 = ninguno)
     */
    public synchronized void actualizar(int[] nuevosDatos, int i, int j) {
        this.datos = nuevosDatos;
        this.marcaI = i;
        this.marcaJ = j;
        repaint();
    }

    /** Pinta todas las barras de verde cuando el algoritmo termina. */
    public synchronized void setTerminado(boolean terminado) {
        this.terminado = terminado;
        this.marcaI = -1;
        this.marcaJ = -1;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        // Copia local del estado para no leerlo a medias
        int[] d;
        int mi, mj;
        boolean fin;
        synchronized (this) {
            d = datos;
            mi = marcaI;
            mj = marcaJ;
            fin = terminado;
        }

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int ancho = getWidth();
        int alto = getHeight();

        // Fondo redondeado
        RoundRectangle2D forma = new RoundRectangle2D.Float(0, 0, ancho, alto, 12, 12);
        g2.setColor(FONDO);
        g2.fill(forma);
        g2.clip(forma);

        // Líneas guía horizontales
        g2.setColor(new Color(255, 255, 255, 12));
        for (int k = 1; k < 4; k++) {
            int y = alto * k / 4;
            g2.drawLine(0, y, ancho, y);
        }

        if (d.length == 0) {
            g2.dispose();
            return;
        }

        int maximo = 1;
        for (int valor : d) {
            maximo = Math.max(maximo, valor);
        }

        int areaAncho = ancho - 2 * MARGEN;
        int areaAlto = alto - 2 * MARGEN;
        double anchoBarra = (double) areaAncho / d.length;
        int espacio = anchoBarra > 4 ? Math.max(1, (int) (anchoBarra * 0.2)) : 0;
        boolean redondear = anchoBarra >= 5;

        for (int k = 0; k < d.length; k++) {
            int altura = Math.max(2, (int) ((double) d[k] / maximo * areaAlto));
            int x = MARGEN + (int) (k * anchoBarra);
            int w = Math.max(1, MARGEN + (int) ((k + 1) * anchoBarra) - x - espacio);
            int y = alto - MARGEN - altura;

            Color c;
            if (fin) {
                c = Tema.VERDE;
            } else if (k == mi) {
                c = Tema.AMARILLO;
            } else if (k == mj) {
                c = Tema.ROJO;
            } else {
                c = colorNormal;
            }

            // Degradado vertical: más brillante arriba
            g2.setPaint(new GradientPaint(0, y, c, 0, alto - MARGEN, Tema.alfa(c, 150)));
            if (redondear) {
                int r = Math.min(w, 6);
                g2.fillRoundRect(x, y, w, altura + r, r, r);   // solo se ve redondeado arriba
            } else {
                g2.fillRect(x, y, w, altura);
            }

            // Resplandor sobre las barras activas
            if (!fin && (k == mi || k == mj)) {
                g2.setColor(Tema.alfa(c, 45));
                g2.fillRect(x - 2, MARGEN, w + 4, areaAlto);
            }
        }
        g2.dispose();
    }
}
