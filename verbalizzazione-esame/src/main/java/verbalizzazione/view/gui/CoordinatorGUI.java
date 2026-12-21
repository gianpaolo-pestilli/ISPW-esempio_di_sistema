package verbalizzazione.view.gui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import verbalizzazione.bean.EsitoBean;
import verbalizzazione.bean.StudenteBean;
import verbalizzazione.bean.VerbaleBean;
import verbalizzazione.view.Schermata;

import java.io.IOException;

public class CoordinatorGUI extends Application {

    private static final String TITOLO = "Verbalizzazione esame";
    private static final int LARGHEZZA = 600;
    private static final int ALTEZZA = 400;

    private static final String SCELTA_RUOLO = "scelta_ruolo.fxml";
    private static final String CODICE_DOCENTE = "codice_docente.fxml";
    private static final String MENU = "menu.fxml";
    private static final String STUDENTE_CORSO = "studente_corso.fxml";
    private static final String VOTO = "voto.fxml";
    private static final String ESITO = "esito.fxml";
    private static final String VERBALI_DA_FIRMARE = "verbali_da_firmare.fxml";
    private static final String MATRICOLA_STUDENTE = "matricola_studente.fxml";
    private static final String VOTI_DA_APPROVARE = "voti_da_approvare.fxml";
    private static final String VERBALI_DA_VIDIMARE = "verbali_da_vidimare.fxml";

    private Stage stage;
    private VerbaleBean verbaleInCorso;
    private StudenteBean studente;
    private EsitoBean ultimoEsito;

    public CoordinatorGUI() {
        this.verbaleInCorso = new VerbaleBean();
        this.studente = new StudenteBean();
        this.ultimoEsito = new EsitoBean("");
    }

    @Override
    public void start(Stage stage) throws IOException {
        this.stage = stage;
        this.stage.setTitle(TITOLO);
        mostraSchermata(Schermata.SCELTA_RUOLO);
        this.stage.show();
    }

    public void mostraSchermata(Schermata schermata) throws IOException {
        String fileFxml = switch (schermata) {
            case CODICE_DOCENTE -> CODICE_DOCENTE;
            case MENU -> MENU;
            case STUDENTE_CORSO -> STUDENTE_CORSO;
            case VOTO -> VOTO;
            case ESITO -> ESITO;
            case VERBALI_DA_FIRMARE -> VERBALI_DA_FIRMARE;
            case MATRICOLA_STUDENTE -> MATRICOLA_STUDENTE;
            case VOTI_DA_APPROVARE -> VOTI_DA_APPROVARE;
            case VERBALI_DA_VIDIMARE -> VERBALI_DA_VIDIMARE;
            default -> SCELTA_RUOLO;
        };
        FXMLLoader loader = new FXMLLoader(CoordinatorGUI.class.getResource(fileFxml));
        Scene scene = new Scene(loader.load(), LARGHEZZA, ALTEZZA);

        ControllerGrafico controller = loader.getController();
        controller.setCoordinator(this);

        this.stage.setScene(scene);
    }
    public void logout() throws IOException {
        this.verbaleInCorso = new VerbaleBean();
        this.studente = new StudenteBean();
        this.ultimoEsito = new EsitoBean("");
        mostraSchermata(Schermata.SCELTA_RUOLO);
    }

    public void chiudi() {
        this.stage.close();
    }

    public VerbaleBean verbaleInCorso() {
        return this.verbaleInCorso;
    }

    public StudenteBean studente() {
        return this.studente;
    }

    public EsitoBean ultimoEsito() {
        return this.ultimoEsito;
    }

    public void registraEsito(EsitoBean esito) {
        this.ultimoEsito = esito;
    }
}
