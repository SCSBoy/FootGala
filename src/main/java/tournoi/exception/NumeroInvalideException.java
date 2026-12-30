package tournoi.exception;

/** Le numéro d'un joueur est hors limites ou déjà pris. */
public class NumeroInvalideException extends TournoiException {

    private static final long serialVersionUID = 1L;

    public NumeroInvalideException(int numero) {
        super("Le numéro " + numero + " n'est pas disponible. Choisissez un numéro libre entre 1 et 99.");
    }
}