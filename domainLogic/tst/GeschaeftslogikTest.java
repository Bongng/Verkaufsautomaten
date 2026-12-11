import domainLogic.*;
import kuchen.Allergen;
import kuchen.Kuchen;
import org.junit.jupiter.api.Test;
import verwaltung.Hersteller;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class GeschaeftslogikTest {

    @Test
    void theValueForCapacityShouldBeHigherThanZero() {
        assertThrows(IllegalArgumentException.class, () -> new Geschaeftslogik(0));
        assertThrows(IllegalArgumentException.class, () -> new Geschaeftslogik(-1));
    }

    @Test
    void capacityShouldBeInitialisedCorrectly() {
        Geschaeftslogik g = new Geschaeftslogik(1);
        assertEquals(1,g.getMaxCapacity());
    }

    @Test
    void checkExceptionMessage() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> new Geschaeftslogik(0));
        String text = "Gesamtkapazität muss größer als 0 sein!";

        assertEquals(text, exception.getMessage());

    }

    @Test
    void testDeleteHerstellerRestriktiv(){
        Geschaeftslogik g = new Geschaeftslogik(10);


    }

    @Test
    void testDeleteHerstellerCascading(){
        Geschaeftslogik g = new Geschaeftslogik(10);


    }

    @Test
    void test_DeleteKuchen(){
        Geschaeftslogik g = new Geschaeftslogik(5);

        Hersteller h = new HerstellerImpl("lol");
        Hersteller h2 = new HerstellerImpl("lol2");
        Hersteller h3 = new HerstellerImpl("lol3");

        Collection<Allergen> allergene = new ArrayList<>();
        int naehrwert = 1;
        Duration haltbarkeit = Duration.ofSeconds(30);
        BigDecimal preis = new BigDecimal("0.32");


        KuchenAbstract k1 = new KremkuchenImpl("lol",h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k2 = new ObstkuchenImpl("lol",h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k3 = new KremkuchenImpl("lol",h2,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k4 = new ObsttorteImpl("lol","lol",h2,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k5 = new KremkuchenImpl("lol",h3,allergene,naehrwert,haltbarkeit,preis);


        g.addHersteller(h.getName());
        g.addHersteller(h2.getName());
        g.addHersteller(h3.getName());

        g.addKuchen(k1);
        g.addKuchen(k2);
        g.addKuchen(k3);
        g.addKuchen(k4);
        g.addKuchen(k5);


        g.deleteKuchen(3);


        assertEquals(false,g.eingelagerteKuchen(null).contains(k3));



    }

    @Test
    void test_SetInspektionsdatum(){
        Geschaeftslogik g = new Geschaeftslogik(5);

        Hersteller h = new HerstellerImpl("lol");
        Hersteller h2 = new HerstellerImpl("lol2");
        Hersteller h3 = new HerstellerImpl("lol3");

        Collection<Allergen> allergene = new ArrayList<>();
        int naehrwert = 1;
        Duration haltbarkeit = Duration.ofSeconds(30);
        BigDecimal preis = new BigDecimal("0.32");


        KuchenAbstract k1 = new KremkuchenImpl("lol",h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k2 = new ObstkuchenImpl("lol",h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k3 = new KremkuchenImpl("lol",h2,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k4 = new ObsttorteImpl("lol","lol",h2,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k5 = new KremkuchenImpl("lol",h3,allergene,naehrwert,haltbarkeit,preis);


        g.addHersteller(h.getName());
        g.addHersteller(h2.getName());
        g.addHersteller(h3.getName());

        g.addKuchen(k1);
        g.addKuchen(k2);
        g.addKuchen(k3);
        g.addKuchen(k4);
        g.addKuchen(k5);


        g.setInspektionsdatum(3);
        assertNotEquals(null,k3.getInspektionsdatum());



    }

    @Test
    void testGetAllergene(){
        Geschaeftslogik g = new Geschaeftslogik(5);

        Hersteller h = new HerstellerImpl("lol");
        Hersteller h2 = new HerstellerImpl("lol2");
        Hersteller h3 = new HerstellerImpl("lol3");

        Collection<Allergen> allergene1 = new ArrayList<>();
        allergene1.add(Allergen.Gluten);

        Collection<Allergen> allergene2 = new ArrayList<>();
        allergene2.add(Allergen.Erdnuss);

        Collection<Allergen> allergene3 = new ArrayList<>();
        allergene3.add(Allergen.Haselnuss);

        Collection<Allergen> allergene4 = new ArrayList<>();
        allergene4.add(Allergen.Sesamsamen);

        int naehrwert = 1;
        Duration haltbarkeit = Duration.ofSeconds(30);
        BigDecimal preis = new BigDecimal("0.32");


        KuchenAbstract k1 = new KremkuchenImpl("lol",h,allergene1,naehrwert,haltbarkeit,preis);
        KuchenAbstract k2 = new ObstkuchenImpl("lol",h,allergene1,naehrwert,haltbarkeit,preis);
        KuchenAbstract k3 = new KremkuchenImpl("lol",h2,allergene1,naehrwert,haltbarkeit,preis);
        KuchenAbstract k4 = new ObsttorteImpl("lol","lol",h2,allergene4,naehrwert,haltbarkeit,preis);
        KuchenAbstract k5 = new KremkuchenImpl("lol",h3,allergene4,naehrwert,haltbarkeit,preis);

        g.addHersteller(h.getName());
        g.addHersteller(h2.getName());
        g.addHersteller(h3.getName());

        g.addKuchen(k1);
        g.addKuchen(k2);
        g.addKuchen(k3);
        g.addKuchen(k4);
        g.addKuchen(k5);

        List<String> allAllergene = new ArrayList<>();
        allAllergene.add(Allergen.values().toString());

        List<String> containingAllergene = new ArrayList<>();
        containingAllergene.add(allergene1.toString());
        containingAllergene.add(allergene4.toString());

        List<String> restAllergene = new ArrayList<>();
        restAllergene.add(allergene2.toString());
        restAllergene.add(allergene3.toString());


        assertEquals(containingAllergene,g.getAllergene(true));
        //assertEquals(restAllergene,g.getAllergene(false));


    }



    @Test
    void test_EingelagerteKuchen(){
        Geschaeftslogik g = new Geschaeftslogik(5);

        Hersteller h = new HerstellerImpl("lol");
        Hersteller h2 = new HerstellerImpl("lol2");
        Hersteller h3 = new HerstellerImpl("lol3");

        Collection<Allergen> allergene = new ArrayList<>();
        int naehrwert = 1;
        Duration haltbarkeit = Duration.ofSeconds(30);
        BigDecimal preis = new BigDecimal("0.32");


        KuchenAbstract k1 = new KremkuchenImpl("lol",h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k2 = new ObstkuchenImpl("lol",h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k3 = new KremkuchenImpl("lol",h2,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k4 = new ObsttorteImpl("lol","lol",h2,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k5 = new KremkuchenImpl("lol",h3,allergene,naehrwert,haltbarkeit,preis);


        List<Kuchen> listeEingelagerteKuchen = new ArrayList<>();
        listeEingelagerteKuchen.add(k1);
        listeEingelagerteKuchen.add(k3);
        listeEingelagerteKuchen.add(k5);


        g.addHersteller(h.getName());
        g.addHersteller(h2.getName());
        g.addHersteller(h3.getName());

        g.addKuchen(k1);
        g.addKuchen(k2);
        g.addKuchen(k3);
        g.addKuchen(k4);
        g.addKuchen(k5);


        assertEquals(listeEingelagerteKuchen,g.eingelagerteKuchen(" kremKUchen "));


    }

    @Test
    void testEingelagerteKuchen(){
        Geschaeftslogik g = new Geschaeftslogik(5);

        Hersteller h = new HerstellerImpl("lol");
        Hersteller h2 = new HerstellerImpl("lol2");
        Hersteller h3 = new HerstellerImpl("lol3");

        Collection<Allergen> allergene = new ArrayList<>();
        int naehrwert = 1;
        Duration haltbarkeit = Duration.ofSeconds(30);
        BigDecimal preis = new BigDecimal("0.32");


        KuchenAbstract k1 = new KremkuchenImpl("lol",h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k2 = new ObstkuchenImpl("lol",h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k3 = new KremkuchenImpl("lol",h2,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k4 = new ObsttorteImpl("lol","lol",h2,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k5 = new KremkuchenImpl("lol",h3,allergene,naehrwert,haltbarkeit,preis);


        List<Kuchen> listeEingelagerteKuchen = new ArrayList<>();
        listeEingelagerteKuchen.add(k1);
        listeEingelagerteKuchen.add(k2);
        listeEingelagerteKuchen.add(k3);
        listeEingelagerteKuchen.add(k4);
        listeEingelagerteKuchen.add(k5);


        g.addHersteller(h.getName());
        g.addHersteller(h2.getName());
        g.addHersteller(h3.getName());

        g.addKuchen(k1);
        g.addKuchen(k2);
        g.addKuchen(k3);
        g.addKuchen(k4);
        g.addKuchen(k5);

        assertEquals(listeEingelagerteKuchen,g.eingelagerteKuchen(null));
        assertEquals(listeEingelagerteKuchen,g.eingelagerteKuchen(" "));

        listeEingelagerteKuchen = new ArrayList<>();
        listeEingelagerteKuchen.add(k1);
        listeEingelagerteKuchen.add(k3);
        listeEingelagerteKuchen.add(k5);

        assertEquals(listeEingelagerteKuchen,g.eingelagerteKuchen(" kremKUchen "));




        List<Kuchen> a = g.eingelagerteKuchen(null);
        assertThrows(UnsupportedOperationException.class, () -> a.add(new KremkuchenImpl("lol",h,allergene,naehrwert,haltbarkeit,preis)));




        listeEingelagerteKuchen = new ArrayList<>();
        listeEingelagerteKuchen.add(k2);

        assertEquals(listeEingelagerteKuchen,g.eingelagerteKuchen(" ObstKUChen "));



        listeEingelagerteKuchen = new ArrayList<>();
        listeEingelagerteKuchen.add(k4);

        assertEquals(listeEingelagerteKuchen,g.eingelagerteKuchen(" OBSTtorte "));



    }

    @Test
    void getHerstellerMitKuchenAnzahl(){
        Geschaeftslogik g = new Geschaeftslogik(5);

        String kremsorte = "lol";

        Hersteller h = new HerstellerImpl("lol");
        Hersteller h2 = new HerstellerImpl("lol2");
        Hersteller h3 = new HerstellerImpl("lol3");

        Collection<Allergen> allergene = new ArrayList<>();
        int naehrwert = 1;
        Duration haltbarkeit = Duration.ofSeconds(30);
        BigDecimal preis = new BigDecimal("0.32");


        g.addHersteller(h.getName());
        g.addHersteller(h2.getName());
        g.addHersteller(h3.getName());

        Map<Hersteller, Integer> a = new HashMap<>();
        a.put(h,0);
        a.put(h2,0);
        a.put(h3,0);

        assertEquals(a, g.getHerstellerMitKuchenAnzahl());

        KuchenAbstract k1 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k2 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k3 = new KremkuchenImpl(kremsorte,h2,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k4 = new KremkuchenImpl(kremsorte,h2,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k5 = new KremkuchenImpl(kremsorte,h3,allergene,naehrwert,haltbarkeit,preis);

        g.addKuchen(k1);
        g.addKuchen(k2);
        g.addKuchen(k3);
        g.addKuchen(k4);
        g.addKuchen(k5);

        a.put(h,2);
        a.put(h2,2);
        a.put(h3,1);

        assertEquals(a, g.getHerstellerMitKuchenAnzahl());

        Map<Hersteller, Integer> b = g.getHerstellerMitKuchenAnzahl();
        assertThrows(UnsupportedOperationException.class, () -> b.put(h,1));


    }




    @Test
    void testAddKuchen(){
        Geschaeftslogik g = new Geschaeftslogik(10);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> g.addKuchen(null));
        assertEquals("Kuchen darf nicht null sein!", exception.getMessage());

        String kremsorte = "lol";
        Hersteller h = new HerstellerImpl("lol");
        Collection<Allergen> allergene = new ArrayList<>();
        int naehrwert = 1;
        Duration haltbarkeit = Duration.ofSeconds(30);
        BigDecimal preis = new BigDecimal("0.32");

        KuchenAbstract k = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);

        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> g.addKuchen(k));
        assertEquals("Hersteller nicht registriert!", exception2.getMessage());


        g.addHersteller(h.getName());

        assertDoesNotThrow(() -> g.addKuchen(k));


        KuchenAbstract k1 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k2 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k3 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k4 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k5 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k6 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k7 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k8 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k9 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k10 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k11 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);

        g.addKuchen(k1);
        g.addKuchen(k2);
        g.addKuchen(k3);
        g.addKuchen(k4);
        g.addKuchen(k5);
        g.addKuchen(k6);
        g.addKuchen(k7);
        g.addKuchen(k8);
        g.addKuchen(k9);


        Exception exception3 = assertThrows(IllegalStateException.class, () -> g.addKuchen(k10));
        assertEquals("Gesamtkapazität erreicht!", exception3.getMessage());


        g.deleteKuchen(5);
        g.deleteKuchen(10);

        assertDoesNotThrow(() -> g.addKuchen(k10));

        assertEquals(5, k10.getFachnummer());
        assertNotEquals(6, k10.getFachnummer());
        assertNotEquals(10, k10.getFachnummer());

        assertDoesNotThrow(() -> g.addKuchen(k11));
        assertEquals(10, k11.getFachnummer());
        assertNotEquals(null, k11.getEinfuegeDatum());


    }

    @Test
    void testAddKuchenNichtNull_exception(){
        Geschaeftslogik g = new Geschaeftslogik(10);

        assertThrows(IllegalArgumentException.class, () -> g.addKuchen(null));
    }

    @Test
    void testAddKuchen_hersteller_registriert(){
        Geschaeftslogik g = new Geschaeftslogik(10);

        String kremsorte = "lol";
        Hersteller h = new HerstellerImpl("lol");
        Collection<Allergen> allergene = new ArrayList<>();
        int naehrwert = 1;
        Duration haltbarkeit = Duration.ofSeconds(30);
        BigDecimal preis = new BigDecimal("0.32");

        KuchenAbstract k = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);

        assertThrows(IllegalArgumentException.class, () -> g.addKuchen(k));

    }

    @Test
    void testAddKuchen_exception_wird_nicht_faelschlich_geworfen(){
        Geschaeftslogik g = new Geschaeftslogik(10);

        String kremsorte = "lol";
        Hersteller h = new HerstellerImpl("lol");
        Collection<Allergen> allergene = new ArrayList<>();
        int naehrwert = 1;
        Duration haltbarkeit = Duration.ofSeconds(30);
        BigDecimal preis = new BigDecimal("0.32");

        KuchenAbstract k = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);

        g.addHersteller(h.getName());

        assertDoesNotThrow(() -> g.addKuchen(k));


    }

    @Test
    void testAddKuchen_exception_wenn_gesamtkapazität_erreicht(){
        Geschaeftslogik g = new Geschaeftslogik(10);

        String kremsorte = "lol";
        Hersteller h = new HerstellerImpl("lol");
        Collection<Allergen> allergene = new ArrayList<>();
        int naehrwert = 1;
        Duration haltbarkeit = Duration.ofSeconds(30);
        BigDecimal preis = new BigDecimal("0.32");

        KuchenAbstract k = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);

        g.addHersteller(h.getName());

        g.addKuchen(k);

        KuchenAbstract k1 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k2 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k3 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k4 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k5 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k6 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k7 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k8 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k9 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k10 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k11 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);

        g.addKuchen(k1);
        g.addKuchen(k2);
        g.addKuchen(k3);
        g.addKuchen(k4);
        g.addKuchen(k5);
        g.addKuchen(k6);
        g.addKuchen(k7);
        g.addKuchen(k8);
        g.addKuchen(k9);


        assertThrows(IllegalStateException.class, () -> g.addKuchen(k10));


    }

    @Test
    void testAddKuchen_kein_falscher_exception_beim_addKuchen_nach_deleteKuchen(){
        Geschaeftslogik g = new Geschaeftslogik(10);

        String kremsorte = "lol";
        Hersteller h = new HerstellerImpl("lol");
        Collection<Allergen> allergene = new ArrayList<>();
        int naehrwert = 1;
        Duration haltbarkeit = Duration.ofSeconds(30);
        BigDecimal preis = new BigDecimal("0.32");

        KuchenAbstract k = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);

        g.addHersteller(h.getName());

        g.addKuchen(k);


        KuchenAbstract k1 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k2 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k3 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k4 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k5 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k6 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k7 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k8 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k9 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k10 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k11 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);

        g.addKuchen(k1);
        g.addKuchen(k2);
        g.addKuchen(k3);
        g.addKuchen(k4);
        g.addKuchen(k5);
        g.addKuchen(k6);
        g.addKuchen(k7);
        g.addKuchen(k8);
        g.addKuchen(k9);


        g.deleteKuchen(5);
        g.deleteKuchen(10);

        assertDoesNotThrow(() -> g.addKuchen(k10));


    }

    @Test
    void testAddKuchen_fachnummer_wird_richtig_vergeben(){
        Geschaeftslogik g = new Geschaeftslogik(10);

        String kremsorte = "lol";
        Hersteller h = new HerstellerImpl("lol");
        Collection<Allergen> allergene = new ArrayList<>();
        int naehrwert = 1;
        Duration haltbarkeit = Duration.ofSeconds(30);
        BigDecimal preis = new BigDecimal("0.32");

        KuchenAbstract k = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);

        g.addHersteller(h.getName());

        g.addKuchen(k);


        KuchenAbstract k1 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k2 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k3 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k4 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k5 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k6 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k7 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k8 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k9 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k10 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k11 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);

        g.addKuchen(k1);
        g.addKuchen(k2);
        g.addKuchen(k3);
        g.addKuchen(k4);
        g.addKuchen(k5);
        g.addKuchen(k6);
        g.addKuchen(k7);
        g.addKuchen(k8);
        g.addKuchen(k9);


        g.deleteKuchen(5);
        g.deleteKuchen(10);

        g.addKuchen(k10);

        assertEquals(5, k10.getFachnummer());


    }

    @Test
    void testAddKuchen_fachnummer_wird_nicht_falsch_vergeben_und_for_schleife_funktioniert(){
        Geschaeftslogik g = new Geschaeftslogik(10);

        String kremsorte = "lol";
        Hersteller h = new HerstellerImpl("lol");
        Collection<Allergen> allergene = new ArrayList<>();
        int naehrwert = 1;
        Duration haltbarkeit = Duration.ofSeconds(30);
        BigDecimal preis = new BigDecimal("0.32");

        KuchenAbstract k = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);

        g.addHersteller(h.getName());

        g.addKuchen(k);


        KuchenAbstract k1 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k2 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k3 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k4 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k5 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k6 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k7 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k8 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k9 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k10 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k11 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);

        g.addKuchen(k1);
        g.addKuchen(k2);
        g.addKuchen(k3);
        g.addKuchen(k4);
        g.addKuchen(k5);
        g.addKuchen(k6);
        g.addKuchen(k7);
        g.addKuchen(k8);
        g.addKuchen(k9);


        g.deleteKuchen(5);
        g.deleteKuchen(10);

        g.addKuchen(k10);

        assertNotEquals(10, k10.getFachnummer());

    }

    @Test
    void testAddKuchen_fachnummer_wird_nicht_an_belegten_faechern_vergeben(){
        Geschaeftslogik g = new Geschaeftslogik(10);

        String kremsorte = "lol";
        Hersteller h = new HerstellerImpl("lol");
        Collection<Allergen> allergene = new ArrayList<>();
        int naehrwert = 1;
        Duration haltbarkeit = Duration.ofSeconds(30);
        BigDecimal preis = new BigDecimal("0.32");

        KuchenAbstract k = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);

        g.addHersteller(h.getName());

        g.addKuchen(k);


        KuchenAbstract k1 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k2 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k3 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k4 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k5 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k6 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k7 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k8 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k9 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k10 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k11 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);

        g.addKuchen(k1);
        g.addKuchen(k2);
        g.addKuchen(k3);
        g.addKuchen(k4);
        g.addKuchen(k5);
        g.addKuchen(k6);
        g.addKuchen(k7);
        g.addKuchen(k8);
        g.addKuchen(k9);


        g.deleteKuchen(5);
        g.deleteKuchen(10);

        g.addKuchen(k10);


        assertNotEquals(6, k10.getFachnummer());


    }

    @Test
    void testAddKuchen_einfuegedatum_wird_vergeben(){
        Geschaeftslogik g = new Geschaeftslogik(10);

        String kremsorte = "lol";
        Hersteller h = new HerstellerImpl("lol");
        Collection<Allergen> allergene = new ArrayList<>();
        int naehrwert = 1;
        Duration haltbarkeit = Duration.ofSeconds(30);
        BigDecimal preis = new BigDecimal("0.32");

        KuchenAbstract k = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);

        g.addHersteller(h.getName());

        g.addKuchen(k);


        KuchenAbstract k1 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k2 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k3 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k4 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k5 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k6 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k7 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k8 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k9 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k10 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);
        KuchenAbstract k11 = new KremkuchenImpl(kremsorte,h,allergene,naehrwert,haltbarkeit,preis);

        g.addKuchen(k1);
        g.addKuchen(k2);
        g.addKuchen(k3);
        g.addKuchen(k4);
        g.addKuchen(k5);
        g.addKuchen(k6);
        g.addKuchen(k7);
        g.addKuchen(k8);
        g.addKuchen(k9);


        g.deleteKuchen(5);
        g.deleteKuchen(10);

        g.addKuchen(k10);
        g.addKuchen(k11);


        assertNotEquals(null, k11.getEinfuegeDatum());


    }

    @Test
    void testAddHersteller(){
        Geschaeftslogik g = new Geschaeftslogik(1);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> g.herstellerExists(""));
        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> g.herstellerExists(null));
        assertEquals("Herstellername darf nicht null/leer sein!", exception.getMessage());
        assertEquals("Herstellername darf nicht null/leer sein!", exception2.getMessage());


        assertFalse(g.herstellerExists("lol"));
        g.addHersteller("lol");
        assertTrue(g.herstellerExists("lol"));

        assertThrows(IllegalArgumentException.class, () -> g.addHersteller("lol"));


        assertFalse(g.herstellerExists("lolol"));
        g.addHersteller("lolol      ");
        assertTrue(g.herstellerExists("    lolol  "));





    }


    @Test
    void herstellerExists(){
        Geschaeftslogik g = new Geschaeftslogik(1);
        assertFalse(g.herstellerExists("lol"));
        g.addHersteller("lol");
        assertTrue(g.herstellerExists("lol"));


        g.addHersteller("lolol       ");
        assertTrue(g.herstellerExists("lolol"));

        Exception exception = assertThrows(IllegalArgumentException.class, () -> g.herstellerExists(""));
        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> g.herstellerExists(null));
        assertEquals("Herstellername darf nicht null/leer sein!", exception.getMessage());
        assertEquals("Herstellername darf nicht null/leer sein!", exception2.getMessage());



    }

    @Test
    void getMaxCapacity(){
        Geschaeftslogik g = new Geschaeftslogik(100);
        int maxCap = g.getMaxCapacity();
        assertEquals(100,maxCap);


    }





}

