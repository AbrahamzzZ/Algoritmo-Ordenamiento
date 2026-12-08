package Vista;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.RenderingHints;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

/** Tarjeta que muestra la animación y las métricas de un algoritmo. */
public class PanelAlgoritmo extends JPanel {

    private final Color acento;
    private final PanelBarras barras;
    private final JLabel lblTitulo = new JLabel();
    private final Insignia lblEstado = new Insignia("Listo");
    private final JLabel lblTiempo = valor("0.00 s");
    private final JLabel lblTiempoReal = valor("—");
    private final JLabel lblComparaciones = valor("0");
    private final JLabel lblIntercambios = valor("0");
    private Color colorBorde = Tema.BORDE;

    public PanelAlgoritmo(String nombre, Color acento) {
        this.acento = acento;
        this.barras = new PanelBarras(acento);

        setLayout(new BorderLayout(0, 10));
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));

        // Cabecera: punto de color + nombre a la izquierda, estado a la derecha
        lblTitulo.setText(nombre);
        lblTitulo.setFont(Tema.fuente(Font.BOLD, 17f));
        lblTitulo.setForeground(Tema.TEXTO);

        JPanel izquierda = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        izquierda.setOpaque(false);
        izquierda.add(new Punto(acento));
        izquierda.add(lblTitulo);

        JPanel cabecera = new JPanel(new BorderLayout());
        cabecera.setOpaque(false);
        cabecera.add(izquierda, BorderLayout.WEST);
        cabecera.add(lblEstado, BorderLayout.EAST);

        // Métricas: 4 mosaicos en una fila
        JPanel panelMetricas = new JPanel(new GridLayout(1, 4, 8, 0));
        panelMetricas.setOpaque(false);
        panelMetricas.add(mosaico("TIEMPO ANIMACIÓN", lblTiempo));
        panelMetricas.add(mosaico("TIEMPO REAL", lblTiempoReal));
        panelMetricas.add(mosaico("COMPARACIONES", lblComparaciones));
        panelMetricas.add(mosaico("INTERCAMBIOS", lblIntercambios));

        add(cabecera, BorderLayout.NORTH);
        add(barras, BorderLayout.CENTER);
        add(panelMetricas, BorderLayout.SOUTH);
    }

    public PanelBarras getBarras() {
        return barras;
    }

    /** Tiempo de la animación y contadores (se actualiza en vivo). */
    public void mostrarMetricas(double segundos, int comparaciones, int intercambios) {
        lblTiempo.setText(String.format("%.2f s", segundos));
        lblComparaciones.setText(String.format("%,d", comparaciones));
        lblIntercambios.setText(String.format("%,d", intercambios));
    }

    /** Tiempo real del algoritmo sin animación (-1 = sin medir). */
    public void mostrarTiempoReal(double ms) {
        lblTiempoReal.setText(ms < 0 ? "—" : String.format("%.3f ms", ms));
    }

    /** Cambia el texto del estado y su color según lo que indique. */
    public void setEstado(String texto) {
        Color c;
        if (texto.startsWith("Terminado #1")) {
            c = Tema.DORADO;
        } else if (texto.startsWith("Terminado")) {
            c = Tema.VERDE;
        } else if (texto.startsWith("Ordenando")) {
            c = acento;
        } else {
            c = Tema.TEXTO_SUAVE;
        }
        lblEstado.setText(texto);
        lblEstado.setColor(c);
        colorBorde = c == Tema.DORADO ? Tema.DORADO : Tema.BORDE;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(Tema.SUPERFICIE);
        g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 18, 18);
        g2.setColor(colorBorde);
        g2.setStroke(new BasicStroke(colorBorde == Tema.BORDE ? 1f : 2f));
        g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 18, 18);
        g2.dispose();
    }

    // ---------------- Auxiliares ----------------

    private static JLabel valor(String texto) {
        JLabel l = new JLabel(texto);
        l.setFont(Tema.fuente(Font.BOLD, 15f));
        l.setForeground(Tema.TEXTO);
        return l;
    }

    /** Pequeño recuadro con un título gris y un valor grande. */
    private static JPanel mosaico(String titulo, JLabel valor) {
        JPanel p = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Tema.SUPERFICIE_ALTA);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.dispose();
            }
        };
        p.setOpaque(false);
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBorder(BorderFactory.createEmptyBorder(7, 10, 7, 10));

        JLabel lbl = new JLabel(titulo);
        lbl.setFont(Tema.fuente(Font.BOLD, 10f));
        lbl.setForeground(Tema.TEXTO_SUAVE);
        p.add(lbl);
        p.add(valor);
        return p;
    }

    /** Círculo de color que identifica al algoritmo. */
    private static class Punto extends JPanel {
        private final Color color;

        Punto(Color color) {
            this.color = color;
            setOpaque(false);
            setPreferredSize(new Dimension(12, 12));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.fillOval(1, 1, 10, 10);
            g2.dispose();
        }
    }
}
