package verbalizzazione.controller;

import verbalizzazione.bean.DecisioneBean;
import verbalizzazione.bean.EsitoBean;
import verbalizzazione.bean.ProfessoreBean;
import verbalizzazione.bean.RiepilogoVerbaleBean;
import verbalizzazione.bean.StudenteBean;
import verbalizzazione.bean.VerbaleBean;
import verbalizzazione.dao.DAOFactory;
import verbalizzazione.dao.VerbaleEsameDAO;
import verbalizzazione.exception.ControllerException;
import verbalizzazione.exception.DAOException;
import verbalizzazione.model.VerbaleEsame;
import verbalizzazione.view.BoundaryFactory;

import java.util.ArrayList;
import java.util.List;

public class VerbalizzazioneEsameController {

    // ---------- Professore ----------

    public EsitoBean compilaVerbale(VerbaleBean datiVerbale) throws ControllerException {
        VerbaleEsameDAO verbaleDAO = DAOFactory.getInstance().creaVerbaleEsameDAO();
        try {
            for (VerbaleEsame verbale : verbaleDAO.getAllInLavorazione()) {
                if (verbale.riguarda(datiVerbale.getMatricola(), datiVerbale.getCodiceCorso())) {
                    throw new ControllerException("Esiste già un verbale in lavorazione per lo studente "
                            + datiVerbale.getMatricola() + " e il corso " + datiVerbale.getCodiceCorso());
                }
            }
            for (VerbaleEsame verbale : verbaleDAO.getAll()) {
                if (verbale.riguarda(datiVerbale.getMatricola(), datiVerbale.getCodiceCorso())) {
                    throw new ControllerException("L'esame è già stato verbalizzato per lo studente "
                            + datiVerbale.getMatricola() + " e il corso " + datiVerbale.getCodiceCorso());
                }
            }
            VerbaleEsame verbale = verbaleDAO.creaVerbale(datiVerbale.getCodiceProfessore(), datiVerbale.getMatricola(),
                    datiVerbale.getCodiceCorso(), datiVerbale.getVoto());
            BoundaryFactory.getInstance().creaBoundaryStudente().notificaVotoDaApprovare(riepilogo(verbale));
            return new EsitoBean("Verbale inviato allo studente " + verbale.matricolaStudente() + " per l'approvazione");
        } catch (DAOException e) {
            throw new ControllerException("Impossibile compilare il verbale: " + e.getMessage(), e);
        }
    }

    public List<RiepilogoVerbaleBean> verbaliDaFirmare(ProfessoreBean professore) throws ControllerException {
        try {
            // Se il codice non esiste, il DAO lancia l'eccezione
            DAOFactory.getInstance().creaProfessoreDAO().getByCodice(professore.getCodiceProfessore());
            List<RiepilogoVerbaleBean> risultato = new ArrayList<>();
            for (VerbaleEsame verbale : DAOFactory.getInstance().creaVerbaleEsameDAO().getAllInLavorazione()) {
                if (verbale.daFirmare() && verbale.redattoDa(professore.getCodiceProfessore())) {
                    risultato.add(riepilogo(verbale));
                }
            }
            return risultato;
        } catch (DAOException e) {
            throw new ControllerException("Impossibile recuperare i verbali da firmare: " + e.getMessage(), e);
        }
    }

    public EsitoBean firmaVerbale(RiepilogoVerbaleBean daFirmare) throws ControllerException {
        VerbaleEsameDAO verbaleDAO = DAOFactory.getInstance().creaVerbaleEsameDAO();
        try {
            VerbaleEsame verbale = cercaVerbaleInLavorazione(verbaleDAO, daFirmare.getMatricola(), daFirmare.getCodiceCorso());
            if (!verbale.daFirmare()) {
                throw new ControllerException("Il verbale non è in attesa di firma");
            }
            verbale.validaDalProfessore();
            verbaleDAO.aggiorna(verbale);
            BoundaryFactory.getInstance().creaBoundarySegreteria().notificaVerbaleDaVidimare(riepilogo(verbale));
            return new EsitoBean("Verbale firmato e inviato alla segreteria");
        } catch (DAOException e) {
            throw new ControllerException("Impossibile firmare il verbale: " + e.getMessage(), e);
        }
    }

    // ---------- Studente ----------

    public List<RiepilogoVerbaleBean> votiDaApprovare(StudenteBean studente) throws ControllerException {
        try {
            // Se la matricola non esiste, il DAO lancia l'eccezione
            DAOFactory.getInstance().creaStudenteDAO().getByMatricola(studente.getMatricola());
            List<RiepilogoVerbaleBean> risultato = new ArrayList<>();
            for (VerbaleEsame verbale : DAOFactory.getInstance().creaVerbaleEsameDAO().getAllInLavorazione()) {
                if (verbale.inAttesaDiDecisione() && verbale.riguardaStudente(studente.getMatricola())) {
                    risultato.add(riepilogo(verbale));
                }
            }
            return risultato;
        } catch (DAOException e) {
            throw new ControllerException("Impossibile recuperare i voti da approvare: " + e.getMessage(), e);
        }
    }

    public EsitoBean registraDecisione(DecisioneBean decisione) throws ControllerException {
        VerbaleEsameDAO verbaleDAO = DAOFactory.getInstance().creaVerbaleEsameDAO();
        try {
            VerbaleEsame verbale = cercaVerbaleInLavorazione(verbaleDAO, decisione.getMatricola(), decisione.getCodiceCorso());
            if (!verbale.inAttesaDiDecisione()) {
                throw new ControllerException("Il voto non è in attesa di decisione");
            }
            verbale.registraDecisione(decisione.isPositiva());
            if (verbale.accettato()) {
                verbaleDAO.aggiorna(verbale);
            } else {
                verbaleDAO.scarta(verbale);
            }
            BoundaryFactory.getInstance().creaBoundaryProfessore().notificaDecisioneStudente(decisione);
            return new EsitoBean(decisione.isPositiva() ? "Voto accettato" : "Voto rifiutato: verbale scartato");
        } catch (DAOException e) {
            throw new ControllerException("Impossibile registrare la decisione: " + e.getMessage(), e);
        }
    }

    // ---------- Segreteria ----------

    public List<RiepilogoVerbaleBean> verbaliDaVidimare() throws ControllerException {
        try {
            List<RiepilogoVerbaleBean> risultato = new ArrayList<>();
            for (VerbaleEsame verbale : DAOFactory.getInstance().creaVerbaleEsameDAO().getAllInLavorazione()) {
                if (verbale.daVidimare()) {
                    risultato.add(riepilogo(verbale));
                }
            }
            return risultato;
        } catch (DAOException e) {
            throw new ControllerException("Impossibile recuperare i verbali da vidimare: " + e.getMessage(), e);
        }
    }

    public EsitoBean vidimaVerbale(DecisioneBean vidimazione) throws ControllerException {
        VerbaleEsameDAO verbaleDAO = DAOFactory.getInstance().creaVerbaleEsameDAO();
        try {
            VerbaleEsame verbale = cercaVerbaleInLavorazione(verbaleDAO, vidimazione.getMatricola(), vidimazione.getCodiceCorso());
            if (!verbale.daVidimare()) {
                throw new ControllerException("Il verbale non è in attesa di vidimazione");
            }
            if (!vidimazione.isPositiva()) {
                verbaleDAO.scarta(verbale);
                return new EsitoBean("Verbale scartato: non vidimato");
            }
            verbale.vidima();
            verbaleDAO.salva(verbale);
            return new EsitoBean("Verbale vidimato e registrato");
        } catch (DAOException e) {
            throw new ControllerException("Impossibile completare la vidimazione: " + e.getMessage(), e);
        }
    }


    private VerbaleEsame cercaVerbaleInLavorazione(VerbaleEsameDAO verbaleDAO, String matricola, String codiceCorso)
            throws DAOException, ControllerException {
        for (VerbaleEsame verbale : verbaleDAO.getAllInLavorazione()) {
            if (verbale.riguarda(matricola, codiceCorso)) {
                return verbale;
            }
        }
        throw new ControllerException("Nessun verbale in lavorazione per lo studente " + matricola + " e il corso " + codiceCorso);
    }

    private RiepilogoVerbaleBean riepilogo(VerbaleEsame verbale) {
        return new RiepilogoVerbaleBean(verbale.matricolaStudente(), verbale.codiceCorso(),
                verbale.codiceVerbalizzante(), verbale.descrizioneVoto(), verbale.firma());
    }
}