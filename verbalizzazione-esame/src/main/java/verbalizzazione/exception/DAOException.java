
package verbalizzazione.exception;

public class DAOException extends Exception {

    public DAOException(String messaggio) {
        super(messaggio);
    }

    public DAOException(String messaggio, Throwable causa) {
        super(messaggio, causa);
    }
}
