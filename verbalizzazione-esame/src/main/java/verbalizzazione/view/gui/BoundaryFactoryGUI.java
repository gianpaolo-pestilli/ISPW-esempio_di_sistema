package verbalizzazione.view.gui;

import verbalizzazione.view.Avvio;
import verbalizzazione.view.BoundaryFactory;
import verbalizzazione.view.BoundaryProfessore;
import verbalizzazione.view.BoundarySegreteria;
import verbalizzazione.view.BoundaryStudente;

public class BoundaryFactoryGUI extends BoundaryFactory {

    public BoundaryFactoryGUI() {
        super();
    }

    @Override
    public Avvio creaAvvio() {
        return new AvvioGUI();
    }

    @Override
    public BoundaryStudente creaBoundaryStudente() {
        return new BoundaryStudenteGUI();
    }

    @Override
    public BoundaryProfessore creaBoundaryProfessore() {
        return new BoundaryProfessoreGUI();
    }

    @Override
    public BoundarySegreteria creaBoundarySegreteria() {
        return new BoundarySegreteriaGUI();
    }
}
