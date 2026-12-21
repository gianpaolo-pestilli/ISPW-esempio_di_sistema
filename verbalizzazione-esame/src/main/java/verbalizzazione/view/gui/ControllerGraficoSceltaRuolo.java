package verbalizzazione.view.gui;

import javafx.fxml.FXML;
import verbalizzazione.view.Schermata;

import java.io.IOException;

public class ControllerGraficoSceltaRuolo extends ControllerGrafico {

    @Override
    protected void preparaSchermata() {
        // Nessun dato da mostrare
    }

    @FXML
    private void onProfessoreClick() throws IOException {
        cambiaSchermata(Schermata.CODICE_DOCENTE);
    }

    @FXML
    private void onStudenteClick() throws IOException {
        cambiaSchermata(Schermata.MATRICOLA_STUDENTE);
    }

    @FXML
    private void onSegreteriaClick() throws IOException {
        cambiaSchermata(Schermata.VERBALI_DA_VIDIMARE);
    }

    @FXML
    private void onEsciClick() {
        chiudiApplicazione();
    }
}
