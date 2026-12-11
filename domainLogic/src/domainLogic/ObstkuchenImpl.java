package domainLogic;

import kuchen.Allergen;
import kuchen.Obstkuchen;
import verwaltung.Hersteller;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.Collection;

public class ObstkuchenImpl extends KuchenAbstract implements Obstkuchen {
    private final String obstsorte;

    public ObstkuchenImpl(String obstsorte, Hersteller hersteller, Collection<Allergen> allergene, int naehrwert, Duration haltbarkeit, BigDecimal preis){
        super(hersteller, allergene, naehrwert, haltbarkeit, preis);

        if(obstsorte == null || obstsorte.isBlank()){
            throw new IllegalArgumentException("Obstsorte darf nicht null/leer sein!");
        }

        this.obstsorte = obstsorte.trim();
    }

    @Override
    public String getObstsorte() {
        return obstsorte;
    }
}
