package domainLogic;

import kuchen.*;
import verwaltung.Hersteller;
import verwaltung.Verkaufsobjekt;

import java.util.*;

public class Geschaeftslogik {
    private final Map<String, Hersteller> allHersteller = new HashMap<>();
    private final Map<Integer, Verkaufsobjekt> allKuchen = new HashMap<>();

    private final int maxCapacity;

    public Geschaeftslogik(int maxCapacity) {
        if(maxCapacity <= 0){
            throw new IllegalArgumentException("Gesamtkapazität muss größer als 0 sein!");
        }
        this.maxCapacity = maxCapacity;
    }

    public void deleteHerstellerRestriktiv(Hersteller hersteller){

        if(hersteller == null){
            throw new IllegalArgumentException("Hersteller darf nicht null sein!");
        }

        if(hersteller.getName() == null){
            throw new IllegalArgumentException("Herstellername darf nicht null sein!");
        }

        if(!allHersteller.containsKey(hersteller.getName())){
            throw new IllegalArgumentException("Hersteller existiert nicht!");
        }


        for(int i = 1; i <= getMaxCapacity(); i++){
            if(allKuchen.containsKey(i)){
                if(allKuchen.get(i) instanceof Kuchen k){
                    if(k.getHersteller().getName().equals(hersteller.getName())){
                        throw new IllegalArgumentException("Es existieren noch Kuchen von diesem Hersteller im Automaten!");
                    }
                }
            }
        }

        allHersteller.remove(hersteller.getName());

    }

    public void deleteHerstellerCascading(Hersteller hersteller){

        if(hersteller == null){
            throw new IllegalArgumentException("Hersteller darf nicht null sein!");
        }

        if(hersteller.getName() == null){
            throw new IllegalArgumentException("Herstellername darf nicht null sein!");
        }

        if(!allHersteller.containsKey(hersteller.getName())){
            throw new IllegalArgumentException("Hersteller existiert nicht!");
        }

        for(int i = 1; i <= getMaxCapacity(); i++){
            if(allKuchen.containsKey(i)){
                if(allKuchen.get(i) instanceof Kuchen k){
                    if(k.getHersteller().getName().equals(hersteller.getName())){
                        deleteKuchen(i);
                    }
                }
            }
        }

        allHersteller.remove(hersteller.getName());

    }


    public void deleteKuchen(int fachnummer){

        if(fachnummer < 1 || fachnummer > getMaxCapacity()){
            throw new IllegalArgumentException("Fachnummer liegt außerhalb des Bereiches!");
        }

        if(allKuchen.get(fachnummer) == null){
            throw new IllegalArgumentException("Dieses Fach ist bereits leer!");
        }

        allKuchen.remove(fachnummer);


    }



    public void setInspektionsdatum(int fachnummer){

        if(fachnummer < 1 || fachnummer > getMaxCapacity()){
            throw new IllegalArgumentException("Fachnummer liegt außerhalb des Bereiches!");
        }

        if(allKuchen.get(fachnummer) == null){
            throw new IllegalArgumentException("Dieses Fach ist leer!");
        }

        if(allKuchen.get(fachnummer) instanceof KuchenAbstract k){
            k.setInspektionsdatum(new Date());
        }


    }


    public List<String> getAllergene(boolean a){
        List<String> allAllergene = new ArrayList<>();
        List<String> allAllergene2 = new ArrayList<>();

        for(int i = 1; i <= getMaxCapacity(); i++){
            if(allKuchen.get(i) instanceof Kuchen k){
                if(k.getAllergene() != null){
                    for(Allergen allergen : k.getAllergene()){
                        allAllergene.add(allergen.toString());
                    }
                }
            }
        }

        if(!a){
            for(Allergen allergen : Allergen.values()){
                allAllergene2.add(allergen.toString());
            }

            allAllergene2.removeAll(allAllergene);
        }

        if(a) return new ArrayList<>(new HashSet<>(allAllergene));
        return new ArrayList<>(new HashSet<>(allAllergene2));
    }


    public List<Kuchen> eingelagerteKuchen(String s){
        List<Kuchen> listeEingelagerteKuchen = new ArrayList<>();
        String sorte;

        if(s != null){
            sorte = s.trim();
        }
        else{
            sorte = null;
        }

        if(sorte == null || sorte.isBlank()) {
            for(int i = 1; i <= getMaxCapacity(); i++) {
                if (allKuchen.containsKey(i)) {
                    if (allKuchen.get(i) instanceof Kuchen k) {
                        listeEingelagerteKuchen.add(k);
                    }
                }
            }
        }

        else if (sorte.equalsIgnoreCase("Kremkuchen")) {
            for(int i = 1; i <= getMaxCapacity(); i++) {
                if (allKuchen.containsKey(i)) {
                    // QUELLE: Gemini 3.8 Flash, 22.10.2026
                    if (allKuchen.get(i) instanceof Kremkuchen k && !(allKuchen.get(i) instanceof Obsttorte)) {
                        listeEingelagerteKuchen.add(k);
                    }
                    // QUELLE ENDE
                }
            }
        }

        else if (sorte.equalsIgnoreCase("Obstkuchen")) {
            for(int i = 1; i <= getMaxCapacity(); i++) {
                if (allKuchen.containsKey(i)) {
                    // QUELLE: Gemini 3.8 Flash, 22.10.2026
                    if (allKuchen.get(i) instanceof Obstkuchen o && !(allKuchen.get(i) instanceof Obsttorte)) {
                        listeEingelagerteKuchen.add(o);
                    }
                    // QUELLE ENDE
                }
            }
        }

        else if (sorte.equalsIgnoreCase("Obsttorte")) {
            for(int i = 1; i <= getMaxCapacity(); i++) {
                if (allKuchen.containsKey(i)) {
                    if (allKuchen.get(i) instanceof Obsttorte o) {
                        listeEingelagerteKuchen.add(o);
                    }
                }
            }
        }

        return Collections.unmodifiableList(listeEingelagerteKuchen);
    }



    public Map<Hersteller, Integer> getHerstellerMitKuchenAnzahl(){
        Map<Hersteller, Integer> herstellerMitKuchenAnzahl = new HashMap<>();

        for(Hersteller hersteller : allHersteller.values()){
            herstellerMitKuchenAnzahl.put(hersteller, 0);
        }

        for(int i = 1; i <= getMaxCapacity(); i++){
            if (allKuchen.containsKey(i)) {
                if (allKuchen.get(i) instanceof Kuchen k) {
                    if(herstellerMitKuchenAnzahl.containsKey(k.getHersteller())) {
                        herstellerMitKuchenAnzahl.put(k.getHersteller(), herstellerMitKuchenAnzahl.get(k.getHersteller()) + 1);
                    }
                }
            }
        }

        return Collections.unmodifiableMap(herstellerMitKuchenAnzahl);
    }


    public <T extends Kuchen & Verkaufsobjekt> void addKuchen(T kuchen){
        if(kuchen == null){
            throw new IllegalArgumentException("Kuchen darf nicht null sein!");
        }

        if(!herstellerExists(kuchen.getHersteller().getName())) {
            throw new IllegalArgumentException("Hersteller nicht registriert!");
        }

        if(allKuchen.size() >= getMaxCapacity()){
            throw new IllegalStateException("Gesamtkapazität erreicht!");
        }

        if(!(kuchen instanceof KuchenAbstract ka)){
            throw new IllegalArgumentException("Kuchen muss ein KuchenAbstract sein!");
        }

        for(int i = 1; i <= getMaxCapacity(); i++){
            if(!allKuchen.containsKey(i)){
                ka.setFachnummer(i);
                ka.setEinfuegeDatum(new Date());
                allKuchen.put(i,kuchen);
                break;
            }
        }

    }



    public void addHersteller(String name){

        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("Herstellername darf nicht null/leer sein!");
        }

        String nameTrimed = name.trim();

        if(herstellerExists(nameTrimed)){
            throw new IllegalArgumentException("Hersteller existiert bereits!");
        }
        else {
            allHersteller.put(nameTrimed, new HerstellerImpl(nameTrimed));
        }
    }






    public boolean herstellerExists(String name){
        if(name == null || name.isBlank()) throw new IllegalArgumentException("Herstellername darf nicht null/leer sein!");
        return allHersteller.containsKey(name.trim());
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }


}
