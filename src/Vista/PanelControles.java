package Vista;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.plaf.basic.BasicSpinnerUI;

/** Cabecera de la ventana: título, leyenda y barra de herramientas. */
public class PanelControles extends JPanel {

    private final JButton btnIniciar = BotonPlano.primario("Iniciar");
    private final JButton btnPausar  = BotonPlano.secundario("Pausar");
    private final JButton btnNuevo   = BotonPlano.secundario("Nuevo arreglo");
    private final JButton btnMenos   = BotonPlano.secundario("−");
    private final JButton btnMas     = BotonPlano.secundario("+");
    private final JLabel lblVelocidad = new JLabel();
    private final MedidorVelocidad medidor = new MedidorVelocidad();
    // valor inicial 50, mínimo 10, máximo 300, de 10 en 10
    private final JSpinner spnBarras = new JSpinner(new SpinnerNumberModel(50, 10, 300, 10));

    public PanelControles() {
        setLayout(new BorderLayout(0, 12));
        setBackground(Tema.FONDO);
        setBorder(BorderFactory.createEmptyBorder(16, 20, 6, 20));

        add(crearEncabezado(), BorderLayout.NORTH);
        add(crearBarraHerramientas(), BorderLayout.CENTER);

        btnPausar.setEnabled(false);
        btnIniciar.setToolTipText("Iniciar el ordenamiento");
        btnPausar.setToolTipText("Pausar / continuar");
        btnNuevo.setToolTipText("Generar un arreglo aleatorio nuevo");
        btnMenos.setToolTipText("Más lento");
        btnMas.setToolTipText("Más rápido");
    }

    public void mostrarVelocidad(int nivel, int maximo, int retardoMs) {
        lblVelocidad.setText("Nivel " + nivel + "/" + maximo + "  ·  " + retardoMs + " ms/paso");
        medidor.setNivel(nivel, maximo);
    }

    // ---------------- Construcción ----------------

    private JPanel crearEncabezado() {
        JLabel titulo = new JLabel("Algoritmos de Ordenamiento");
        titulo.setFont(Tema.fuente(Font.BOLD, 22f));
        titulo.setForeground(Tema.TEXTO);

        JLabel subtitulo = new JLabel("Compara en vivo cómo ordena cada algoritmo el mismo arreglo");
        subtitulo.setFont(Tema.fuente(Font.PLAIN, 13f));
        subtitulo.setForeground(Tema.TEXTO_SUAVE);

        JPanel textos = new JPanel();
        textos.setOpaque(false);
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
        textos.add(titulo);
        textos.add(subtitulo);

        JPanel leyenda = new JPanel(new FlowLayout(FlowLayout.RIGHT, 14, 0));
        leyenda.setOpaque(false);
        leyenda.add(itemLeyenda(Tema.AMARILLO, "Índice i"));
        leyenda.add(itemLeyenda(Tema.ROJO, "Índice j"));
        leyenda.add(itemLeyenda(Tema.VERDE, "Ordenado"));

        JPanel p = new JPanel(new BorderLayout());
        p.setOpaque(false);
        p.add(textos, BorderLayout.WEST);
        p.add(leyenda, BorderLayout.EAST);
        return p;
    }

    private JPanel crearBarraHerramientas() {
        JLabel lblBarras = new JLabel("Barras");
        lblBarras.setFont(Tema.fuente(Font.BOLD, 13f));
        lblBarras.setForeground(Tema.TEXTO_SUAVE);
        estilizarSpinner();

        JLabel lblTituloVel = new JLabel("Velocidad");
        lblTituloVel.setFont(Tema.fuente(Font.BOLD, 13f));
        lblTituloVel.setForeground(Tema.TEXTO_SUAVE);
        lblVelocidad.setFont(Tema.fuente(Font.PLAIN, 12f));
        lblVelocidad.setForeground(Tema.TEXTO_SUAVE);

        btnMenos.setFont(Tema.fuente(Font.BOLD, 16f));
        btnMas.setFont(Tema.fuente(Font.BOLD, 16f));
        btnMenos.setPreferredSize(new Dimension(36, 34));
        btnMas.setPreferredSize(new Dimension(36, 34));

        JPanel barra = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 10)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Tema.SUPERFICIE);
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
                g2.setColor(Tema.BORDE);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
                g2.dispose();
            }
        };
        barra.setOpaque(false);
        barra.setBorder(BorderFactory.createEmptyBorder(0, 6, 0, 6));

        barra.add(btnIniciar);
        barra.add(btnPausar);
        barra.add(btnNuevo);
        barra.add(separador());
        barra.add(lblBarras);
        barra.add(spnBarras);
        barra.add(separador());
        barra.add(lblTituloVel);
        barra.add(btnMenos);
        barra.add(medidor);
        barra.add(btnMas);
        barra.add(lblVelocidad);
        return barra;
    }

    /** Spinner oscuro con flechas planas. */
    private void estilizarSpinner() {
        spnBarras.setUI(new BasicSpinnerUI() {
            @Override
            protected Component createNextButton() {
                Component b = flecha("▲");
                installNextButtonListeners(b);
                return b;
            }

            @Override
            protected Component createPreviousButton() {
                Component b = flecha("▼");
                installPreviousButtonListeners(b);
                return b;
            }
        });
        spnBarras.setBorder(BorderFactory.createLineBorder(Tema.BORDE));
        spnBarras.setBackground(Tema.SUPERFICIE_ALTA);
        spnBarras.setPreferredSize(new Dimension(80, 34));

        JFormattedTextField campo = ((JSpinner.DefaultEditor) spnBarras.getEditor()).getTextField();
        campo.setCaretColor(Tema.TEXTO);
        campo.setBackground(Tema.SUPERFICIE_ALTA);
        campo.setForeground(Tema.TEXTO);
        campo.setDisabledTextColor(Tema.TEXTO_SUAVE);
        campo.setFont(Tema.fuente(Font.BOLD, 14f));
        campo.setHorizontalAlignment(SwingConstants.CENTER);
        campo.setBorder(BorderFactory.createEmptyBorder(0, 6, 0, 2));
    }

    private static JButton flecha(String simbolo) {
        BotonPlano b = new BotonPlano(simbolo, Tema.BORDE, Tema.TEXTO);
        b.setFont(Tema.fuente(Font.PLAIN, 8f));
        b.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        b.setPreferredSize(new Dimension(20, 16));
        return b;
    }

    private static JLabel itemLeyenda(Color color, String texto) {
        JLabel l = new JLabel(texto);
        l.setFont(Tema.fuente(Font.PLAIN, 12f));
        l.setForeground(Tema.TEXTO_SUAVE);
        l.setIconTextGap(6);
        l.setIcon(new javax.swing.Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(color);
                g2.fillRoundRect(x, y, 12, 12, 4, 4);
                g2.dispose();
            }
            @Override public int getIconWidth()  { return 12; }
            @Override public int getIconHeight() { return 12; }
        });
        return l;
    }

    private static JPanel separador() {
        JPanel s = new JPanel();
        s.setBackground(Tema.BORDE);
        s.setPreferredSize(new Dimension(1, 24));
        return s;
    }

    /** Indicador de 10 segmentos que muestra el nivel de velocidad. */
    private static class MedidorVelocidad extends JPanel {
        private int nivel = 0;
        private int maximo = 10;

        MedidorVelocidad() {
            setOpaque(false);
            setPreferredSize(new Dimension(110, 34));
        }

        void setNivel(int nivel, int maximo) {
            this.nivel = nivel;
            this.maximo = maximo;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int hueco = 3;
            double w = (getWidth() - hueco * (maximo - 1)) / (double) maximo;
            int h = 10;
            int y = (getHeight() - h) / 2;
            for (int k = 0; k < maximo; k++) {
                int x = (int) Math.round(k * (w + hueco));
                g2.setColor(k < nivel ? Tema.PRIMARIO : Tema.SUPERFICIE_ALTA);
                g2.fillRoundRect(x, y, (int) Math.round(w), h, 4, 4);
            }
            g2.dispose();
        }
    }

    public JButton getBtnIniciar() { return btnIniciar; }
    public JButton getBtnPausar()  { return btnPausar; }
    public JButton getBtnNuevo()   { return btnNuevo; }
    public JButton getBtnMenos()   { return btnMenos; }
    public JButton getBtnMas()     { return btnMas; }
    public JSpinner getSpnBarras() { return spnBarras; }
}
