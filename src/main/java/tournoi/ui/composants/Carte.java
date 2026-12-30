package tournoi.ui.composants;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.LayoutManager;
import java.awt.RenderingHints;

import javax.swing.JPanel;

/** Un panneau aux coins arrondis. */
public class Carte extends JPanel {

    private static final long serialVersionUID = 1L;

    private final int arrondi;

    public Carte(LayoutManager disposition, Color fond) {
        this(disposition, fond, 14);
    }

    public Carte(LayoutManager disposition, Color fond, int arrondi) {
        super(disposition);
        this.arrondi = arrondi;
        setBackground(fond);
        setOpaque(false);   // les coins laissent voir le panneau du dessous
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), arrondi, arrondi);
        g2.dispose();
        super.paintComponent(g);
    }
}
