package verbalizzazione.bean;

public class PropostaVotoBean {

    private final String codiceCorso;
    private final String voto;

    public PropostaVotoBean(String codiceCorso, String voto) {
        this.codiceCorso = codiceCorso;
        this.voto = voto;
    }

    public String getCodiceCorso() {
        return this.codiceCorso;
    }

    public String getVoto() {
        return this.voto;
    }
}
