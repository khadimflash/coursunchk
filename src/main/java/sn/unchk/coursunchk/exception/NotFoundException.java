package sn.unchk.coursunchk.exception;

/** Ressource introuvable : renvoie une erreur HTTP 404. */
public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
        super(message);
    }
}
