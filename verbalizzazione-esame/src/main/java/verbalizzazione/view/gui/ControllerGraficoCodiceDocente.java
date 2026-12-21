package verbalizzazione.view.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import verbalizzazione.controller.VerbalizzazioneEsameController;
import verbalizzazione.exception.BeanException;
import verbalizzazione.exception.ControllerException;
import verbalizzazione.view.Schermata;

import java.io.IOException;

public class ControllerGraficoCodiceDocente extends ControllerGrafico {

    @FXML
    private TextField codiceField;
    @FXML
    private Label messaggioLabel;

    @Override
    protected void preparaSchermata() {
        this.codiceField.setText(verbaleInCorso().getCodiceProfessore());
    }

    @FXML
    private void onAvantiClick() throws IOException {
        try {
            verbaleInCorso().setCodiceProfessore(this.codiceField.getText());

            new VerbalizzazioneEsameController().verbaliDaFirmare(verbaleInCorso());

            cambiaSchermata(Schermata.MENU);
        } catch (BeanException | ControllerException e) {
            this.messaggioLabel.setText(e.getMessage());
        }
    }

    @FXML
    private void onIndietroClick() throws IOException {
        logout();
    }
}
