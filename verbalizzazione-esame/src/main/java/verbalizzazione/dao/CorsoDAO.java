package verbalizzazione.dao;

import verbalizzazione.exception.DAOException;
import verbalizzazione.model.Corso;

import java.util.ArrayList;
import java.util.List;

public class CorsoDAO {

    protected List<Corso> cache;
    protected boolean cacheCaricata;

    CorsoDAO() {
        this.cache = new ArrayList<>();
        this.cacheCaricata = false;
    }

    public Corso getByCodice(String codice) throws DAOException {
        if (!this.cacheCaricata) {
            caricaCache();
            this.cacheCaricata = true;
        }
        for (Corso corso : this.cache) {
            if (corso.codice().equals(codice)) {
                return corso;
            }
        }
        return corsoNonTrovato(codice);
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
    protected Corso corsoNonTrovato(String codice) throws DAOException {
        if (Math.random() <= 0.75) {
            Corso nuovo = new Corso(codice);
            this.cache.add(nuovo);
            return nuovo;
        }
        throw new DAOException("Corso con codice " + codice + " non trovato");
    }
}