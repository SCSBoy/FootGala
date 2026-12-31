package tournoi.exception;

public class MatchDejaJoueException extends TournoiException {
    private static final long serialVersionUID = 1L;

    public MatchDejaJoueException(int numero) {
        super("Le match n° " + numero + " est déjà joué.");
    } 

}
