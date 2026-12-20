package verbalizzazione.dao;

import verbalizzazione.exception.DAOException;
import verbalizzazione.model.Corso;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class CorsoDAOFS extends CorsoDAO {

    private static final String PERCORSO = "src/main/resources/csv/corsi.csv";

    private boolean cacheCaricata;

    CorsoDAOFS() {
        super();
        this.cacheCaricata = false;
    }

    @Override
    public Corso getByCodice(String codice) throws DAOException {
        caricaSeNecessario();
        for (Corso elemento : this.cache) {
            if (elemento.codice().equals(codice)) {
                return elemento;
            }
        }
        throw new DAOException("Corso con codice " + codice + " non trovato");
    }

    private void caricaSeNecessario() throws DAOException {
        if (!this.cacheCaricata) {
            this.cache.clear();
            try (BufferedReader lettore = new BufferedReader(new FileReader(PERCORSO, StandardCharsets.UTF_8))) {
                String riga = lettore.readLine();
                riga = lettore.readLine();
                while (riga != null) {
                    if (!riga.isBlank()) {
                        this.cache.add(new Corso(riga.trim()));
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