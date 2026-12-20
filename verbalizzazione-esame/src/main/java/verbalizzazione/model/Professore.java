package verbalizzazione.model;

public class Professore {

    private final String codice;

    public Professore(String codice) {
        this.codice = codice;
    }

    public String codice() {
        return this.codice;
    }

    public String firma(VerbaleEsame verbale) {
        return "FIRMA-" + this.codice + "-" + Integer.toHexString((this.codice + verbale.contenutoDaFirmare()).hashCode());
    }
}
