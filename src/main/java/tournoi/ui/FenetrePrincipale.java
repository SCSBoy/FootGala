package tournoi.ui;

import javax.swing.JFrame;
import java.awt.Dimension;

public class FenetrePrincipale extends JFrame {

    public FenetrePrincipale() {
        setTitle("Tournoi de football - INF2328");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1024, 700);
        setMinimumSize(new Dimension(800, 600));
        setLocationRelativeTo(null);
    }
}