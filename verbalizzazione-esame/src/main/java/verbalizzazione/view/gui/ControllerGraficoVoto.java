package verbalizzazione.view.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import verbalizzazione.bean.DecisioneBean;
import verbalizzazione.bean.EsitoBean;
import verbalizzazione.controller.VerbalizzazioneEsameController;
import verbalizzazione.exception.BeanException;
import verbalizzazione.exception.ControllerException;
import verbalizzazione.view.Schermata;

import java.io.IOException;

public class ControllerGraficoVoto extends ControllerGrafico {

    @FXML
    private Label riepilogoLabel;
    @FXML
    private TextField votoField;
    @FXML
    private Label messaggioLabel;

    @Override
    protected void preparaSchermata() {
        this.riepilogoLabel.setText("Studente " + verbaleInCorso().getMatricola() + " - corso " + verbaleInCorso().getCodiceCorso());
        if (verbaleInCorso().getVoto() != 0) {
            this.votoField.setText(String.valueOf(verbaleInCorso().getVoto()));
        }
    }

    @FXML
    private void onVerbalizzaClick() throws IOException {
        try {
            verbaleInCorso().setVoto(this.votoField.getText());
            VerbalizzazioneEsameController controller = new VerbalizzazioneEsameController();
            DecisioneBean decisione = controller.compilaVerbale(verbaleInCorso());
            if (decisione.isPositiva()) {
                cambiaSchermata(Schermata.FIRMA);
            } else {
                registraEsito(new EsitoBean("Lo studente ha rifiutato il voto: verbale scartato"));
                cambiaSchermata(Schermata.ESITO);
            }
        } catch (BeanException | ControllerException e) {
            this.messaggioLabel.setText(e.getMessage());
        }
    }

    @FXML
    private void onIndietroClick() throws IOException {
        cambiaSchermata(Schermata.STUDENTE_CORSO);
    }
}
