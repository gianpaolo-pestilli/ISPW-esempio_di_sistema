package verbalizzazione.bean;

import verbalizzazione.exception.BeanException;

public class ProfessoreBean {

    private String codiceProfessore;

    public ProfessoreBean() {
        this.codiceProfessore = "";
    }

    public void setCodiceProfessore(String codiceProfessore) throws BeanException {
        if (codiceProfessore == null || codiceProfessore.trim().isEmpty()) {
            throw new BeanException("Il codice del professore è obbligatorio");
        }
        this.codiceProfessore = codiceProfessore.trim();
    }

    public String getCodiceProfessore() {
        return this.codiceProfessore;
    }
}