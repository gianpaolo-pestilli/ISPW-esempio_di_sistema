package verbalizzazione.view.gui;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import verbalizzazione.bean.DecisioneBean;
import verbalizzazione.bean.PropostaVidimazioneBean;
import verbalizzazione.exception.BeanException;
import verbalizzazione.exception.ViewException;
import verbalizzazione.view.BoundarySegreteria;

// Simula la boundary della segreteria con un semplice Alert di conferma
public class BoundarySegreteriaGUI implements BoundarySegreteria {

    @Override
    public DecisioneBean richiestaVidimazione(PropostaVidimazioneBean proposta) throws ViewException {
        ButtonType vidima = new ButtonType("Vidima", ButtonBar.ButtonData.OK_DONE);
        ButtonType nonVidimare = new ButtonType("Non vidimare", ButtonBar.ButtonData.CANCEL_CLOSE);

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Segreteria");
        alert.setHeaderText("Richiesta di vidimazione");
        alert.setContentText("Studente: " + proposta.getMatricola()
                + "\nCorso: " + proposta.getCodiceCorso()
                + "\nVoto: " + proposta.getVoto()
                + "\nProfessore: " + proposta.getCodiceProfessore()
                + "\nFirma: " + proposta.getFirma());
        alert.getButtonTypes().setAll(vidima, nonVidimare);

        // Chiudere l'alert con la X equivale a premere "Non vidimare".
        alert.showAndWait();

        DecisioneBean vidimazione = new DecisioneBean();
        try {
            if (alert.getResult() == vidima) {
                vidimazione.setDecisione("s");
            } else {
                vidimazione.setDecisione("n");
            }
        } catch (BeanException e) {
            throw new ViewException("Risposta della segreteria non valida", e);
        }
        return vidimazione;
    }
}
