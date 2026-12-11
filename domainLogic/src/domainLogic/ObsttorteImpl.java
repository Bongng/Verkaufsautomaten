package domainLogic;

import kuchen.Allergen;
import kuchen.Obsttorte;
import verwaltung.Hersteller;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.Collection;

public class ObsttorteImpl extends KuchenAbstract implements Obsttorte {
    private final String kremsorte;
    private final String obstsorte;

    public ObsttorteImpl(String kremsorte, String obstsorte, Hersteller hersteller, Collection<Allergen> allergene, int naehrwert, Duration haltbarkeit, BigDecimal preis){
        super(hersteller, allergene, naehrwert, haltbarkeit, preis);

        if(kremsorte == null || kremsorte.isBlank()){
            throw new IllegalArgumentException("Kremsorte darf nicht null/leer sein!");
        }

        if(obstsorte == null || obstsorte.isBlank()){
            throw new IllegalArgumentException("Obstsorte darf nicht null/leer sein!");
        }

        this.kremsorte = kremsorte.trim();
        this.obstsorte = obstsorte.trim();
    }

    @Override
    public String getKremsorte() {
        return kremsorte;
    }

    @Override
    public String getObstsorte() {
        return obstsorte;
    }


}