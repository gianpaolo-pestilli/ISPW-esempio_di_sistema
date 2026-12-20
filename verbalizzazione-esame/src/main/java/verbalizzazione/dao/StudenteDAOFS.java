package verbalizzazione.dao;

import verbalizzazione.exception.DAOException;
import verbalizzazione.model.Studente;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class StudenteDAOFS extends StudenteDAO {
    private static final String PERCORSO = "src/main/resources/csv/studenti.csv";

    private boolean cacheCaricata;

    StudenteDAOFS() {
        super();
        this.cacheCaricata = false;
    }

    @Override
    public Studente getByMatricola(String matricola) throws DAOException {
        caricaSeNecessario();
        for (Studente elemento : this.cache) {
            if (elemento.matricola().equals(matricola)) {
                return elemento;
            }
        }
        throw new DAOException("Studente con matricola " + matricola + " non trovato");
    }

    private void caricaSeNecessario() throws DAOException {
        if (!this.cacheCaricata) {
            this.cache.clear();
            try (BufferedReader lettore = new BufferedReader(new FileReader(PERCORSO, StandardCharsets.UTF_8))) {
                String riga = lettore.readLine();
                riga = lettore.readLine();
                while (riga != null) {
                    if (!riga.isBlank()) {
                        this.cache.add(new Studente(riga.trim()));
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