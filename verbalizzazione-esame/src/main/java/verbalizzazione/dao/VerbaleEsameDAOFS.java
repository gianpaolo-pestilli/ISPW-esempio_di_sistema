package verbalizzazione.dao;

import verbalizzazione.exception.DAOException;
import verbalizzazione.model.Corso;
import verbalizzazione.model.Professore;
import verbalizzazione.model.ScaleDiVoti;
import verbalizzazione.model.Studente;
import verbalizzazione.model.VerbaleEsame;
import verbalizzazione.model.Voto;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class VerbaleEsameDAOFS extends VerbaleEsameDAO {

    private static final String PERCORSO_CONCLUSI = "src/main/resources/csv/verbali.csv";
    private static final String PERCORSO_IN_LAVORAZIONE = "src/main/resources/csv/verbali_in_lavorazione.csv";
    private static final String INTESTAZIONE_IN_LAVORAZIONE = "codiceProfessore;matricola;codiceCorso;valutazione;scala;accettato;firmato";
    private static final String SEPARATORE = ";";

    VerbaleEsameDAOFS() {
        super();
    }

    @Override
    protected void caricaConclusi() throws DAOException {
        File file = new File(PERCORSO_CONCLUSI);
        try (BufferedReader lettore = new BufferedReader(new FileReader(file))) {
            String riga = lettore.readLine();       // intestazione: la saltiamo
            if (riga != null) {
                riga = lettore.readLine();
            }
            while (riga != null) {
                if (!riga.isBlank()) {
                    String[] campi = riga.split(SEPARATORE);
                    this.verbaliConclusi.add(ricostruisciConcluso(campi));
                }
                riga = lettore.readLine();
            }
        } catch (IOException e) {
            throw new DAOException("Errore nella lettura del file " + PERCORSO_CONCLUSI, e);
        }
    }

    @Override
    protected void caricaInLavorazione() throws DAOException {
        File file = new File(PERCORSO_IN_LAVORAZIONE);
        try (BufferedReader lettore = new BufferedReader(new FileReader(file))) {
            String riga = lettore.readLine();       // intestazione: la saltiamo
            if (riga != null) {
                riga = lettore.readLine();
            }
            while (riga != null) {
                if (!riga.isBlank()) {
                    String[] campi = riga.split(SEPARATORE);
                    this.verbaliInLavorazione.add(ricostruisciInLavorazione(campi));
                }
                riga = lettore.readLine();
            }
        } catch (IOException e) {
            throw new DAOException("Errore nella lettura del file " + PERCORSO_IN_LAVORAZIONE, e);
        }
    }

    private VerbaleEsame ricostruisciConcluso(String[] campi) throws DAOException {
        try {
            return new VerbaleEsame(studente(campi), corso(campi), professore(campi), voto(campi), campi[5].trim());
        } catch (IllegalArgumentException | ArrayIndexOutOfBoundsException e) {
            // Voto non numerico, scala inesistente o campi mancanti
            throw new DAOException("Riga malformata nel file " + PERCORSO_CONCLUSI, e);
        }
    }


    private VerbaleEsame ricostruisciInLavorazione(String[] campi) throws DAOException {
        try {
            VerbaleEsame verbale = new VerbaleEsame(studente(campi), corso(campi), professore(campi), voto(campi));
            if (Boolean.parseBoolean(campi[5].trim())) {
                verbale.registraDecisione(true);
            }
            if (Boolean.parseBoolean(campi[6].trim())) {
                verbale.validaDalProfessore();
            }
            return verbale;
        } catch (IllegalArgumentException | ArrayIndexOutOfBoundsException e) {
            throw new DAOException("Riga malformata nel file " + PERCORSO_IN_LAVORAZIONE, e);
        }
    }

    private Professore professore(String[] campi) throws DAOException {
        return DAOFactory.getInstance().creaProfessoreDAO().getByCodice(campi[0].trim());
    }

    private Studente studente(String[] campi) throws DAOException {
        return DAOFactory.getInstance().creaStudenteDAO().getByMatricola(campi[1].trim());
    }

    private Corso corso(String[] campi) throws DAOException {
        return DAOFactory.getInstance().creaCorsoDAO().getByCodice(campi[2].trim());
    }

    private Voto voto(String[] campi) {
        return DAOFactory.getInstance().creaVotoDAO().getByValutazione(Integer.parseInt(campi[3].trim()), ScaleDiVoti.valueOf(campi[4].trim()));
    }

    @Override
    protected void scriviConcluso(VerbaleEsame verbale) throws DAOException {
        String riga = rigaBase(verbale) + SEPARATORE + verbale.firma();
        File file = new File(PERCORSO_CONCLUSI);
        try (BufferedWriter scrittore = new BufferedWriter(new FileWriter(file, true))) {
            scrittore.write(riga);
            scrittore.newLine();
        } catch (IOException e) {
            throw new DAOException("Errore nella scrittura del file " + PERCORSO_CONCLUSI, e);
        }
    }

    @Override
    protected void scriviInLavorazione() throws DAOException {
        File file = new File(PERCORSO_IN_LAVORAZIONE);
        try (BufferedWriter scrittore = new BufferedWriter(new FileWriter(file))) {
            scrittore.write(INTESTAZIONE_IN_LAVORAZIONE);
            scrittore.newLine();
            for (VerbaleEsame verbale : this.verbaliInLavorazione) {
                scrittore.write(rigaBase(verbale) + SEPARATORE + verbale.accettato() + SEPARATORE + verbale.firmato());
                scrittore.newLine();
            }
        } catch (IOException e) {
            throw new DAOException("Errore nella scrittura del file " + PERCORSO_IN_LAVORAZIONE, e);
        }
    }

    private String rigaBase(VerbaleEsame verbale) {
        Voto voto = verbale.votoVerbalizzato();
        return verbale.codiceVerbalizzante() + SEPARATORE
                + verbale.matricolaStudente() + SEPARATORE
                + verbale.codiceCorso() + SEPARATORE
                + voto.valutazione() + SEPARATORE
                + voto.scalaDiRiferimento().name();
    }
}
