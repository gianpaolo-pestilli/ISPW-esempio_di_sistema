package verbalizzazione.dao;

import verbalizzazione.exception.DAOException;
import verbalizzazione.model.Corso;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class CorsoDAOFS extends CorsoDAO {

    private static final String PERCORSO = "src/main/resources/csv/corsi.csv";

    CorsoDAOFS() {
        super();
    }

    @Override
    protected void caricaCache() throws DAOException {
        File file = new File(PERCORSO);
        try {
            BufferedReader lettore = new BufferedReader(new FileReader(file));
            String riga = lettore.readLine();       // intestazione: la saltiamo
            if (riga != null) {
                riga = lettore.readLine();
            }
            while (riga != null) {
                if (!riga.isBlank()) {
                    this.cache.add(new Corso(riga.trim()));
                }
                riga = lettore.readLine();
            }
            lettore.close();
        } catch (IOException e) {
            throw new DAOException("Errore nella lettura del file " + PERCORSO, e);
        }
    }

    // FS: se non è nel file, non esiste
    @Override
    protected Corso corsoNonTrovato(String codice) throws DAOException {
        throw new DAOException("Corso con codice " + codice + " non trovato");
    }
}