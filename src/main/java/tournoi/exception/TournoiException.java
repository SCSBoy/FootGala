package tournoi.exception;

/**
 * Classe mère de toutes les erreurs liées aux règles du tournoi.
 * Elle est contrôlée (hérite de Exception) : le compilateur oblige à traiter l'erreur.
 */
public abstract class TournoiException extends Exception {

    private static final long serialVersionUID = 1L;

    protected TournoiException(String message) {
        super(message);
    }

    protected TournoiException(String message, Throwable cause) {
        super(message, cause);
    }
}

