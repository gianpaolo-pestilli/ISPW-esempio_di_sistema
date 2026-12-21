package verbalizzazione.view.cli;

import verbalizzazione.bean.DecisioneBean;
import verbalizzazione.bean.RiepilogoVerbaleBean;
import verbalizzazione.bean.StudenteBean;
import verbalizzazione.controller.VerbalizzazioneEsameController;
import verbalizzazione.exception.BeanException;
import verbalizzazione.exception.ControllerException;

import java.util.List;

public class ControllerGraficoStudenteCLI {

    private static final String INDIETRO = "0";

    private final ViewStudenteCLI view;
    private final StudenteBean studente;

    public ControllerGraficoStudenteCLI() {
        this.view = new ViewStudenteCLI();
        this.studente = new StudenteBean();
    }

    public void avvia() {
        if (accedi()) {
            areaStudente();
        }
    }

    private boolean accedi() {
        this.view.mostraIntestazione("AREA STUDENTE");
        while (true) {
            String matricola = this.view.chiedi("Matricola (0 per tornare alla scelta del ruolo):");
            if (matricola.trim().equals(INDIETRO)) {
                return false;
            }
            try {
                this.studente.setMatricola(matricola);
                new VerbalizzazioneEsameController().votiDaApprovare(this.studente);
                return true;
            } catch (BeanException | ControllerException e) {
                this.view.mostraErrore(e.getMessage());
            }
        }
    }

    private void areaStudente() {
        VerbalizzazioneEsameController controller = new VerbalizzazioneEsameController();
        while (true) {
            this.view.mostraIntestazione("VOTI DA APPROVARE - studente " + this.studente.getMatricola());
            List<RiepilogoVerbaleBean> voti;
            try {
                voti = controller.votiDaApprovare(this.studente);
            } catch (ControllerException e) {
                this.view.mostraErrore(e.getMessage());
                return;
            }
            if (voti.isEmpty()) {
                this.view.mostra("Nessun voto in attesa di approvazione.");
            }
            for (int i = 0; i < voti.size(); i++) {
                this.view.mostra((i + 1) + ") corso " + voti.get(i).getCodiceCorso() + " - voto " + voti.get(i).getVoto()
                        + " - professore " + voti.get(i).getCodiceProfessore());
            }
            String scelta = this.view.chiedi("Numero del voto da gestire (0 per logout):").trim();
            if (scelta.equals(INDIETRO)) {
                return;
            }
            int indice = indiceScelto(scelta, voti.size());
            if (indice >= 0) {
                decidi(controller, voti.get(indice));
            }
        }
    }

    private void decidi(VerbalizzazioneEsameController controller, RiepilogoVerbaleBean voto) {
        DecisioneBean decisione = new DecisioneBean(voto.getMatricola(), voto.getCodiceCorso());
        boolean rispostaValida = false;
        while (!rispostaValida) {
            try {
                decisione.setDecisione(this.view.chiedi("Accetti il voto? (s/n)"));
                rispostaValida = true;
            } catch (BeanException e) {
                this.view.mostraErrore(e.getMessage());
            }
        }
        try {
            this.view.mostra(controller.registraDecisione(decisione).getMessaggio());
        } catch (ControllerException e) {
            this.view.mostraErrore(e.getMessage());
        }
    }

    private int indiceScelto(String scelta, int dimensione) {
        try {
            int numero = Integer.parseInt(scelta);
            if (numero >= 1 && numero <= dimensione) {
                return numero - 1;
            }
        } catch (NumberFormatException e) {
            // ASsumiamo scelta non valida
        }
        this.view.mostraErrore("Scelta non valida");
        return -1;
    }
}
