package verbalizzazione.view.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import verbalizzazione.view.Schermata;

import java.io.IOException;

public class ControllerGraficoMenu extends ControllerGrafico {

    @FXML
    private Label benvenutoLabel;

    @Override
    protected void preparaSchermata() {
        this.benvenutoLabel.setText("Professore: " + verbaleInCorso().getCodiceProfessore());
    }

    @FXML
    private void onVerbalizzaClick() throws IOException {
        cambiaSchermata(Schermata.STUDENTE_CORSO);
    }

    @FXML
    private void onVerbaliDaFirmareClick() throws IOException {
        cambiaSchermata(Schermata.VERBALI_DA_FIRMARE);
    }

    @FXML
    private void onLogoutClick() throws IOException {
        logout();
    }
}
