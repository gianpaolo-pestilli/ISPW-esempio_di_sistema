
package verbalizzazione.view.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import verbalizzazione.view.Schermata;

import java.io.IOException;

public class ControllerGraficoEsito extends ControllerGrafico {

    @FXML
    private Label esitoLabel;

    @Override
    protected void preparaSchermata() {
        this.esitoLabel.setText(ultimoEsito().getMessaggio());
    }

    @FXML
    private void onMenuClick() throws IOException {
        verbaleInCorso().svuotaDatiEsame();
        cambiaSchermata(Schermata.MENU);
    }
}
