package verbalizzazione.exception;

public class ControllerException extends Exception {

    public ControllerException(String messaggio) {
        super(messaggio);
    }

    public ControllerException(String messaggio, Throwable causa) {
        super(messaggio, causa);
    }
}
