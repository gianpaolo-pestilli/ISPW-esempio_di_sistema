package verbalizzazione.view.cli;

import verbalizzazione.bean.DecisioneBean;
import verbalizzazione.bean.EsitoBean;
import verbalizzazione.bean.VerbaleBean;
import verbalizzazione.controller.VerbalizzazioneEsameController;
import verbalizzazione.exception.BeanException;
import verbalizzazione.exception.ControllerException;
import verbalizzazione.view.Schermata;

public class ControllerGraficoProfessoreCLI {

    private static final String INDIETRO = "0";

    private final ViewProfessoreCLI view;
    private Schermata corrente;
    private final VerbaleBean verbaleInCorso;
    private EsitoBean ultimoEsito;

    public ControllerGraficoProfessoreCLI() {
        this.view = new ViewProfessoreCLI();
        this.corrente = Schermata.CODICE_DOCENTE;
        this.verbaleInCorso = new VerbaleBean();
        this.ultimoEsito = new EsitoBean("");
    }

    public void avvia() {
        while (true) {
            switch (this.corrente) {
                case CODICE_DOCENTE -> this.corrente = schermataCodiceDocente();
                case MENU -> this.corrente = schermataMenu();
                case STUDENTE_CORSO -> this.corrente = schermataStudenteCorso();
                case VOTO -> this.corrente = schermataVoto();
                case FIRMA -> this.corrente = schermataFirma();
                case ESITO -> this.corrente = schermataEsito();
                case USCITA -> {
                    this.view.mostra("Arrivederci!");
                    return;
                }
            }
        }
    }

    private Schermata schermataCodiceDocente() {
        this.view.mostraIntestazione("VERBALIZZAZIONE ESAMI");
        String codice = this.view.chiedi("Codice docente (0 per uscire):");
        if (codice.trim().equals(INDIETRO)) {
            return Schermata.USCITA;
        }
        try {
            this.verbaleInCorso.setCodiceProfessore(codice);
            return Schermata.MENU;
        } catch (BeanException e) {
            this.view.mostraErrore(e.getMessage());
            return Schermata.CODICE_DOCENTE;
        }
    }

    private Schermata schermataMenu() {
        this.view.mostraIntestazione("MENU - professore " + this.verbaleInCorso.getCodiceProfessore());
        this.view.mostra("1) Verbalizza esame");
        this.view.mostra("0) Indietro");
        String scelta = this.view.chiedi("Scelta:").trim();
        switch (scelta) {
            case "1" -> {return Schermata.STUDENTE_CORSO;}
            case INDIETRO -> {return Schermata.CODICE_DOCENTE;}
            default -> {
                this.view.mostraErrore("Scelta non valida");
                return Schermata.MENU;
            }
        }
    }

    private Schermata schermataStudenteCorso() {
        this.view.mostraIntestazione("DATI DELL'ESAME");
        String matricola = this.view.chiedi("Matricola dello studente (0 per tornare indietro):");
        if (matricola.trim().equals(INDIETRO)) {
            return Schermata.MENU;
        }
        String corso = this.view.chiedi("Codice del corso (0 per tornare indietro):");
        if (corso.trim().equals(INDIETRO)) {
            return Schermata.MENU;
        }
        try {
            this.verbaleInCorso.setMatricola(matricola);
            this.verbaleInCorso.setCodiceCorso(corso);
            return Schermata.VOTO;
        } catch (BeanException e) {
            this.view.mostraErrore(e.getMessage());
            return Schermata.STUDENTE_CORSO;
        }
    }

    private Schermata schermataVoto() {
        this.view.mostraIntestazione("VOTO");
        this.view.mostra("Studente " + this.verbaleInCorso.getMatricola() + " - corso " + this.verbaleInCorso.getCodiceCorso());
        String voto = this.view.chiedi("Voto da 18 a 31, 31 = 30 e lode (0 per tornare indietro):");
        if (voto.trim().equals(INDIETRO)) {
            return Schermata.STUDENTE_CORSO;
        }
        try {
            this.verbaleInCorso.setVoto(voto);
            VerbalizzazioneEsameController controller = new VerbalizzazioneEsameController();
            DecisioneBean decisione = controller.compilaVerbale(this.verbaleInCorso);
            if (decisione.isPositiva()) {
                return Schermata.FIRMA;
            }
            this.ultimoEsito = new EsitoBean("Lo studente ha rifiutato il voto: verbale scartato");
            return Schermata.ESITO;
        } catch (BeanException | ControllerException e) {
            this.view.mostraErrore(e.getMessage());
            return Schermata.VOTO;
        }
    }

    private Schermata schermataFirma() {
        this.view.mostraIntestazione("FIRMA DEL VERBALE");
        this.view.mostra("Studente: " + this.verbaleInCorso.getMatricola());
        this.view.mostra("Corso: " + this.verbaleInCorso.getCodiceCorso());
        this.view.mostra("Voto: " + this.verbaleInCorso.getVotoDaMostrare());
        this.view.mostra("Lo studente ha accettato il voto.");
        this.view.mostra("1) Firma il verbale");
        this.view.mostra("0) Indietro (annulla la verbalizzazione)");
        String scelta = this.view.chiedi("Scelta:").trim();
        VerbalizzazioneEsameController controller = new VerbalizzazioneEsameController();
        try {
            switch (scelta) {
                case "1" -> {
                    this.ultimoEsito = controller.firmaVerbale(this.verbaleInCorso);
                    return Schermata.ESITO;
                }
                case INDIETRO -> {
                    controller.annullaVerbale(this.verbaleInCorso);
                    return Schermata.VOTO;
                }
                default -> {
                    this.view.mostraErrore("Scelta non valida");
                    return Schermata.FIRMA;
                }
            }
        } catch (ControllerException e) {
            this.ultimoEsito = new EsitoBean(e.getMessage());
            return Schermata.ESITO;
        }
    }

    private Schermata schermataEsito() {
        this.view.mostraIntestazione("ESITO");
        this.view.mostra(this.ultimoEsito.getMessaggio());
        this.view.chiedi("Premi INVIO per tornare al menu");
        this.verbaleInCorso.svuotaDatiEsame();
        return Schermata.MENU;
    }
}
