package tournoi;

import java.util.Locale;

import javax.swing.SwingUtilities;

import tournoi.ui.FenetrePrincipale;
import tournoi.ui.theme.Theme;

/** Lance l'application. */
public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.FRANCE);
        // Toute l'interface Swing doit être créée dans le fil d'exécution des événements.
        SwingUtilities.invokeLater(() -> {
            Theme.installer();
            new FenetrePrincipale().setVisible(true);
        });
    }
}
