package verbalizzazione.view.cli;

import java.util.Scanner;

public class ViewProfessoreCLI {

    private final Scanner console;
    private final String rosso;
    private final String reset;

    public ViewProfessoreCLI() {
        this.console = new Scanner(System.in);
        this.rosso = "\u001B[31m";
        this.reset = "\u001B[0m";
    }

    public void mostraIntestazione(String titolo) {
        System.out.println();
        System.out.println("===== " + titolo + " =====");
    }

    public void mostra(String testo) {
        System.out.println(testo);
    }

    public void mostraErrore(String errore) {
        System.out.println(this.rosso + errore + this.reset);
    }

    public String chiedi(String domanda) {
        System.out.print(domanda + " ");
        return this.console.nextLine();
    }
}
