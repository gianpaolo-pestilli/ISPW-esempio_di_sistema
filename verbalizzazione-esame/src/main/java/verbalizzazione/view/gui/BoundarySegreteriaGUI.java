package verbalizzazione.view.gui;

import javafx.scene.control.Alert;
import verbalizzazione.bean.RiepilogoVerbaleBean;
import verbalizzazione.view.BoundarySegreteria;

public class BoundarySegreteriaGUI implements BoundarySegreteria {

    @Override
    public void notificaVerbaleDaVidimare(RiepilogoVerbaleBean verbale) {
        Alert notifica = new Alert(Alert.AlertType.INFORMATION);
        notifica.setTitle("Notifica per la segreteria");
        notifica.setHeaderText("Nuovo verbale da vidimare");
        notifica.setContentText("Studente: " + verbale.getMatricola() + "\nCorso: " + verbale.getCodiceCorso()
                + "\nVoto: " + verbale.getVoto() + "\nProfessore: " + verbale.getCodiceProfessore());
        notifica.show();
    }
}
