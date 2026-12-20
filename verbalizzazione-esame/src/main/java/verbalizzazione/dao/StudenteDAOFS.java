package verbalizzazione.dao;

import verbalizzazione.exception.DAOException;
import verbalizzazione.model.Studente;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class StudenteDAOFS extends StudenteDAO {

    private static final String PERCORSO = "src/main/resources/csv/studenti.csv";

    StudenteDAOFS() {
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
                    this.cache.add(new Studente(riga.trim()));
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
    protected Studente studenteNonTrovato(String matricola) throws DAOException {
        throw new DAOException("Studente con matricola " + matricola + " non trovato");
    }
}