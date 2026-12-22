package verbalizzazione.view.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import verbalizzazione.bean.RiepilogoVerbaleBean;
import verbalizzazione.controller.VerbalizzazioneEsameController;
import verbalizzazione.exception.BeanException;
import verbalizzazione.exception.ControllerException;
import verbalizzazione.view.Schermata;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ControllerGraficoVerbaliDaFirmare extends ControllerGrafico {

    @FXML
    private ListView<String> verbaliList;
    @FXML
    private Label messaggioLabel;

    private List<RiepilogoVerbaleBean> verbali;

    public ControllerGraficoVerbaliDaFirmare() {
        this.verbali = new ArrayList<>();
    }

    @Override
    protected void preparaSchermata() {
        aggiornaLista();
    }

    private void aggiornaLista() {
        this.verbaliList.getItems().clear();
        try {
            this.verbali = new VerbalizzazioneEsameController().verbaliDaFirmare(professore());
            for (RiepilogoVerbaleBean verbale : this.verbali) {
                this.verbaliList.getItems().add("Studente " + verbale.getMatricola() + " - corso "
                        + verbale.getCodiceCorso() + " - voto " + verbale.getVoto());
            }
        } catch (BeanException | ControllerException e) {
            this.messaggioLabel.setText(e.getMessage());
        }
    }

    @FXML
    private void onFirmaClick() {
        int indice = this.verbaliList.getSelectionModel().getSelectedIndex();
        if (indice < 0) {
            this.messaggioLabel.setText("Seleziona un verbale da firmare");
            return;
        }
        try {
            this.messaggioLabel.setText(new VerbalizzazioneEsameController().firmaVerbale(this.verbali.get(indice)).getMessaggio());
        } catch (ControllerException e) {
            this.messaggioLabel.setText(e.getMessage());
        }
        aggiornaLista();
    }

    @FXML
    private void onIndietroClick() throws IOException {
        cambiaSchermata(Schermata.MENU);
    }
}