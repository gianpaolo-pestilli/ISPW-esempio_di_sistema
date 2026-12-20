package verbalizzazione.dao;

import verbalizzazione.model.ScaleDiVoti;
import verbalizzazione.model.Voto;

import java.util.ArrayList;
import java.util.List;

public class VotoDAO {
    // I voti non hanno cache

    public Voto getByValutazione(int valutazione, ScaleDiVoti scala) {
        return new Voto(valutazione, scala);
        }
}
