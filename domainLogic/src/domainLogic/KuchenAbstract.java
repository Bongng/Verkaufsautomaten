package domainLogic;

import kuchen.Allergen;
import kuchen.Kuchen;
import verwaltung.Hersteller;
import verwaltung.Verkaufsobjekt;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.*;

public abstract class KuchenAbstract implements Kuchen, Verkaufsobjekt {
    private final Hersteller hersteller;
    private final Collection<Allergen> allergene;
    private final int naehrwert;
    private final Duration haltbarkeit;
    private final BigDecimal preis;
    private Date inspektionsdatum;
    private int fachnummer;
    private Date einfuegeDatum;

    public KuchenAbstract(Hersteller hersteller, Collection<Allergen> allergene, int naehrwert, Duration haltbarkeit, BigDecimal preis){
        if(hersteller == null){
            throw new IllegalArgumentException("Hersteller darf nicht null sein!");
        }
        if(allergene == null){
            throw new IllegalArgumentException("Allergen darf nicht null sein!");
        }
        if(haltbarkeit == null){
            throw new IllegalArgumentException("Haltbarkeit darf nicht null sein!");
        }
        if(preis == null || preis.compareTo(new BigDecimal("0")) < 0){
            throw new IllegalArgumentException("Preis darf nicht null/negativ sein!");
        }
        if(naehrwert <= 0){
            throw new IllegalArgumentException("Naehrwert darf nicht negativ/0 sein!");
        }

        this.hersteller = hersteller;
        this.allergene = new ArrayList<>(allergene);
        this.naehrwert = naehrwert;
        this.haltbarkeit = haltbarkeit;
        this.preis = preis;

    }

    @Override
    public Hersteller getHersteller() {
        return hersteller;
    }

    @Override
    public Collection<Allergen> getAllergene() {
        // QUELLE: ChatGPT-4o, 18.10.2026
        return Collections.unmodifiableCollection(allergene);
        // QUELLE ENDE
    }

    @Override
    public int getNaehrwert() {
        return naehrwert;
    }

    @Override
    public Duration getHaltbarkeit() {

        if(getEinfuegeDatum() == null){
            return this.haltbarkeit;
        }

        Duration passedTime = Duration.ofMillis(new Date().getTime() - getEinfuegeDatum().getTime());
        Duration remainingTime = this.haltbarkeit.minus(passedTime);

        if(remainingTime.isNegative()) return Duration.ZERO;
        return remainingTime;
    }

    @Override
    public BigDecimal getPreis() {
        return preis;
    }

    @Override
    public Date getInspektionsdatum() {
        if(inspektionsdatum == null){
            return null;
        }
        else{
            return new Date(inspektionsdatum.getTime());
        }
    }

    void setInspektionsdatum(Date inspektionsdatum){
        if(inspektionsdatum == null){
            this.inspektionsdatum = null;
        }
        else{
            this.inspektionsdatum = new Date(inspektionsdatum.getTime());
        }
    }

    @Override
    public int getFachnummer() {
        return fachnummer;
    }

    void setFachnummer(int fachnummer) {
        if (this.fachnummer == 0) {
            this.fachnummer = fachnummer;
        }
        else{
            throw new IllegalStateException("Fachnummer ist vergeben und kann nicht mehr verändert werden!");
        }
    }

    void setEinfuegeDatum(Date einfuegeDatum){
        if(einfuegeDatum == null){
            this.einfuegeDatum = null;
        }
        else{
            this.einfuegeDatum = new Date(einfuegeDatum.getTime());
        }
    }

    public Date getEinfuegeDatum(){
        if(einfuegeDatum == null){
            return null;
        }
        else{
            return new Date(einfuegeDatum.getTime());
        }
    }

}
