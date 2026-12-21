package verbalizzazione.view.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import verbalizzazione.bean.DecisioneBean;
import verbalizzazione.bean.RiepilogoVerbaleBean;
import verbalizzazione.controller.VerbalizzazioneEsameController;
import verbalizzazione.exception.BeanException;
import verbalizzazione.exception.ControllerException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ControllerGraficoVerbaliDaVidimare extends ControllerGrafico {

    @FXML
    private ListView<String> verbaliList;
    @FXML
    private Label messaggioLabel;

    private List<RiepilogoVerbaleBean> verbali;

    public ControllerGraficoVerbaliDaVidimare() {
        this.verbali = new ArrayList<>();
    }

    @Override
    protected void preparaSchermata() {
        aggiornaLista();
    }

    private void aggiornaLista() {
        this.verbaliList.getItems().clear();
        try {
            this.verbali = new VerbalizzazioneEsameController().verbaliDaVidimare();
            for (RiepilogoVerbaleBean verbale : this.verbali) {
                this.verbaliList.getItems().add("Studente " + verbale.getMatricola() + " - corso " + verbale.getCodiceCorso()
                        + " - voto " + verbale.getVoto() + " - prof. " + verbale.getCodiceProfessore());
            }
        } catch (ControllerException e) {
            this.messaggioLabel.setText(e.getMessage());
        }
    }

    @FXML
    private void onVidimaClick() {
        decidi("s");
    }

    @FXML
    private void onNonVidimareClick() {
        decidi("n");
    }

    private void decidi(String scelta) {
        int indice = this.verbaliList.getSelectionModel().getSelectedIndex();
        if (indice < 0) {
            this.messaggioLabel.setText("Seleziona un verbale");
            return;
        }
        RiepilogoVerbaleBean verbale = this.verbali.get(indice);
        DecisioneBean vidimazione = new DecisioneBean(verbale.getMatricola(), verbale.getCodiceCorso());
        try {
            vidimazione.setDecisione(scelta);
            this.messaggioLabel.setText(new VerbalizzazioneEsameController().vidimaVerbale(vidimazione).getMessaggio());
        } catch (BeanException | ControllerException e) {
            this.messaggioLabel.setText(e.getMessage());
        }
        aggiornaLista();
    }

    @FXML
    private void onLogoutClick() throws IOException {
        logout();
    }
}
