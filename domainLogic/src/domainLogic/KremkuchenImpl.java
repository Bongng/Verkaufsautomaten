package domainLogic;

import kuchen.Allergen;
import kuchen.Kremkuchen;
import verwaltung.Hersteller;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.Collection;

public class KremkuchenImpl extends KuchenAbstract implements Kremkuchen {
    private final String kremsorte;

    public KremkuchenImpl(String kremsorte, Hersteller hersteller, Collection<Allergen> allergene, int naehrwert, Duration haltbarkeit, BigDecimal preis){
        super(hersteller, allergene, naehrwert, haltbarkeit, preis);

        if(kremsorte == null || kremsorte.isBlank()){
            throw new IllegalArgumentException("Kremsorte darf nicht null/leer sein!");
        }

        this.kremsorte = kremsorte.trim();
    }

    @Override
    public String getKremsorte() {
        return kremsorte;
    }
}
