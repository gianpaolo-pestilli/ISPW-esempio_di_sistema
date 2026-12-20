package verbalizzazione.view.gui;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;
import verbalizzazione.bean.DecisioneBean;
import verbalizzazione.bean.PropostaVotoBean;
import verbalizzazione.exception.BeanException;
import verbalizzazione.exception.ViewException;
import verbalizzazione.view.BoundaryStudente;

import java.io.IOException;

public class BoundaryStudenteGUI implements BoundaryStudente {

    private static final String FXML_STUDENTE = "studente.fxml";

    @Override
    public DecisioneBean richiestaApprovazione(PropostaVotoBean proposta) throws ViewException {
        try {
            FXMLLoader loader = new FXMLLoader(BoundaryStudenteGUI.class.getResource(FXML_STUDENTE));
            Scene scene = new Scene(loader.load());
            ControllerGraficoStudente controller = loader.getController();
            controller.mostraProposta(proposta);

            Stage finestra = new Stage();
            finestra.setTitle("Area studente");
            finestra.initModality(Modality.APPLICATION_MODAL);
            finestra.setScene(scene);
            finestra.showAndWait();

            DecisioneBean decisione = new DecisioneBean();
            decisione.setDecisione(controller.sceltaEffettuata());
            return decisione;
        } catch (IOException | BeanException e) {
            throw new ViewException("Impossibile mostrare la schermata dello studente", e);
        }
    }
}
