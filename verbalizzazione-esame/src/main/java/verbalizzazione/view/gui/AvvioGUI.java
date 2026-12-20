package verbalizzazione.view.gui;

import javafx.application.Application;
import verbalizzazione.view.Avvio;

public class AvvioGUI implements Avvio {
    @Override
    public void avvia() {
        Application.launch(CoordinatorGUI.class);
    }
}
