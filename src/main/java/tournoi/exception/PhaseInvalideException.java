package tournoi.exception;
/** L'action demandée ne correspond pas à la phase en cours. */
public class PhaseInvalideException extends TournoiException {
 private static final long serialVersionUID = 1L;
 public PhaseInvalideException(String message) {
 super(message);
 }
}
