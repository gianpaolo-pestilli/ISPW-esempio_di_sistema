package verbalizzazione.bean;

import verbalizzazione.exception.BeanException;

public class DecisioneBean {

    private final String matricola;
    private final String codiceCorso;
    private boolean positiva;

    public DecisioneBean(String matricola, String codiceCorso) {
        this.matricola = matricola;
        this.codiceCorso = codiceCorso;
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

    public String getMatricola() {
        return this.matricola;
    }

    public String getCodiceCorso() {
        return this.codiceCorso;
    }

    public boolean isPositiva() {
        return this.positiva;
    }
}
