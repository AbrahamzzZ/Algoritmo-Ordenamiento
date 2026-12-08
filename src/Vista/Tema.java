package Vista;

import java.awt.Color;
import java.awt.Font;

public final class Tema {

    private Tema() { }

    // Superficies
    public static final Color FONDO           = new Color(20, 21, 28);
    public static final Color SUPERFICIE      = new Color(31, 33, 43);
    public static final Color SUPERFICIE_ALTA = new Color(43, 46, 60);
    public static final Color BORDE           = new Color(56, 60, 78);

    // Texto
    public static final Color TEXTO       = new Color(236, 237, 243);
    public static final Color TEXTO_SUAVE = new Color(146, 151, 172);

    // Estados de las barras
    public static final Color AMARILLO = new Color(250, 204, 21);
    public static final Color ROJO     = new Color(244, 63, 94);
    public static final Color VERDE    = new Color(52, 211, 153);
    public static final Color DORADO   = new Color(251, 191, 36);

    // Botones
    public static final Color PRIMARIO = new Color(99, 102, 241);

    /** Un color de acento distinto para cada algoritmo. */
    private static final Color[] ACENTOS = {
        new Color(96, 165, 250),   // azul
        new Color(167, 139, 250),  // violeta
        new Color(45, 212, 191),   // turquesa
        new Color(244, 114, 182),  // rosa
    };

    public static Color acento(int indice) {
        return ACENTOS[indice % ACENTOS.length];
    }

    public static Font fuente(int estilo, float tamano) {
        return new Font("Segoe UI", estilo, 12).deriveFont(estilo, tamano);
    }

    /** Mismo color con otra transparencia (0-255). */
    public static Color alfa(Color c, int alfa) {
        return new Color(c.getRed(), c.getGreen(), c.getBlue(), alfa);
    }
}
