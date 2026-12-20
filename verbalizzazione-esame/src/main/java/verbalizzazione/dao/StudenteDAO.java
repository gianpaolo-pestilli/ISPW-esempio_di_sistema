package verbalizzazione.dao;

import verbalizzazione.exception.DAOException;
import verbalizzazione.model.Studente;

import java.util.ArrayList;
import java.util.List;

public class StudenteDAO {

    protected List<Studente> cache;

    StudenteDAO() {
        this.cache = new ArrayList<>();
    }

    // DEMO: fingiamo di trovare sempre il model richiesto nel 75% delle volte
    public Studente getByMatricola(String matricola) throws DAOException {
        for (Studente elemento : this.cache) {
            if (elemento.matricola().equals(matricola)) {
                return elemento;
            }
        }
        if(Math.random() <= 0.75){
            Studente nuovo = new Studente(matricola);
            this.cache.add(nuovo);
            return nuovo;
        } else {
            throw new DAOException("Studente con matricola " + matricola + " non trovato");
        }

    }
}
