package verbalizzazione.bean;

import verbalizzazione.exception.BeanException;

public class VerbaleBean {

    private static final int VOTO_MINIMO = 18;
    private static final int VOTO_MASSIMO = 31;     // 31 = 30 e lode

    private String codiceProfessore;
    private String matricola;
    private String codiceCorso;
    private int voto;

    public VerbaleBean() {
        this.codiceProfessore = "";
        this.matricola = "";
        this.codiceCorso = "";
        this.voto = 0;
    }

    public void setCodiceProfessore(String codiceProfessore) throws BeanException {
        this.codiceProfessore = obbligatorio(codiceProfessore, "Il codice del professore");
    }

    public void setMatricola(String matricola) throws BeanException {
        String valore = obbligatorio(matricola, "La matricola");
        if (!valore.matches("\\d+")) {
            throw new BeanException("La matricola deve contenere solo cifre");
        }
        this.matricola = valore;
    }

    public void setCodiceCorso(String codiceCorso) throws BeanException {
        this.codiceCorso = obbligatorio(codiceCorso, "Il codice del corso").toUpperCase();
    }

    public void setVoto(String voto) throws BeanException {
        String valore = obbligatorio(voto, "Il voto");
        int numero;
        try {
            numero = Integer.parseInt(valore);
        } catch (NumberFormatException e) {
            throw new BeanException("Il voto deve essere un numero intero", e);
        }
        if (numero < VOTO_MINIMO || numero > VOTO_MASSIMO) {
            throw new BeanException("Il voto deve essere compreso tra " + VOTO_MINIMO + " e " + VOTO_MASSIMO + " (31 = 30 e lode)");
        }
        this.voto = numero;
    }

    private String obbligatorio(String valore, String nomeCampo) throws BeanException {
        if (valore == null || valore.trim().isEmpty()) {
            throw new BeanException(nomeCampo + " è obbligatorio");
        }
        return valore.trim();
    }

    public void svuotaDatiEsame() {
        this.matricola = "";
        this.codiceCorso = "";
        this.voto = 0;
    }

    public String getCodiceProfessore() {
        return this.codiceProfessore;
    }

    public String getMatricola() {
        return this.matricola;
    }

    public String getCodiceCorso() {
        return this.codiceCorso;
    }

    public int getVoto() {
        return this.voto;
    }

    public String getVotoDaMostrare() {
        if (this.voto == VOTO_MASSIMO) {
            return "30 e lode";
        }
        return this.voto + "/30";
    }
}
