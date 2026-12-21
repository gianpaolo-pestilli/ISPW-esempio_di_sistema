package verbalizzazione.view.gui;

import javafx.scene.control.Alert;
import verbalizzazione.bean.RiepilogoVerbaleBean;
import verbalizzazione.view.BoundaryStudente;


public class BoundaryStudenteGUI implements BoundaryStudente {

    @Override
    public void notificaVotoDaApprovare(RiepilogoVerbaleBean verbale) {
        Alert notifica = new Alert(Alert.AlertType.INFORMATION);
        notifica.setTitle("Notifica per lo studente " + verbale.getMatricola());
        notifica.setHeaderText("Nuovo voto da approvare");
        notifica.setContentText("Corso: " + verbale.getCodiceCorso() + "\nVoto: " + verbale.getVoto()
                + "\n\nAccedi all'area studente per accettarlo o rifiutarlo.");
        notifica.show();
    }
}
