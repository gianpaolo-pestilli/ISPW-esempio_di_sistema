package verbalizzazione.bean;

import verbalizzazione.exception.BeanException;

public class StudenteBean {

    private String matricola;

    public StudenteBean() {
        this.matricola = "";
    }

    public void setMatricola(String matricola) throws BeanException {
        if (matricola == null || matricola.trim().isEmpty()) {
            throw new BeanException("La matricola è obbligatoria");
        }
        String valore = matricola.trim();
        if (!valore.matches("\\d+")) {
            throw new BeanException("La matricola deve contenere solo cifre");
        }
        this.matricola = valore;
    }

    public String getMatricola() {
        return this.matricola;
    }
}
