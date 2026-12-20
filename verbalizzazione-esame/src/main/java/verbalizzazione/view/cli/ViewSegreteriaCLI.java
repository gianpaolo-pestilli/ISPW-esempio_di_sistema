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

    public void mostraRichiesta(String matricola, String codiceCorso, String voto, String codiceProfessore, String firma) {
        System.out.println();
        System.out.println(this.rosa + "===== SEGRETERIA =====");
        System.out.println("Studente: " + matricola);
        System.out.println("Corso: " + codiceCorso);
        System.out.println("Voto: " + voto);
        System.out.println("Professore: " + codiceProfessore);
        System.out.println("Firma: " + firma + this.reset);
    }

    public String chiediVidimazione() {
        System.out.print(this.rosa + "Vidimare il verbale? (s/n) " + this.reset);
        return this.console.nextLine();
    }

    public void mostraErrore(String errore) {
        System.out.println(this.rosso + errore + this.reset);
    }
}
