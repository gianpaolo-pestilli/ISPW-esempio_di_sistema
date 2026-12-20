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
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class VerbaleEsameDAOFS extends VerbaleEsameDAO {

    private static final String PERCORSO = "src/main/resources/csv/verbali.csv";
    private static final String SEPARATORE = ";";

    private boolean conclusiCaricati;

    VerbaleEsameDAOFS() {
        super();
        this.conclusiCaricati = false;
    }

    @Override
    public List<VerbaleEsame> getAll() throws DAOException {
        caricaSeNecessario();
        return super.getAll();
    }

    private void caricaSeNecessario() throws DAOException {
        if (!this.conclusiCaricati) {
            this.verbaliConclusi.clear();
            try (BufferedReader lettore = new BufferedReader(new FileReader(PERCORSO, StandardCharsets.UTF_8))) {
                String riga = lettore.readLine();
                riga = lettore.readLine();
                while (riga != null) {
                    if (!riga.isBlank()) {
                        this.verbaliConclusi.add(ricostruisci(riga.split(SEPARATORE)));
                    }
                    riga = lettore.readLine();
                }
            } catch (IOException e) {
                throw new DAOException("Errore nella lettura del file " + PERCORSO, e);
            }
            this.conclusiCaricati = true;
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
        // FileWriter con true: la riga si aggiunge in fondo, senza riscrivere il file
        try (BufferedWriter scrittore = new BufferedWriter(new FileWriter(PERCORSO, StandardCharsets.UTF_8, true))) {
            scrittore.write(String.join(SEPARATORE, campi));
            scrittore.newLine();
        } catch (IOException e) {
            throw new DAOException("Errore nella scrittura del file " + PERCORSO, e);
        }
    }
}