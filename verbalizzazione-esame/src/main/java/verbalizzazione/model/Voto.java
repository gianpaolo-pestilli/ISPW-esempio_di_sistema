package verbalizzazione.model;

public class Voto {

    private static final int LODE = 31;

    private final int valutazione;
    private final ScaleDiVoti scala;

    public Voto(int valutazione, ScaleDiVoti scala) {
        this.valutazione = valutazione;
        this.scala = scala;
    }

    public Voto(Voto altro) {
        this.valutazione = altro.valutazione;
        this.scala = altro.scala;
    }

    public int valutazione() {
        return this.valutazione;
    }

    public ScaleDiVoti scalaDiRiferimento() {
        return this.scala;
    }

    public boolean corrisponde(int valutazione, ScaleDiVoti scala) {
        return this.valutazione == valutazione && this.scala == scala;
    }

    public String descrizione() {
        if (this.scala == ScaleDiVoti.TRENTESIMI && this.valutazione == LODE) {
            return "30 e lode";
        }
        int massimo = switch (this.scala) {
            case TRENTESIMI -> 30;
            case CENTESIMI -> 100;
            case CENTODECIMI -> 110;
            case DECIMI -> 10;
        };
        return this.valutazione + "/" + massimo;
    }
}
