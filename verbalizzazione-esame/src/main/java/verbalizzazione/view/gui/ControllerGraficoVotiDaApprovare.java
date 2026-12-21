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

public class ControllerGraficoVotiDaApprovare extends ControllerGrafico {

    @FXML
    private Label studenteLabel;
    @FXML
    private ListView<String> votiList;
    @FXML
    private Label messaggioLabel;

    private List<RiepilogoVerbaleBean> voti;

    public ControllerGraficoVotiDaApprovare() {
        this.voti = new ArrayList<>();
    }

    @Override
    protected void preparaSchermata() {
        this.studenteLabel.setText("Studente: " + studente().getMatricola());
        aggiornaLista();
    }

    private void aggiornaLista() {
        this.votiList.getItems().clear();
        try {
            this.voti = new VerbalizzazioneEsameController().votiDaApprovare(studente());
            for (RiepilogoVerbaleBean voto : this.voti) {
                this.votiList.getItems().add("Corso " + voto.getCodiceCorso() + " - voto " + voto.getVoto()
                        + " - professore " + voto.getCodiceProfessore());
            }
        } catch (ControllerException e) {
            this.messaggioLabel.setText(e.getMessage());
        }
    }

    @FXML
    private void onAccettaClick() {
        decidi("s");
    }

    @FXML
    private void onRifiutaClick() {
        decidi("n");
    }

    private void decidi(String scelta) {
        int indice = this.votiList.getSelectionModel().getSelectedIndex();
        if (indice < 0) {
            this.messaggioLabel.setText("Seleziona un voto");
            return;
        }
        RiepilogoVerbaleBean voto = this.voti.get(indice);
        DecisioneBean decisione = new DecisioneBean(voto.getMatricola(), voto.getCodiceCorso());
        try {
            decisione.setDecisione(scelta);
            this.messaggioLabel.setText(new VerbalizzazioneEsameController().registraDecisione(decisione).getMessaggio());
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
