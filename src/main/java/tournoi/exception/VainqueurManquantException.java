package tournoi.exception;
/** Un match à élimination n'a pas encore de vainqueur. */
public class VainqueurManquantException extends TournoiException {
 private static final long serialVersionUID = 1L;
 public VainqueurManquantException(int numero) {
 super("Le match n° " + numero + " n'a pas de vainqueur.");
 }
}