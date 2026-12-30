package tournoi.exception;

/** Une équipe n'a pas de joueur, donc pas de buteur possible. */
public class EquipeIncompleteException extends TournoiException {

    private static final long serialVersionUID = 1L;

    public EquipeIncompleteException(String nom) {
        super("« " + nom + " » n'a aucun joueur. Ajoutez-en avant le tirage.");
    }
}