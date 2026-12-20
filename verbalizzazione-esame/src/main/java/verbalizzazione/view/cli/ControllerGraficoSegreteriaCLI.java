package verbalizzazione.view.cli;

import verbalizzazione.bean.DecisioneBean;
import verbalizzazione.bean.PropostaVidimazioneBean;
import verbalizzazione.exception.BeanException;
import verbalizzazione.exception.ViewException;
import verbalizzazione.view.BoundarySegreteria;

public class ControllerGraficoSegreteriaCLI implements BoundarySegreteria {

    private final ViewSegreteriaCLI view;

    public ControllerGraficoSegreteriaCLI() {
        this.view = new ViewSegreteriaCLI();
    }

    @Override
    public DecisioneBean richiestaVidimazione(PropostaVidimazioneBean proposta) throws ViewException {
        this.view.mostraRichiesta(proposta.getMatricola(), proposta.getCodiceCorso(), proposta.getVoto(),
                proposta.getCodiceProfessore(), proposta.getFirma());

        DecisioneBean vidimazione = new DecisioneBean();
        boolean rispostaValida = false;
        while (!rispostaValida) {
            try {
                vidimazione.setDecisione(this.view.chiediVidimazione());
                rispostaValida = true;
            } catch (BeanException e) {
                this.view.mostraErrore(e.getMessage());
            }
        }
        return vidimazione;
    }
}
