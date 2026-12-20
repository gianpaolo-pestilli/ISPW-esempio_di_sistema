package verbalizzazione.view.cli;

import java.util.Scanner;

public class ViewStudenteCLI {

    private final Scanner console;
    private final String blu;
    private final String rosso;
    private final String reset;

    public ViewStudenteCLI() {
        this.console = new Scanner(System.in);
        this.blu = "\u001B[34m";
        this.rosso = "\u001B[31m";
        this.reset = "\u001B[0m";
    }

    public void mostraProposta(String codiceCorso, String voto) {
        System.out.println();
        System.out.println(this.blu + "===== STUDENTE =====");
        System.out.println("Corso: " + codiceCorso);
        System.out.println("Voto proposto: " + voto + this.reset);
    }

    public String chiediDecisione() {
        System.out.print(this.blu + "Accetti il voto? (s/n) " + this.reset);
        return this.console.nextLine();
    }

    public void mostraErrore(String errore) {
        System.out.println(this.rosso + errore + this.reset);
    }
}
