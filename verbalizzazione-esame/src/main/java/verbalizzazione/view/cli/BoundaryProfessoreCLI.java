package verbalizzazione.view.cli;

import verbalizzazione.bean.DecisioneBean;
import verbalizzazione.view.BoundaryProfessore;

public class BoundaryProfessoreCLI implements BoundaryProfessore {

    @Override
    public void notificaDecisioneStudente(DecisioneBean decisione) {
        String esito = decisione.isPositiva() ? "accettato (verbale pronto per la firma)" : "rifiutato";
        System.out.println("[NOTIFICA per il professore] lo studente " + decisione.getMatricola()
                + " ha " + esito + " il voto del corso " + decisione.getCodiceCorso());
    }
}
