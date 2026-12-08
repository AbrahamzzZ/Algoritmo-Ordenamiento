package Vista;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.BorderFactory;
import javax.swing.ButtonModel;
import javax.swing.JButton;

/** Botón plano con esquinas redondeadas y efecto al pasar el mouse. */
public class BotonPlano extends JButton {

    private final Color fondo;
    private final Color texto;

    public BotonPlano(String etiqueta, Color fondo, Color texto) {
        super(etiqueta);
        this.fondo = fondo;
        this.texto = texto;
        setFont(Tema.fuente(java.awt.Font.BOLD, 13f));
        setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setFocusable(false);
        setOpaque(false);
        setRolloverEnabled(true);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    /** Botón principal (color de acento). */
    public static BotonPlano primario(String etiqueta) {
        return new BotonPlano(etiqueta, Tema.PRIMARIO, Color.WHITE);
    }

    /** Botón secundario (gris oscuro). */
    public static BotonPlano secundario(String etiqueta) {
        return new BotonPlano(etiqueta, Tema.SUPERFICIE_ALTA, Tema.TEXTO);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        ButtonModel m = getModel();
        Color c = fondo;
        if (!isEnabled()) {
            c = Tema.alfa(fondo, 70);
        } else if (m.isPressed()) {
            c = fondo.darker();
        } else if (m.isRollover()) {
            c = fondo.brighter();
        }
        g2.setColor(c);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);

        // Texto centrado
        g2.setFont(getFont());
        g2.setColor(isEnabled() ? texto : Tema.alfa(texto, 90));
        FontMetrics fm = g2.getFontMetrics();
        String t = getText();
        int x = (getWidth() - fm.stringWidth(t)) / 2;
        int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
        g2.drawString(t, x, y);
        g2.dispose();
    }
}
