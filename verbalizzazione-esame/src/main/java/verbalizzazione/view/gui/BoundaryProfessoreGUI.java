package verbalizzazione.view.gui;

import javafx.scene.control.Alert;
import verbalizzazione.bean.DecisioneBean;
import verbalizzazione.view.BoundaryProfessore;

public class BoundaryProfessoreGUI implements BoundaryProfessore {

    @Override
    public void notificaDecisioneStudente(DecisioneBean decisione) {
        Alert notifica = new Alert(Alert.AlertType.INFORMATION);
        notifica.setTitle("Notifica per il professore");
        notifica.setHeaderText("Decisione dello studente " + decisione.getMatricola());
        if (decisione.isPositiva()) {
            notifica.setContentText("Il voto del corso " + decisione.getCodiceCorso()
                    + " è stato accettato: il verbale è pronto per la firma.");
        } else {
            notifica.setContentText("Il voto del corso " + decisione.getCodiceCorso() + " è stato rifiutato.");
        }
        notifica.show();
    }
}
