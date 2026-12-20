package verbalizzazione.view.cli;

import verbalizzazione.view.Avvio;

public class AvvioCLI implements Avvio {

    @Override
    public void avvia() {
        new ControllerGraficoProfessoreCLI().avvia();
    }
}
