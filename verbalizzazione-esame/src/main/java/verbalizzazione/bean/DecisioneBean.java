

package verbalizzazione.bean;

import verbalizzazione.exception.BeanException;

public class DecisioneBean {

    private boolean positiva;

    public DecisioneBean() {
        this.positiva = false;
    }

    public void setDecisione(String scelta) throws BeanException {
        String valore = (scelta == null) ? "" : scelta.trim().toLowerCase();
        switch (valore) {
            case "s" -> this.positiva = true;
            case "n" -> this.positiva = false;
            default -> throw new BeanException("Rispondere con s oppure n");
        }
    }

    public boolean isPositiva() {
        return this.positiva;
    }
}
