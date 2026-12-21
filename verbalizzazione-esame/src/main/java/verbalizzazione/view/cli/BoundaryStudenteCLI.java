package verbalizzazione.view.cli;

import verbalizzazione.bean.RiepilogoVerbaleBean;
import verbalizzazione.view.BoundaryStudente;
public class BoundaryStudenteCLI implements BoundaryStudente {

    private final String blu;
    private final String reset;

    public BoundaryStudenteCLI() {
        this.blu = "\u001B[34m";
        this.reset = "\u001B[0m";
    }

    @Override
    public void notificaVotoDaApprovare(RiepilogoVerbaleBean verbale) {
        System.out.println(this.blu + "[NOTIFICA per lo studente " + verbale.getMatricola() + "] nuovo voto da approvare: corso "
                + verbale.getCodiceCorso() + ", voto " + verbale.getVoto() + this.reset);
    }
}
