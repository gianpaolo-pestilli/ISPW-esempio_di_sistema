package verbalizzazione.controller;

import verbalizzazione.bean.DecisioneBean;
import verbalizzazione.bean.EsitoBean;
import verbalizzazione.bean.PropostaVidimazioneBean;
import verbalizzazione.bean.PropostaVotoBean;
import verbalizzazione.bean.VerbaleBean;
import verbalizzazione.dao.DAOFactory;
import verbalizzazione.dao.VerbaleEsameDAO;
import verbalizzazione.exception.ControllerException;
import verbalizzazione.exception.DAOException;
import verbalizzazione.exception.ViewException;
import verbalizzazione.model.VerbaleEsame;
import verbalizzazione.view.BoundaryFactory;
import verbalizzazione.view.BoundarySegreteria;
import verbalizzazione.view.BoundaryStudente;

public class VerbalizzazioneEsameController {

    public DecisioneBean compilaVerbale(VerbaleBean datiVerbale) throws ControllerException {
        VerbaleEsameDAO verbaleDAO = DAOFactory.getInstance().creaVerbaleEsameDAO();

        VerbaleEsame verbale;
        try {
            verbale = verbaleDAO.creaVerbale(datiVerbale.getCodiceProfessore(), datiVerbale.getMatricola(),
                    datiVerbale.getCodiceCorso(), datiVerbale.getVoto());
        } catch (DAOException e) {
            throw new ControllerException("Impossibile compilare il verbale: " + e.getMessage(), e);
        }

        PropostaVotoBean proposta = new PropostaVotoBean(verbale.codiceCorso(), verbale.descrizioneVoto());
        DecisioneBean decisione;
        try {
            BoundaryStudente boundaryStudente = BoundaryFactory.getInstance().creaBoundaryStudente();
            decisione = boundaryStudente.richiestaApprovazione(proposta);
        } catch (ViewException e) {
            verbaleDAO.scarta(verbale);
            throw new ControllerException("Impossibile contattare lo studente: " + e.getMessage(), e);
        }

        verbale.registraDecisione(decisione.isPositiva());
        if (!verbale.accettato()) {
            verbaleDAO.scarta(verbale);
        }
        return decisione;
    }

    public EsitoBean firmaVerbale(VerbaleBean datiVerbale) throws ControllerException {
        VerbaleEsameDAO verbaleDAO = DAOFactory.getInstance().creaVerbaleEsameDAO();
        VerbaleEsame verbale = cercaVerbaleInLavorazione(verbaleDAO, datiVerbale);

        verbale.validaDalProfessore();

        PropostaVidimazioneBean proposta = new PropostaVidimazioneBean(verbale.matricolaStudente(),
                verbale.codiceCorso(), verbale.codiceVerbalizzante(), verbale.descrizioneVoto(), verbale.firma());
        DecisioneBean vidimazione;
        try {
            BoundarySegreteria boundarySegreteria = BoundaryFactory.getInstance().creaBoundarySegreteria();
            vidimazione = boundarySegreteria.richiestaVidimazione(proposta);
        } catch (ViewException e) {
            verbaleDAO.scarta(verbale);
            throw new ControllerException("Impossibile contattare la segreteria: " + e.getMessage(), e);
        }

        if (!vidimazione.isPositiva()) {
            verbaleDAO.scarta(verbale);
            return new EsitoBean("Verbale scartato: la segreteria non lo ha vidimato");
        }

        verbale.vidima();
        try {
            verbaleDAO.salva(verbale);
        } catch (DAOException e) {
            throw new ControllerException("Verbale vidimato ma non registrato: " + e.getMessage(), e);
        }
        return new EsitoBean("Verbale registrato: studente " + verbale.matricolaStudente() + ", corso "
                + verbale.codiceCorso() + ", voto " + verbale.descrizioneVoto());
    }

    public void annullaVerbale(VerbaleBean datiVerbale) throws ControllerException {
        VerbaleEsameDAO verbaleDAO = DAOFactory.getInstance().creaVerbaleEsameDAO();
        VerbaleEsame verbale = cercaVerbaleInLavorazione(verbaleDAO, datiVerbale);
        verbaleDAO.scarta(verbale);
    }

    private VerbaleEsame cercaVerbaleInLavorazione(VerbaleEsameDAO verbaleDAO, VerbaleBean datiVerbale) throws ControllerException {
        for (VerbaleEsame verbale : verbaleDAO.getAllInLavorazione()) {
            if (verbale.riguarda(datiVerbale.getMatricola(), datiVerbale.getCodiceCorso())) {
                return verbale;
            }
        }
        throw new ControllerException("Nessun verbale in lavorazione per lo studente " + datiVerbale.getMatricola()
                + " e il corso " + datiVerbale.getCodiceCorso());
    }
}
