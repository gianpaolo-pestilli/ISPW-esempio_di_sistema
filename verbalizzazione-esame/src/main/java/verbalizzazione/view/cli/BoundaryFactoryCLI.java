package verbalizzazione.view.cli;

import verbalizzazione.view.Avvio;
import verbalizzazione.view.BoundaryFactory;
import verbalizzazione.view.BoundarySegreteria;
import verbalizzazione.view.BoundaryStudente;

public class BoundaryFactoryCLI extends BoundaryFactory {

    public BoundaryFactoryCLI() {
        super();
    }

    @Override
    public Avvio creaAvvio() {
        return new AvvioCLI();
    }

    @Override
    public BoundaryStudente creaBoundaryStudente() {
        return new ControllerGraficoStudenteCLI();
    }

    @Override
    public BoundarySegreteria creaBoundarySegreteria() {
        return new ControllerGraficoSegreteriaCLI();
    }
}
