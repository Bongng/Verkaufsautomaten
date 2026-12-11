import domainLogic.HerstellerImpl;
import domainLogic.KremkuchenImpl;
import domainLogic.KuchenAbstract;
import kuchen.Allergen;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Scanner;

public class Cli {
    private final Scanner scanner;
    private boolean running;
    private final List<CliListener> listeners = new ArrayList<>();
    HerstellerImpl h;

    public Cli(){
        scanner = new Scanner(System.in);
        running = true;
        h = new HerstellerImpl("lol");

    }


    public void addListener(CliListener l) {
        if (l != null) {
            this.listeners.add(l);
        }
    }

    public void start() {
        while (running && scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();

            if (line.isBlank()) {
                continue;
            }

            String[] parts = line.split("\\s+");
            String command = parts[0];

            if (command.equals("insert")) {
                String sorte = "lol";
                Collection<Allergen> allergene = new ArrayList<>();
                int naehrwert = 1;
                Duration haltbarkeit = Duration.ofSeconds(30);
                BigDecimal preis = new BigDecimal("0.32");

                KuchenAbstract k = new KremkuchenImpl(sorte,h,allergene,naehrwert,haltbarkeit,preis);

                InsertEvent event = new InsertEvent(this, k);
                for (CliListener l : listeners) {
                    l.ifInsert(event);
                }

            }

            else if (command.equals("list")) {
                ListEvent event = new ListEvent(this);
                for (CliListener l : listeners) {
                    l.ifList(event);
                }
            }



            else if (command.equals("inspect")) {
                if (parts.length < 2) {
                    System.out.println("Fachnummer nicht angegeben!");
                    continue;
                }

                try {
                    int fachnummer = Integer.parseInt(parts[1]);
                    InspectEvent event = new InspectEvent(this, fachnummer);
                    for (CliListener l : listeners) {
                        l.ifInspect(event);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Fachnummer muss eine Zahl sein!");
                }
            }

            else if (command.equals("delete")) {
                if (parts.length < 2) {
                    System.out.println("Fachnummer nicht angegeben!");
                    continue;
                }

                try {
                    int fachnummer = Integer.parseInt(parts[1]);
                    DeleteEvent event = new DeleteEvent(this, fachnummer);
                    for (CliListener l : listeners) {
                        l.ifDelete(event);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Fachnummer muss eine Zahl sein!");
                }
            }


            else if (command.equals(":x")) {
                running = false;
            }
            else {
                System.out.println("Unbekannter Befehl: " + command);
            }

        }
    }
}