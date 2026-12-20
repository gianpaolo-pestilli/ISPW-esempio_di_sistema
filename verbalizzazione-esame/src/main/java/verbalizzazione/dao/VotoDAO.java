package verbalizzazione.dao;

import verbalizzazione.model.ScaleDiVoti;
import verbalizzazione.model.Voto;

public class VotoDAO {
    // I voti non hanno cache

    public Voto getByValutazione(int valutazione, ScaleDiVoti scala) {
        return new Voto(valutazione, scala);
        }
}
