package Vista;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

public final class IconoApp {

    private IconoApp() { }

    public static List<Image> imagenes() {
        List<Image> lista = new ArrayList<>();
        for (int tamano : new int[]{16, 20, 24, 32, 40, 48, 64, 128, 256}) {
            lista.add(dibujar(tamano));
        }
        return lista;
    }

    private static BufferedImage dibujar(int s) {
        BufferedImage img = new BufferedImage(s, s, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Fondo redondeado
        int radio = Math.max(4, s / 4);
        g.setColor(Tema.SUPERFICIE_ALTA);
        g.fillRoundRect(0, 0, s, s, radio, radio);

        // 4 barras crecientes con los colores de cada algoritmo
        Color[] colores = {Tema.acento(0), Tema.acento(1), Tema.acento(2), Tema.acento(3)};
        double[] alturas = {0.30, 0.50, 0.70, 0.90};
        int n = colores.length;
        double margen = s * 0.16;
        double area = s - 2 * margen;
        double hueco = Math.max(1, s * 0.05);
        double ancho = (area - hueco * (n - 1)) / n;
        double base = s - margen;

        for (int k = 0; k < n; k++) {
            int x = (int) Math.round(margen + k * (ancho + hueco));
            int w = Math.max(1, (int) Math.round(ancho));
            int h = (int) Math.round(area * alturas[k]);
            int y = (int) Math.round(base - h);
            g.setColor(colores[k]);
            int r = Math.max(1, w / 3);
            g.fillRoundRect(x, y, w, h, r, r);
        }
        g.dispose();
        return img;
    }
}
