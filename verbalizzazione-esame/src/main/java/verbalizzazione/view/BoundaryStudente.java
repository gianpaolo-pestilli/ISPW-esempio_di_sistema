package verbalizzazione.view;

import verbalizzazione.bean.DecisioneBean;
import verbalizzazione.bean.PropostaVotoBean;
import verbalizzazione.exception.ViewException;

public interface BoundaryStudente {
    DecisioneBean richiestaApprovazione(PropostaVotoBean proposta) throws ViewException;
}
