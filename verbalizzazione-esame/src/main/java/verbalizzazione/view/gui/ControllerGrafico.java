package verbalizzazione.view.gui;

import verbalizzazione.bean.EsitoBean;
import verbalizzazione.bean.ProfessoreBean;
import verbalizzazione.bean.StudenteBean;
import verbalizzazione.bean.VerbaleBean;
import verbalizzazione.exception.BeanException;
import verbalizzazione.view.Schermata;

import java.io.IOException;

public abstract class ControllerGrafico {

    private CoordinatorGUI coordinator;

    protected ControllerGrafico() {
        this.coordinator = null;
    }

    public void setCoordinator(CoordinatorGUI coordinator) {
        this.coordinator = coordinator;
        preparaSchermata();
    }

    protected abstract void preparaSchermata();

    protected void cambiaSchermata(Schermata schermata) throws IOException {
        this.coordinator.mostraSchermata(schermata);
    }

    protected void logout() throws IOException {
        this.coordinator.logout();
    }

    protected VerbaleBean verbaleInCorso() {
        return this.coordinator.verbaleInCorso();
    }

    protected ProfessoreBean professore() throws BeanException {
        ProfessoreBean professore = new ProfessoreBean();
        professore.setCodiceProfessore(verbaleInCorso().getCodiceProfessore());
        return professore;
    }

    protected StudenteBean studente() {
        return this.coordinator.studente();
    }

    protected EsitoBean ultimoEsito() {
        return this.coordinator.ultimoEsito();
    }

    protected void registraEsito(EsitoBean esito) {
        this.coordinator.registraEsito(esito);
    }

    protected void chiudiApplicazione() {
        this.coordinator.chiudi();
    }
}