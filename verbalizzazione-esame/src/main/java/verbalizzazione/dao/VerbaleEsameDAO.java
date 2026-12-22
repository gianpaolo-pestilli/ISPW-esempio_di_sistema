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

public class VerbaleEsameDAO {

    protected List<VerbaleEsame> verbaliInLavorazione;
    protected List<VerbaleEsame> verbaliConclusi;
    protected boolean inLavorazioneCaricati;
    protected boolean conclusiCaricati;

    VerbaleEsameDAO() {
        this.verbaliInLavorazione = new ArrayList<>();
        this.verbaliConclusi = new ArrayList<>();
        this.inLavorazioneCaricati = false;
        this.conclusiCaricati = false;
    }

    public VerbaleEsame creaVerbale(String codiceProfessore, String matricola, String codiceCorso, int valutazione) throws DAOException {
        assicuraInLavorazioneCaricati();
        DAOFactory factory = DAOFactory.getInstance();
        Professore professore = factory.creaProfessoreDAO().getByCodice(codiceProfessore);
        Studente studente = factory.creaStudenteDAO().getByMatricola(matricola);
        Corso corso = factory.creaCorsoDAO().getByCodice(codiceCorso);
        Voto voto = factory.creaVotoDAO().getByValutazione(valutazione, ScaleDiVoti.TRENTESIMI);

        VerbaleEsame verbale = new VerbaleEsame(studente, corso, professore, voto);
        this.verbaliInLavorazione.add(verbale);
        scriviInLavorazione();
        return verbale;
    }

    public List<VerbaleEsame> getAllInLavorazione() throws DAOException {
        assicuraInLavorazioneCaricati();
        return new ArrayList<>(this.verbaliInLavorazione);
    }

    public List<VerbaleEsame> getAll() throws DAOException {
        assicuraConclusiCaricati();
        return new ArrayList<>(this.verbaliConclusi);
    }

    public void aggiorna(VerbaleEsame verbale) throws DAOException {
        assicuraInLavorazioneCaricati();
        if (!this.verbaliInLavorazione.contains(verbale)) {
            throw new DAOException("Il verbale da aggiornare non è tra quelli in lavorazione");
        }
        scriviInLavorazione();
    }


    public void salva(VerbaleEsame verbale) throws DAOException {
        assicuraInLavorazioneCaricati();
        assicuraConclusiCaricati();
        this.verbaliInLavorazione.remove(verbale);
        this.verbaliConclusi.add(verbale);
        scriviConcluso(verbale);
        scriviInLavorazione();
    }

    public void scarta(VerbaleEsame verbale) throws DAOException {
        assicuraInLavorazioneCaricati();
        this.verbaliInLavorazione.remove(verbale);
        scriviInLavorazione();
    }

    private void assicuraConclusiCaricati() throws DAOException {
        if (!this.conclusiCaricati) {
            caricaConclusi();
            this.conclusiCaricati = true;
        }
    }

    private void assicuraInLavorazioneCaricati() throws DAOException {
        if (!this.inLavorazioneCaricati) {
            caricaInLavorazione();
            this.inLavorazioneCaricati = true;
        }
    }

    /**
     * DEMO: non c'è persistenza, quindi non c'è niente da caricare.
     *
     * @throws DAOException se la persistenza non è leggibile
     */
    protected void caricaInLavorazione() throws DAOException {
        // DEMO: niente da caricare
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
    protected void scriviInLavorazione() throws DAOException {
        // DEMO: nessuna persistenza, la scrittura è vuota
    }

    /**
     * DEMO: nessuna persistenza, la scrittura è vuota.
     *
     * @throws DAOException se la scrittura fallisce
     */
    protected void scriviConcluso(VerbaleEsame verbale) throws DAOException {
        // DEMO: nessuna persistenza, la scrittura è vuota
    }
}