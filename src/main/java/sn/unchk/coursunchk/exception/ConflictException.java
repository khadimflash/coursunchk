package sn.unchk.coursunchk.exception;

/** Conflit avec l'état actuel des données (doublon, règle métier) : renvoie une erreur HTTP 409. */
public class ConflictException extends RuntimeException {
    public ConflictException(String message) {
        super(message);
    }
}
