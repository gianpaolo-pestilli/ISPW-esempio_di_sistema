package verbalizzazione.model;

public class VerbaleEsame {

    private final Studente studente;
    private final Corso corso;
    private final Professore verbalizzante;
    private final Voto voto;

    private boolean votoAccettato;
    private String firma;
    private boolean vidimato;

    public VerbaleEsame(Studente studente, Corso corso, Professore verbalizzante, Voto voto) {
        this.studente = studente;
        this.corso = corso;
        this.verbalizzante = verbalizzante;
        this.voto = voto;
        this.votoAccettato = false;
        this.firma = "";                 // il professore non ha ancora firmato
        this.vidimato = false;
    }

    public VerbaleEsame(Studente studente, Corso corso, Professore verbalizzante, Voto voto, String firma) {
        this.studente = studente;
        this.corso = corso;
        this.verbalizzante = verbalizzante;
        this.voto = voto;
        this.votoAccettato = true;
        this.firma = firma;
        this.vidimato = true;
    }

    public void registraDecisione(boolean accettato) {
        this.votoAccettato = accettato;
    }

    public boolean accettato() {
        return this.votoAccettato;
    }

    public void validaDalProfessore() {
        this.firma = this.verbalizzante.firma(this);
    }

    public void vidima() {
        this.vidimato = true;
    }

    public boolean riguarda(String matricola, String codiceCorso) {
        return this.studente.matricola().equals(matricola) && this.corso.codice().equals(codiceCorso);
    }

    public String contenutoDaFirmare() {
        return this.studente.matricola() + ";" + this.corso.codice() + ";" + this.voto.valutazione();
    }

    public String matricolaStudente() {
        return this.studente.matricola();
    }

    public String codiceCorso() {
        return this.corso.codice();
    }

    public String codiceVerbalizzante() {
        return this.verbalizzante.codice();
    }

    public String descrizioneVoto() {
        return this.voto.descrizione();
    }

    public Voto votoVerbalizzato() {
        return new Voto(this.voto);
    }

    public String firma() {
        return this.firma;
    }

    public boolean isVidimato(){return this.vidimato;} // Inserito solo per evitare smell di SonarCloud
}
