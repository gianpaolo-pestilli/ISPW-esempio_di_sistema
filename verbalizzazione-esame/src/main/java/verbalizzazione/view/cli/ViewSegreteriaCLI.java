package verbalizzazione.view.cli;

import java.util.Scanner;

public class ViewSegreteriaCLI {

    private final Scanner console;
    private final String rosa;
    private final String rosso;
    private final String reset;

    public ViewSegreteriaCLI() {
        this.console = new Scanner(System.in);
        this.rosa = "\u001B[35m";
        this.rosso = "\u001B[31m";
        this.reset = "\u001B[0m";
    }

    public void mostraIntestazione(String titolo) {
        System.out.println();
        System.out.println(this.rosa + "===== " + titolo + " =====" + this.reset);
    }

    public void mostra(String testo) {
        System.out.println(this.rosa + testo + this.reset);
    }

    public String chiedi(String domanda) {
        System.out.print(this.rosa + domanda + " " + this.reset);
        return this.console.nextLine();
    }

    public void mostraErrore(String errore) {
        System.out.println(this.rosso + errore + this.reset);
    }
}
