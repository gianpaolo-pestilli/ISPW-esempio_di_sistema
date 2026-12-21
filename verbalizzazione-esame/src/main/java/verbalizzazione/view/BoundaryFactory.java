package verbalizzazione.view;

import verbalizzazione.config.Configurazione;
import verbalizzazione.view.cli.BoundaryFactoryCLI;
import verbalizzazione.view.gui.BoundaryFactoryGUI;

public abstract class BoundaryFactory {

    private static BoundaryFactory instance = null;

    protected BoundaryFactory() {}

    public static synchronized BoundaryFactory getInstance() {
        if (instance == null) {
            switch (Configurazione.getInstance().interfacciaScelta()) {
                case GUI -> instance = new BoundaryFactoryGUI();
                case CLI -> instance = new BoundaryFactoryCLI();
            }
        }
        return instance;
    }

    public abstract Avvio creaAvvio();

    public abstract BoundaryStudente creaBoundaryStudente();

    public abstract BoundaryProfessore creaBoundaryProfessore();

    public abstract BoundarySegreteria creaBoundarySegreteria();
}
