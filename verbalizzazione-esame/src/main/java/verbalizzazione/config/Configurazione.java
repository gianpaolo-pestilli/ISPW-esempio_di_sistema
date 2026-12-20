package verbalizzazione.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;


public class Configurazione {

    private static final String FILE = "config.properties";
    private static final String CHIAVE_INTERFACCIA = "interfaccia";
    private static final String CHIAVE_PERSISTENZA = "persistenza";

    private static Configurazione instance = null;

    private TipoInterfaccia interfaccia;
    private TipoPersistenza persistenza;

    private Configurazione() {
        Properties props = new Properties();
        try (InputStream file = new FileInputStream(FILE)) {
            props.load(file);
            this.interfaccia = TipoInterfaccia.valueOf(props.getProperty(CHIAVE_INTERFACCIA, "CLI").trim().toUpperCase());
            this.persistenza = TipoPersistenza.valueOf(props.getProperty(CHIAVE_PERSISTENZA, "DEMO").trim().toUpperCase());
        } catch (IOException | IllegalArgumentException e) {
            // In caso di fallimento parte la versione CLI DEMO
            this.interfaccia = TipoInterfaccia.CLI;
            this.persistenza = TipoPersistenza.DEMO;
        }
    }

    public static synchronized Configurazione getInstance() {
        if (instance == null) {
            instance = new Configurazione();
        }
        return instance;
    }

    public TipoInterfaccia interfacciaScelta() {
        return this.interfaccia;
    }

    public TipoPersistenza persistenzaScelta() {
        return this.persistenza;
    }
}
