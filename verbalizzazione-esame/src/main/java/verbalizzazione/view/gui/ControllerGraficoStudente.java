package verbalizzazione.view.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import verbalizzazione.bean.PropostaVotoBean;

public class ControllerGraficoStudente {

    @FXML
    private Label propostaLabel;

    private String scelta;

    public ControllerGraficoStudente() {
        this.scelta = "n";      // se lo studente chiude la finestra senza scegliere, rifiuta
    }

    public void mostraProposta(PropostaVotoBean proposta) {
        this.propostaLabel.setText("Corso: " + proposta.getCodiceCorso() + "\nVoto proposto: " + proposta.getVoto());
    }

    public String sceltaEffettuata() {
        return this.scelta;
    }

    @FXML
    private void onAccettaClick() {
        this.scelta = "s";
        chiudiFinestra();
    }

    @FXML
    private void onRifiutaClick() {
        this.scelta = "n";
        chiudiFinestra();
    }

    private void chiudiFinestra() {
        Stage finestra = (Stage) this.propostaLabel.getScene().getWindow();
        finestra.close();
    }
}
