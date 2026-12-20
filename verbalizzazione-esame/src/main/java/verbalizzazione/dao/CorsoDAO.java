package verbalizzazione.dao;

import verbalizzazione.exception.DAOException;
import verbalizzazione.model.Corso;

import java.util.ArrayList;
import java.util.List;

public class CorsoDAO {

    protected List<Corso> cache;

    CorsoDAO() {
        this.cache = new ArrayList<>();
    }

    // DEMO: fingiamo di trovare sempre il model richiesto nel 75% delle volte

    public Corso getByCodice(String codice) throws DAOException {
        for (Corso elemento : this.cache) {
            if (elemento.codice().equals(codice)) {
                return elemento;
            }
        }
        if(Math.random() <= 0.75){
            Corso nuovo = new Corso(codice);
            this.cache.add(nuovo);
            return nuovo;
        } else {
            throw new DAOException("Corso con codice " + codice + " non trovato");
        }
    }
}
