package tournoi.ui.theme;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.GraphicsEnvironment;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.HashMap;
import java.util.Map;

import javax.swing.UIManager;

import com.formdev.flatlaf.FlatLaf;
import com.formdev.flatlaf.FlatLightLaf;

/** Les couleurs et les polices de l'application, au même endroit. */
public final class Theme {

    // Thème clair
    public static final Color ENCRE = new Color(0x10241C);
    public static final Color VERT = new Color(0x1B3A2E);
    public static final Color FOND = new Color(0xEDF1EE);
    public static final Color FOND_LISTE = new Color(0xE0E7E3);
    public static final Color BLANC = Color.WHITE;
    public static final Color GRIS = new Color(0x4C5F56);
    public static final Color BORD = new Color(0x8A9C93);
    public static final Color LIGNE = new Color(0xDDE4E0);
    public static final Color JAUNE = new Color(0xFFCE1F);
    public static final Color ORANGE = new Color(0xE8A200);
    public static final Color ERREUR = new Color(0xA3231B);

    // Thème nocturne, pour les phases finales
    public static final Color NUIT = new Color(0x0C1D17);
    public static final Color NUIT_BARRE = new Color(0x071510);
    public static final Color NUIT_LIGNE = new Color(0x33564A);
    public static final Color NUIT_BORD = new Color(0x6F8C80);
    public static final Color NUIT_TEXTE = new Color(0xC9D8D0);

    private static final Map<String, Font> POLICES = new HashMap<>();

    private Theme() {
    }

    /** À appeler une fois, avant de créer la première fenêtre. */
    public static void installer() {
        for (String nom : new String[] {"Barlow-Regular", "Barlow-Medium", "Barlow-SemiBold",
                "Barlow-Bold", "BarlowCondensed-SemiBold", "BarlowCondensed-Bold"}) {
            Font police = chargerPolice(nom);
            POLICES.put(nom, police);
            // Nécessaire pour les textes HTML, qui cherchent la police par son nom.
            GraphicsEnvironment.getLocalGraphicsEnvironment().registerFont(police);
        }
        FlatLaf.registerCustomDefaultsSource("tournoi.theme");
        FlatLightLaf.setup();
        UIManager.put("defaultFont", texte(15));
        FlatLaf.updateUI();
        // Boutons des boîtes de dialogue de Swing
        UIManager.put("OptionPane.yesButtonText", "Oui");
        UIManager.put("OptionPane.noButtonText", "Non");
        UIManager.put("OptionPane.cancelButtonText", "Annuler");
        UIManager.put("OptionPane.okButtonText", "OK");
    }

    private static Font chargerPolice(String nom) {
        try (InputStream flux = Theme.class.getResourceAsStream("/tournoi/polices/" + nom + ".ttf")) {
            return Font.createFont(Font.TRUETYPE_FONT, flux);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        } catch (FontFormatException e) {
            throw new IllegalStateException("Police illisible : " + nom, e);
        }
    }

    /** Grands titres et chiffres, façon panneau de stade. */
    public static Font titre(float taille) {
        return POLICES.get("BarlowCondensed-Bold").deriveFont(taille);
    }

    public static Font sousTitre(float taille) {
        return POLICES.get("BarlowCondensed-SemiBold").deriveFont(taille);
    }

    public static Font texte(float taille) {
        return POLICES.get("Barlow-Regular").deriveFont(taille);
    }

    public static Font moyen(float taille) {
        return POLICES.get("Barlow-Medium").deriveFont(taille);
    }

    public static Font gras(float taille) {
        return POLICES.get("Barlow-SemiBold").deriveFont(taille);
    }

    /** Assombrit une couleur jusqu'à ce qu'un texte blanc y soit bien lisible (contraste d'au moins 5,5). */
    public static Color fondLisible(String couleur) {
        Color c = Color.decode(couleur);
        while (1.05 / (luminance(c) + 0.05) < 5.5) {
            c = new Color((int) (c.getRed() * 0.94), (int) (c.getGreen() * 0.94), (int) (c.getBlue() * 0.94));
        }
        return c;
    }

    private static double luminance(Color c) {
        return 0.2126 * lineaire(c.getRed()) + 0.7152 * lineaire(c.getGreen()) + 0.0722 * lineaire(c.getBlue());
    }

    private static double lineaire(int canal) {
        double v = canal / 255.0;
        return v <= 0.03928 ? v / 12.92 : Math.pow((v + 0.055) / 1.055, 2.4);
    }

    public static Color assombrir(Color c, double facteur) {
        return new Color((int) (c.getRed() * facteur), (int) (c.getGreen() * facteur), (int) (c.getBlue() * facteur));
    }
}
