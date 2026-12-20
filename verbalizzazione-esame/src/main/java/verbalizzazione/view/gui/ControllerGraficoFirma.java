package verbalizzazione.view.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import verbalizzazione.bean.EsitoBean;
import verbalizzazione.controller.VerbalizzazioneEsameController;
import verbalizzazione.exception.ControllerException;
import verbalizzazione.view.Schermata;

import java.io.IOException;

public class ControllerGraficoFirma extends ControllerGrafico {

    @FXML
    private Label riepilogoLabel;
    @FXML
    private Label messaggioLabel;

    @Override
    protected void preparaSchermata() {
        this.riepilogoLabel.setText("Studente: " + verbaleInCorso().getMatricola()
                + "\nCorso: " + verbaleInCorso().getCodiceCorso()
                + "\nVoto: " + verbaleInCorso().getVotoDaMostrare()
                + "\n\nLo studente ha accettato il voto.");
    }

    @FXML
    private void onFirmaClick() throws IOException {
        VerbalizzazioneEsameController controller = new VerbalizzazioneEsameController();
        try {
            registraEsito(controller.firmaVerbale(verbaleInCorso()));
        } catch (ControllerException e) {
            registraEsito(new EsitoBean(e.getMessage()));
        }
        cambiaSchermata(Schermata.ESITO);
    }

    // Tornare indietro dopo aver compilato il verbale significa annullarlo
    @FXML
    private void onIndietroClick() throws IOException {
        VerbalizzazioneEsameController controller = new VerbalizzazioneEsameController();
        try {
            controller.annullaVerbale(verbaleInCorso());
            cambiaSchermata(Schermata.VOTO);
        } catch (ControllerException e) {
            this.messaggioLabel.setText(e.getMessage());
        }
    }
}
