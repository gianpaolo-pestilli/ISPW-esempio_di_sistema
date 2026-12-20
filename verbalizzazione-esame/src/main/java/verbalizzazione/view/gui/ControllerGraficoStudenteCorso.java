package verbalizzazione.view.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import verbalizzazione.exception.BeanException;
import verbalizzazione.view.Schermata;

import java.io.IOException;

public class ControllerGraficoStudenteCorso extends ControllerGrafico {

    @FXML
    private TextField matricolaField;
    @FXML
    private TextField corsoField;
    @FXML
    private Label messaggioLabel;

    @Override
    protected void preparaSchermata() {
        this.matricolaField.setText(verbaleInCorso().getMatricola());
        this.corsoField.setText(verbaleInCorso().getCodiceCorso());
    }

    @FXML
    private void onAvantiClick() throws IOException {
        try {
            verbaleInCorso().setMatricola(this.matricolaField.getText());
            verbaleInCorso().setCodiceCorso(this.corsoField.getText());
            cambiaSchermata(Schermata.VOTO);
        } catch (BeanException e) {
            this.messaggioLabel.setText(e.getMessage());
        }
    }

    @FXML
    private void onIndietroClick() throws IOException {
        cambiaSchermata(Schermata.MENU);
    }
}
