package tournoi;
import java.util.ArrayList;
import java.util.List;
import tournoi.exception.TournoiException;
import tournoi.modele.But;
import tournoi.modele.Equipe;
import tournoi.modele.Joueur;
import tournoi.modele.Match;
/** Petites méthodes communes aux tests. */
final class Aide {
    private Aide() {
    }
    static Equipe equipe(String nom) {
        Equipe e = new Equipe(nom);
        try {
            e.ajouterJoueur(new Joueur("Joueur de " + nom, "Attaquant", 9));
        } catch (TournoiException ex) {
            throw new IllegalStateException(ex);
        }
        return e; 
    }
    /** Une liste de buts qui correspond au score donné. */
    static List<But> buts(Match m, int scoreA, int scoreB) throws
TournoiException {
    List<But> buts = new ArrayList<>();
    for (int i = 0; i < scoreA; i++) buts.add(new
But(buteur(m.getEquipeA()), m.getEquipeA(), 10 + i, false));
    for (int i = 0; i < scoreB; i++) buts.add(new
But(buteur(m.getEquipeB()), m.getEquipeB(), 50 + i, false));
        return buts;
    }
    static void jouer(Match m, int scoreA, int scoreB) throws
TournoiException {
        m.enregistrerScore(scoreA, scoreB, buts(m, scoreA, scoreB));
    }
    private static Joueur buteur(Equipe e) {
        return e.getJoueurs().get(0);
    }
}
