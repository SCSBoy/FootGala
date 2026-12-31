package tournoi.exception;

public class ScoreNegatifException extends TournoiException {
    private static final long serialVersionUID = 1L;
    
    public ScoreNegatifException() {
        super("Un score ne peut pas être négatif.");
    }
}


