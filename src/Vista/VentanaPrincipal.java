package Vista;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class VentanaPrincipal extends JFrame {

    private final List<PanelAlgoritmo> paneles = new ArrayList<>();
    private final PanelControles controles = new PanelControles();

    public VentanaPrincipal(String[] nombresAlgoritmos) {
        super("Algoritmos de Ordenamiento");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Tema.FONDO);

        JPanel cuadricula = new JPanel(new GridLayout(2, 2, 14, 14));
        cuadricula.setBackground(Tema.FONDO);
        cuadricula.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        for (int k = 0; k < nombresAlgoritmos.length; k++) {
            PanelAlgoritmo panel = new PanelAlgoritmo(nombresAlgoritmos[k], Tema.acento(k));
            paneles.add(panel);
            cuadricula.add(panel);
        }

        add(controles, BorderLayout.NORTH);
        add(cuadricula, BorderLayout.CENTER);

        setIconImages(IconoApp.imagenes());
        setMinimumSize(new Dimension(1000, 680));
        setSize(1280, 840);
        setLocationRelativeTo(null);
    }

    public PanelControles getControles() {
        return controles;
    }

    public List<PanelAlgoritmo> getPaneles() {
        return paneles;
    }
}
