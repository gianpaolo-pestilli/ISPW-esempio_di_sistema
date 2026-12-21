package verbalizzazione.view.cli;

import verbalizzazione.bean.RiepilogoVerbaleBean;
import verbalizzazione.view.BoundarySegreteria;

public class BoundarySegreteriaCLI implements BoundarySegreteria {

    private final String rosa;
    private final String reset;

    public BoundarySegreteriaCLI() {
        this.rosa = "\u001B[35m";
        this.reset = "\u001B[0m";
    }

    @Override
    public void notificaVerbaleDaVidimare(RiepilogoVerbaleBean verbale) {
        System.out.println(this.rosa + "[NOTIFICA per la segreteria] nuovo verbale da vidimare: studente " + verbale.getMatricola()
                + ", corso " + verbale.getCodiceCorso() + ", voto " + verbale.getVoto() + this.reset);
    }
}
