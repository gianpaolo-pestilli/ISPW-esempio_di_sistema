package verbalizzazione.dao;

import verbalizzazione.exception.DAOException;
import verbalizzazione.model.Professore;

import java.util.ArrayList;
import java.util.List;

public class ProfessoreDAO {

    protected List<Professore> cache;

    ProfessoreDAO() {
        this.cache = new ArrayList<>();
    }

    // DEMO: fingiamo di trovare sempre il model richiesto nel 75% delle volte
    public Professore getByCodice(String codice) throws DAOException {
        for (Professore elemento : this.cache) {
            if (elemento.codice().equals(codice)) {
                return elemento;
            }
        }
        if(Math.random() <= 0.75){
            Professore nuovo = new Professore(codice);
            this.cache.add(nuovo);
            return nuovo;
        } else {
            throw new DAOException("Professore con codice " + codice + " non trovato");
        }

    }
}
