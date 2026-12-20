package verbalizzazione.view.gui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import verbalizzazione.bean.EsitoBean;
import verbalizzazione.bean.VerbaleBean;
import verbalizzazione.view.Schermata;

import java.io.IOException;

public class CoordinatorGUI extends Application {

    private static final String TITOLO = "Verbalizzazione esame";
    private static final int LARGHEZZA = 600;
    private static final int ALTEZZA = 400;

    private static final String CODICE_DOCENTE = "codice_docente.fxml";
    private static final String MENU = "menu.fxml";
    private static final String STUDENTE_CORSO = "studente_corso.fxml";
    private static final String VOTO = "voto.fxml";
    private static final String FIRMA = "firma.fxml";
    private static final String ESITO = "esito.fxml";

    private Stage stage;
    private final VerbaleBean verbaleInCorso;
    private EsitoBean ultimoEsito;

    public CoordinatorGUI() {
        this.verbaleInCorso = new VerbaleBean();
        this.ultimoEsito = new EsitoBean("");
    }

    @Override
    public void start(Stage stage) throws IOException {
        this.stage = stage;
        this.stage.setTitle(TITOLO);
        mostraSchermata(Schermata.CODICE_DOCENTE);
        this.stage.show();
    }

    public void mostraSchermata(Schermata schermata) throws IOException {
        String fileFxml = switch (schermata) {
            case MENU -> MENU;
            case STUDENTE_CORSO -> STUDENTE_CORSO;
            case VOTO -> VOTO;
            case FIRMA -> FIRMA;
            case ESITO -> ESITO;
            default -> CODICE_DOCENTE;
        };
        FXMLLoader loader = new FXMLLoader(CoordinatorGUI.class.getResource(fileFxml));
        Scene scene = new Scene(loader.load(), LARGHEZZA, ALTEZZA);

        ControllerGrafico controller = loader.getController();
        controller.setCoordinator(this);

        this.stage.setScene(scene);
    }

    public void chiudi() {
        this.stage.close();
    }

    public VerbaleBean verbaleInCorso() {
        return this.verbaleInCorso;
    }

    public EsitoBean ultimoEsito() {
        return this.ultimoEsito;
    }

    public void registraEsito(EsitoBean esito) {
        this.ultimoEsito = esito;
    }
}