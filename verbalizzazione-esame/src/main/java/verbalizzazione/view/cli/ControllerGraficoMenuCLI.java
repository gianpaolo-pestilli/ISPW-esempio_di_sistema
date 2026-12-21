package verbalizzazione.view.cli;

public class ControllerGraficoMenuCLI {

    private final ViewMenuCLI view;

    public ControllerGraficoMenuCLI() {
        this.view = new ViewMenuCLI();
    }

    public void avvia() {
        while (true) {
            this.view.mostraMenu();
            switch (this.view.chiediScelta().trim()) {
                case "1" -> new ControllerGraficoProfessoreCLI().avvia();
                case "2" -> new ControllerGraficoStudenteCLI().avvia();
                case "3" -> new ControllerGraficoSegreteriaCLI().avvia();
                case "0" -> {
                    this.view.mostraSaluto();
                    return;
                }
                default -> this.view.mostraErrore("Scelta non valida");
            }
        }
    }
}
