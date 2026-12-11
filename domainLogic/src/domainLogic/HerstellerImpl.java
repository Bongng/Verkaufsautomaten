package domainLogic;

import verwaltung.Hersteller;

import java.util.Objects;

public class HerstellerImpl implements Hersteller{
    private final String name;

    public HerstellerImpl(String name){

        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("Kein Hersteller Name angegeben!");
        }
        else{
            this.name = name.trim();
        }

    }

    @Override
    public String getName(){
        return name;
    }

    // QUELLE: Gemini 3.8 Flash, 22.10.2026
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null) return false;
        if (!(o instanceof Hersteller that)) return false;
        return Objects.equals(this.name, that.getName());
    }

    // QUELLE: Gemini 3.8 Flash, 22.10.2026
    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

}
