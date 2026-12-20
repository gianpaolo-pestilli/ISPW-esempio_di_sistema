package verbalizzazione.dao;

import verbalizzazione.exception.DAOException;
import verbalizzazione.model.Professore;

import java.util.ArrayList;
import java.util.List;

public class ProfessoreDAO {

    protected List<Professore> cache;
    protected boolean cacheCaricata;

    ProfessoreDAO() {
        this.cache = new ArrayList<>();
        this.cacheCaricata = false;
    }

    public Professore getByCodice(String codice) throws DAOException {
        if (!this.cacheCaricata) {
            caricaCache();
            this.cacheCaricata = true;
        }
        for (Professore professore : this.cache) {
            if (professore.codice().equals(codice)) {
                return professore;
            }
        }
        return professoreNonTrovato(codice);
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
    protected Professore professoreNonTrovato(String codice) throws DAOException {
        if (Math.random() <= 0.75) {
            Professore nuovo = new Professore(codice);
            this.cache.add(nuovo);
            return nuovo;
        }
        throw new DAOException("Professore con codice " + codice + " non trovato");
    }
}