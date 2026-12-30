package tournoi.ui.composants;

import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Path2D;

import javax.swing.Icon;

/** Petites icônes au trait, dessinées dans un repère de 20 sur 20 avec la couleur du texte du composant. */
public enum Icone {

    FERMER(new double[][] {{4, 4, 16, 16}, {16, 4, 4, 16}}),
    MONTER(new double[][] {{10, 16, 10, 4}, {5, 9, 10, 4, 15, 9}}),
    PLUS(new double[][] {{10, 4, 10, 16}, {4, 10, 16, 10}}),
    MOINS(new double[][] {{4, 10, 16, 10}}),
    COCHE(new double[][] {{4, 11, 8, 15, 16, 5}});

    private final double[][] traits;

    Icone(double[][] traits) {
        this.traits = traits;
    }

    public Icon taille(int taille) {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
                g2.setColor(c.getForeground());
                if (!c.isEnabled()) g2.setComposite(AlphaComposite.SrcOver.derive(0.3f));
                g2.translate(x, y);
                g2.scale(taille / 20.0, taille / 20.0);
                g2.setStroke(new BasicStroke(2.2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                for (double[] trait : traits) {
                    Path2D p = new Path2D.Double();
                    p.moveTo(trait[0], trait[1]);
                    for (int i = 2; i < trait.length; i += 2) p.lineTo(trait[i], trait[i + 1]);
                    g2.draw(p);
                }
                g2.dispose();
            }

            @Override
            public int getIconWidth() {
                return taille;
            }

            @Override
            public int getIconHeight() {
                return taille;
            }
        };
    }
}
