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

    private static final String PERCORSO = "src/main/resources/csv/verbali.csv";
    private static final String SEPARATORE = ";";

    VerbaleEsameDAOFS() {
        super();
    }

    @Override
    protected void caricaConclusi() throws DAOException {
        File file = new File(PERCORSO);
        try {
            BufferedReader lettore = new BufferedReader(new FileReader(file));
            String riga = lettore.readLine();       // intestazione: la saltiamo
            if (riga != null) {
                riga = lettore.readLine();
            }
            while (riga != null) {
                if (!riga.isBlank()) {
                    this.verbaliConclusi.add(ricostruisci(riga.split(SEPARATORE)));
                }
                riga = lettore.readLine();
            }
            lettore.close();
        } catch (IOException e) {
            throw new DAOException("Errore nella lettura del file " + PERCORSO, e);
        }
    }

    private VerbaleEsame ricostruisci(String[] campi) throws DAOException {
        DAOFactory factory = DAOFactory.getInstance();
        try {
            Professore professore = factory.creaProfessoreDAO().getByCodice(campi[0].trim());
            Studente studente = factory.creaStudenteDAO().getByMatricola(campi[1].trim());
            Corso corso = factory.creaCorsoDAO().getByCodice(campi[2].trim());
            Voto voto = factory.creaVotoDAO().getByValutazione(Integer.parseInt(campi[3].trim()), ScaleDiVoti.valueOf(campi[4].trim()));
            return new VerbaleEsame(studente, corso, professore, voto, campi[5].trim());
        } catch (IllegalArgumentException | ArrayIndexOutOfBoundsException e) {
            // Voto non numerico, scala inesistente o campi mancanti
            throw new DAOException("Riga malformata nel file " + PERCORSO, e);
        }
    }

    @Override
    protected void scriviInPersistenza(VerbaleEsame verbale) throws DAOException {
        Voto voto = verbale.votoVerbalizzato();
        String[] campi = {
                verbale.codiceVerbalizzante(),
                verbale.matricolaStudente(),
                verbale.codiceCorso(),
                String.valueOf(voto.valutazione()),
                voto.scalaDiRiferimento().name(),
                verbale.firma()
        };
        File file = new File(PERCORSO);
        try {
            BufferedWriter scrittore = new BufferedWriter(new FileWriter(file, true));
            scrittore.write(String.join(SEPARATORE, campi));
            scrittore.newLine();
            scrittore.close();
        } catch (IOException e) {
            throw new DAOException("Errore nella scrittura del file " + PERCORSO, e);
        }
    }
}