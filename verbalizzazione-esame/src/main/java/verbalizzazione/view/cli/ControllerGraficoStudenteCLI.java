package verbalizzazione.view.cli;

import verbalizzazione.bean.DecisioneBean;
import verbalizzazione.bean.PropostaVotoBean;
import verbalizzazione.exception.BeanException;
import verbalizzazione.exception.ViewException;
import verbalizzazione.view.BoundaryStudente;

public class ControllerGraficoStudenteCLI implements BoundaryStudente {

    private final ViewStudenteCLI view;

    public ControllerGraficoStudenteCLI() {
        this.view = new ViewStudenteCLI();
    }

    @Override
    public DecisioneBean richiestaApprovazione(PropostaVotoBean proposta) throws ViewException {
        this.view.mostraProposta(proposta.getCodiceCorso(), proposta.getVoto());

        DecisioneBean decisione = new DecisioneBean();
        boolean rispostaValida = false;
        while (!rispostaValida) {
            try {
                decisione.setDecisione(this.view.chiediDecisione());
                rispostaValida = true;
            } catch (BeanException e) {
                this.view.mostraErrore(e.getMessage());
            }
        }
        return decisione;
    }
}
