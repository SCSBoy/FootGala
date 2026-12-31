package tournoi.exception;
/** Le nombre de buteurs ne correspond pas au score. */
public class ButeursIncoherentsException extends TournoiException {
    private static final long serialVersionUID = 1L;
    
    public ButeursIncoherentsException() {
        super("Le nombre de buteurs ne correspond pas au score.");
    }
}