package verbalizzazione.dao;

import verbalizzazione.exception.DAOException;
import verbalizzazione.model.Studente;

import java.util.ArrayList;
import java.util.List;

public class StudenteDAO {

    protected List<Studente> cache;
    protected boolean cacheCaricata;

    StudenteDAO() {
        this.cache = new ArrayList<>();
        this.cacheCaricata = false;
    }

    public Studente getByMatricola(String matricola) throws DAOException {
        if (!this.cacheCaricata) {
            caricaCache();
            this.cacheCaricata = true;
        }
        for (Studente studente : this.cache) {
            if (studente.matricola().equals(matricola)) {
                return studente;
            }
        }
        return studenteNonTrovato(matricola);
    }

    /**
     * DEMO: non c'è persistenza, quindi non c'è niente da caricare.
     *
     * @throws DAOException se la persistenza non è leggibile
     */
    protected void caricaCache() throws DAOException {
        // DEMO: niente da caricare
    }

    // DEMO: fingiamo di trovare il model richiesto nel 75% dei casi
    protected Studente studenteNonTrovato(String matricola) throws DAOException {
        if (Math.random() <= 0.75) {
            Studente nuovo = new Studente(matricola);
            this.cache.add(nuovo);
            return nuovo;
        }
        throw new DAOException("Studente con matricola " + matricola + " non trovato");
    }
}