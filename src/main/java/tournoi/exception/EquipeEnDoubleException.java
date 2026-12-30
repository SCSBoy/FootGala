package tournoi.exception;

/** Deux équipes portent le même nom. */
public class EquipeEnDoubleException extends TournoiException {

    private static final long serialVersionUID = 1L;

    public EquipeEnDoubleException(String nom) {
        super("« " + nom + " » existe déjà. Choisissez un autre nom.");
    }
}
