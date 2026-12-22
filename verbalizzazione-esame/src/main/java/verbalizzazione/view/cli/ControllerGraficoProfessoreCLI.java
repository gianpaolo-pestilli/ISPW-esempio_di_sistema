package verbalizzazione.view.cli;

import verbalizzazione.bean.EsitoBean;
import verbalizzazione.bean.ProfessoreBean;
import verbalizzazione.bean.RiepilogoVerbaleBean;
import verbalizzazione.bean.VerbaleBean;
import verbalizzazione.controller.VerbalizzazioneEsameController;
import verbalizzazione.exception.BeanException;
import verbalizzazione.exception.ControllerException;
import verbalizzazione.view.Schermata;

import java.util.List;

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

    // Quando questo metodo termina si torna alla scelta del ruolo (logout)
    public void avvia() {
        while (true) {
            switch (this.corrente) {
                case CODICE_DOCENTE -> this.corrente = schermataCodiceDocente();
                case MENU -> this.corrente = schermataMenu();
                case STUDENTE_CORSO -> this.corrente = schermataStudenteCorso();
                case VOTO -> this.corrente = schermataVoto();
                case VERBALI_DA_FIRMARE -> this.corrente = schermataVerbaliDaFirmare();
                case ESITO -> this.corrente = schermataEsito();
                default -> {
                    return;
                }
            }
        }
    }

    private ProfessoreBean professore() throws BeanException {
        ProfessoreBean professore = new ProfessoreBean();
        professore.setCodiceProfessore(this.verbaleInCorso.getCodiceProfessore());
        return professore;
    }

    private Schermata schermataCodiceDocente() {
        this.view.mostraIntestazione("VERBALIZZAZIONE ESAMI");
        String codice = this.view.chiedi("Codice docente (0 per tornare alla scelta del ruolo):");
        if (codice.trim().equals(INDIETRO)) {
            return Schermata.SCELTA_RUOLO;
        }
        try {
            this.verbaleInCorso.setCodiceProfessore(codice);
            // Primo passo del professore: chiedere i suoi verbali da firmare verifica anche il codice
            new VerbalizzazioneEsameController().verbaliDaFirmare(professore());
            return Schermata.MENU;
        } catch (BeanException | ControllerException e) {
            this.view.mostraErrore(e.getMessage());
            return Schermata.CODICE_DOCENTE;
        }
    }

    private Schermata schermataMenu() {
        this.view.mostraIntestazione("MENU - professore " + this.verbaleInCorso.getCodiceProfessore());
        this.view.mostra("1) Verbalizza esame");
        this.view.mostra("2) Verbali da firmare");
        this.view.mostra("0) Logout");
        String scelta = this.view.chiedi("Scelta:").trim();
        switch (scelta) {
            case "1" -> {return Schermata.STUDENTE_CORSO;}
            case "2" -> {return Schermata.VERBALI_DA_FIRMARE;}
            case INDIETRO -> {return Schermata.SCELTA_RUOLO;}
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
            this.ultimoEsito = controller.compilaVerbale(this.verbaleInCorso);
            return Schermata.ESITO;
        } catch (BeanException | ControllerException e) {
            this.view.mostraErrore(e.getMessage());
            return Schermata.VOTO;
        }
    }

    private Schermata schermataVerbaliDaFirmare() {
        this.view.mostraIntestazione("VERBALI DA FIRMARE");
        VerbalizzazioneEsameController controller = new VerbalizzazioneEsameController();
        List<RiepilogoVerbaleBean> verbali;
        try {
            verbali = controller.verbaliDaFirmare(professore());
        } catch (BeanException | ControllerException e) {
            this.view.mostraErrore(e.getMessage());
            return Schermata.MENU;
        }
        if (verbali.isEmpty()) {
            this.view.mostra("Nessun verbale da firmare.");
        }
        for (int i = 0; i < verbali.size(); i++) {
            this.view.mostra((i + 1) + ") studente " + verbali.get(i).getMatricola() + " - corso "
                    + verbali.get(i).getCodiceCorso() + " - voto " + verbali.get(i).getVoto());
        }
        String scelta = this.view.chiedi("Numero del verbale da firmare (0 per tornare al menu):").trim();
        if (scelta.equals(INDIETRO)) {
            return Schermata.MENU;
        }
        String sceltaNonValida = "Scelta non valida";
        try {
            int numero = Integer.parseInt(scelta);
            if (numero < 1 || numero > verbali.size()) {
                this.view.mostraErrore(sceltaNonValida);
                return Schermata.VERBALI_DA_FIRMARE;
            }
            this.view.mostra(controller.firmaVerbale(verbali.get(numero - 1)).getMessaggio());
        } catch (NumberFormatException e) {
            this.view.mostraErrore(sceltaNonValida);
        } catch (ControllerException e) {
            this.view.mostraErrore(e.getMessage());
        }
        return Schermata.VERBALI_DA_FIRMARE;
    }

    private Schermata schermataEsito() {
        this.view.mostraIntestazione("ESITO");
        this.view.mostra(this.ultimoEsito.getMessaggio());
        this.view.chiedi("Premi INVIO per tornare al menu");
        this.verbaleInCorso.svuotaDatiEsame();
        return Schermata.MENU;
    }
}