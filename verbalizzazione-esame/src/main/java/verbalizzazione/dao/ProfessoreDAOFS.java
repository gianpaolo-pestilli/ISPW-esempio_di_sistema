package verbalizzazione.dao;

import verbalizzazione.exception.DAOException;
import verbalizzazione.model.Professore;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class ProfessoreDAOFS extends ProfessoreDAO {

    // Percorso relativo alla cartella principale del progetto (la cartella di lavoro di IntelliJ)
    private static final String PERCORSO = "src/main/resources/csv/professori.csv";

    private boolean cacheCaricata;      // dopo la prima lettura il file non si rilegge più

    ProfessoreDAOFS() {
        super();
        this.cacheCaricata = false;
    }

    @Override
    public Professore getByCodice(String codice) throws DAOException {
        caricaSeNecessario();
        for (Professore elemento : this.cache) {
            if (elemento.codice().equals(codice)) {
                return elemento;
            }
        }
        throw new DAOException("Professore con codice " + codice + " non trovato");
    }

    private void caricaSeNecessario() throws DAOException {
        if (!this.cacheCaricata) {
            this.cache.clear();
            try (BufferedReader lettore = new BufferedReader(new FileReader(PERCORSO, StandardCharsets.UTF_8))) {
                String riga = lettore.readLine();       // Salto l'intestazione
                riga = lettore.readLine();
                while (riga != null) {
                    if (!riga.isBlank()) {
                        this.cache.add(new Professore(riga.trim()));
                    }
                    riga = lettore.readLine();
                }
            } catch (IOException e) {
                throw new DAOException("Errore nella lettura del file " + PERCORSO, e);
            }
            this.cacheCaricata = true;
        }
    }
}