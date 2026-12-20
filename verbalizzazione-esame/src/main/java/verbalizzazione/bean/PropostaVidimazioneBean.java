package verbalizzazione.bean;

public class PropostaVidimazioneBean {

    private final String matricola;
    private final String codiceCorso;
    private final String codiceProfessore;
    private final String voto;
    private final String firma;

    public PropostaVidimazioneBean(String matricola, String codiceCorso, String codiceProfessore, String voto, String firma) {
        this.matricola = matricola;
        this.codiceCorso = codiceCorso;
        this.codiceProfessore = codiceProfessore;
        this.voto = voto;
        this.firma = firma;
    }

    public String getMatricola() {
        return this.matricola;
    }

    public String getCodiceCorso() {
        return this.codiceCorso;
    }

    public String getCodiceProfessore() {
        return this.codiceProfessore;
    }

    public String getVoto() {
        return this.voto;
    }

    public String getFirma() {
        return this.firma;
    }
}
