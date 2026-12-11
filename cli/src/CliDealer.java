import domainLogic.Geschaeftslogik;
import domainLogic.KuchenAbstract;
import kuchen.Kuchen;

import java.util.ArrayList;
import java.util.List;

public class CliDealer implements CliListener {
    Geschaeftslogik g;
    public CliDealer(Geschaeftslogik g){
        this.g = g;

        try {
            this.g.addHersteller("lol");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void ifInsert(InsertEvent event) {
        try {
            if (event.getKuchen() instanceof KuchenAbstract ku) {
                g.addKuchen(ku);
                System.out.println("Kuchen wurde im Fach " + ku.getFachnummer() + " hinzugefügt");
            }
            else {
                System.out.println("Kuchen ist kein KuchenAbstract!");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void ifDelete(DeleteEvent event) {
        try {
            g.deleteKuchen(event.getFachnummer());
            System.out.println("Kuchen im Fach " + event.getFachnummer() + " wurde gelöscht");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void ifInspect(InspectEvent event) {
        try {
            g.setInspektionsdatum(event.getFachnummer());
            System.out.println("Inspektionsdatum wurde vergeben an dem Kuchen im Fach: " + event.getFachnummer());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void ifList(ListEvent event) {
        if (g.eingelagerteKuchen(null) == null || g.eingelagerteKuchen(null).isEmpty()) {
            System.out.println("Automat ist leer!");
            return;
        }

        List<Kuchen> kuchen = new ArrayList<>(g.eingelagerteKuchen(null));
        for (Kuchen k : kuchen) {
            if (k instanceof KuchenAbstract ku) {
                System.out.println("Kuchen: " + k + "; Fachnummer: " + ku.getFachnummer() + "; Inspektionsdatum: " + ku.getInspektionsdatum() + "; verbleibende Haltbarkeit in Sekunden: " + ku.getHaltbarkeit().toSeconds());
            }
        }
    }
}
