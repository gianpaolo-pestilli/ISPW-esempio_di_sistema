package verbalizzazione.view;

import verbalizzazione.bean.DecisioneBean;
import verbalizzazione.bean.PropostaVidimazioneBean;
import verbalizzazione.exception.ViewException;

public interface BoundarySegreteria {
    DecisioneBean richiestaVidimazione(PropostaVidimazioneBean proposta) throws ViewException;
}
