package verbalizzazione.view.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import verbalizzazione.controller.VerbalizzazioneEsameController;
import verbalizzazione.exception.BeanException;
import verbalizzazione.exception.ControllerException;
import verbalizzazione.view.Schermata;

import java.io.IOException;

public class ControllerGraficoMatricolaStudente extends ControllerGrafico {

    @FXML
    private TextField matricolaField;
    @FXML
    private Label messaggioLabel;

    @Override
    protected void preparaSchermata() {
        this.matricolaField.setText(studente().getMatricola());
    }

    @FXML
    private void onAvantiClick() throws IOException {
        try {
            studente().setMatricola(this.matricolaField.getText());
            new VerbalizzazioneEsameController().votiDaApprovare(studente());
            cambiaSchermata(Schermata.VOTI_DA_APPROVARE);
        } catch (BeanException | ControllerException e) {
            this.messaggioLabel.setText(e.getMessage());
        }
    }

    @FXML
    private void onIndietroClick() throws IOException {
        logout();
    }
}
