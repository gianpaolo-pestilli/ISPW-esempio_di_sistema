package verbalizzazione.view.cli;

import java.util.Scanner;

public class ViewMenuCLI {

    private final Scanner console;
    private final String rosso;
    private final String reset;

    public ViewMenuCLI() {
        this.console = new Scanner(System.in);
        this.rosso = "\u001B[31m";
        this.reset = "\u001B[0m";
    }

    public void mostraMenu() {
        System.out.println();
        System.out.println("===== VERBALIZZAZIONE ESAMI - CHI SEI? =====");
        System.out.println("1) Professore");
        System.out.println("2) Studente");
        System.out.println("3) Segreteria");
        System.out.println("0) Esci");
    }

    public String chiediScelta() {
        System.out.print("Scelta: ");
        return this.console.nextLine();
    }

    public void mostraSaluto() {
        System.out.println("Arrivederci!");
    }

    public void mostraErrore(String errore) {
        System.out.println(this.rosso + errore + this.reset);
    }
}
