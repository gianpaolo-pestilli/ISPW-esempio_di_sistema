package verbalizzazione.view.cli;

import verbalizzazione.bean.DecisioneBean;
import verbalizzazione.bean.RiepilogoVerbaleBean;
import verbalizzazione.controller.VerbalizzazioneEsameController;
import verbalizzazione.exception.BeanException;
import verbalizzazione.exception.ControllerException;

import java.util.List;

public class ControllerGraficoSegreteriaCLI {

    private static final String INDIETRO = "0";

    private final ViewSegreteriaCLI view;

    public ControllerGraficoSegreteriaCLI() {
        this.view = new ViewSegreteriaCLI();
    }


    public void avvia() {
        VerbalizzazioneEsameController controller = new VerbalizzazioneEsameController();
        while (true) {
            this.view.mostraIntestazione("SEGRETERIA - VERBALI DA VIDIMARE");
            List<RiepilogoVerbaleBean> verbali;
            try {
                verbali = controller.verbaliDaVidimare();
            } catch (ControllerException e) {
                this.view.mostraErrore(e.getMessage());
                return;
            }
            if (verbali.isEmpty()) {
                this.view.mostra("Nessun verbale da vidimare.");
            }
            for (int i = 0; i < verbali.size(); i++) {
                RiepilogoVerbaleBean verbale = verbali.get(i);
                this.view.mostra((i + 1) + ") studente " + verbale.getMatricola() + " - corso " + verbale.getCodiceCorso()
                        + " - voto " + verbale.getVoto() + " - prof. " + verbale.getCodiceProfessore()
                        + " - firma " + verbale.getFirma());
            }
            String scelta = this.view.chiedi("Numero del verbale da gestire (0 per logout):").trim();
            if (scelta.equals(INDIETRO)) {
                return;
            }
            int indice = indiceScelto(scelta, verbali.size());
            if (indice >= 0) {
                vidima(controller, verbali.get(indice));
            }
        }
    }

    private void vidima(VerbalizzazioneEsameController controller, RiepilogoVerbaleBean verbale) {
        DecisioneBean vidimazione = new DecisioneBean(verbale.getMatricola(), verbale.getCodiceCorso());
        boolean rispostaValida = false;
        while (!rispostaValida) {
            try {
                vidimazione.setDecisione(this.view.chiedi("Vidimare il verbale? (s/n)"));
                rispostaValida = true;
            } catch (BeanException e) {
                this.view.mostraErrore(e.getMessage());
            }
        }
        try {
            this.view.mostra(controller.vidimaVerbale(vidimazione).getMessaggio());
        } catch (ControllerException e) {
            this.view.mostraErrore(e.getMessage());
        }
    }

    // Restituisce l'indice nella lista, oppure -1 se la scelta non è valida
    private int indiceScelto(String scelta, int dimensione) {
        try {
            int numero = Integer.parseInt(scelta);
            if (numero >= 1 && numero <= dimensione) {
                return numero - 1;
            }
        } catch (NumberFormatException e) {
            // Assumiamo una scelta non valida
        }
        this.view.mostraErrore("Scelta non valida");
        return -1;
    }
}
