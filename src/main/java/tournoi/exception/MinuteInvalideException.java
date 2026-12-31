package tournoi.exception;
/** La minute d'un but est hors du temps de jeu. */
public class MinuteInvalideException extends TournoiException {
    private static final long serialVersionUID = 1L;
    
    public MinuteInvalideException(int minute) {
        super("La minute " + minute + " n'est pas valide. Elle doit être comprise entre 1 et 120.");
    }
}
