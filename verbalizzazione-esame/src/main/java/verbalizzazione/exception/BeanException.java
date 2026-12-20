package verbalizzazione.exception;

public class BeanException extends Exception {

    public BeanException(String messaggio) {
        super(messaggio);
    }
    public BeanException(String messaggio, Throwable causa) {
        super(messaggio, causa);
    }
}
