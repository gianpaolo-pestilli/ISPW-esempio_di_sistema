package verbalizzazione.view.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import verbalizzazione.exception.BeanException;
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
            cambiaSchermata(Schermata.MENU);
        } catch (BeanException e) {
            this.messaggioLabel.setText(e.getMessage());
        }
    }

    @FXML
    private void onEsciClick() throws IOException {
        chiudiApplicazione();
    }
}
