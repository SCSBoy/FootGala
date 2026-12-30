package tournoi.exception;

public class NomInvalideException extends TournoiException {

    private static final long serialVersionUID = 1L;

    public NomInvalideException() {
        super("Donnez un nom à l'équipe.");
    }
}
