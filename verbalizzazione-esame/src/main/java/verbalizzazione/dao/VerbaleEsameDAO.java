package verbalizzazione.dao;

import verbalizzazione.exception.DAOException;
import verbalizzazione.model.Corso;
import verbalizzazione.model.Professore;
import verbalizzazione.model.ScaleDiVoti;
import verbalizzazione.model.Studente;
import verbalizzazione.model.VerbaleEsame;
import verbalizzazione.model.Voto;

import java.util.ArrayList;
import java.util.List;

/*
 *    Due cache:
 *     - verbaliInLavorazione: verbali del caso d'uso in corso, non vanno mai in persistenza.
 *       È qui che il controller (stateless) ritrova il verbale tra uno step e l'altro;
 *     - verbaliConclusi: verbali registrati, chi li vuole leggere li trova senza
 *       andare in persistenza.
 */
public class VerbaleEsameDAO {

    protected List<VerbaleEsame> verbaliInLavorazione;
    protected List<VerbaleEsame> verbaliConclusi;
    protected boolean conclusiCaricati;

    VerbaleEsameDAO() {
        this.verbaliInLavorazione = new ArrayList<>();
        this.verbaliConclusi = new ArrayList<>();
        this.conclusiCaricati = false;
    }

    public VerbaleEsame creaVerbale(String codiceProfessore, String matricola, String codiceCorso, int valutazione) throws DAOException {
        DAOFactory factory = DAOFactory.getInstance();
        Professore professore = factory.creaProfessoreDAO().getByCodice(codiceProfessore);
        Studente studente = factory.creaStudenteDAO().getByMatricola(matricola);
        Corso corso = factory.creaCorsoDAO().getByCodice(codiceCorso);
        Voto voto = factory.creaVotoDAO().getByValutazione(valutazione, ScaleDiVoti.TRENTESIMI);

        VerbaleEsame verbale = new VerbaleEsame(studente, corso, professore, voto);
        this.verbaliInLavorazione.add(verbale);
        return verbale;
    }

    public List<VerbaleEsame> getAllInLavorazione() {
        return new ArrayList<>(this.verbaliInLavorazione);
    }

    public List<VerbaleEsame> getAll() throws DAOException {
        if (!this.conclusiCaricati) {
            caricaConclusi();
            this.conclusiCaricati = true;
        }
        return this.verbaliConclusi;
    }

    // Prima si aggiorna la cache, poi si scrive in persistenza
    public void salva(VerbaleEsame verbale) throws DAOException {
        this.verbaliInLavorazione.remove(verbale);
        this.verbaliConclusi.add(verbale);
        scriviInPersistenza(verbale);
    }

    public void scarta(VerbaleEsame verbale) {
        this.verbaliInLavorazione.remove(verbale);
    }

    /**
     * DEMO: non c'è persistenza, quindi non c'è niente da caricare.
     *
     * @throws DAOException se la persistenza non è leggibile
     */
    protected void caricaConclusi() throws DAOException {
        // DEMO: niente da caricare
    }

    /**
     * DEMO: nessuna persistenza, la scrittura è vuota.
     *
     * @throws DAOException se la scrittura fallisce
     */
    protected void scriviInPersistenza(VerbaleEsame verbale) throws DAOException {
        // DEMO: nessuna persistenza, la scrittura è vuota
    }
}