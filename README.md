# Verkaufsautomaten

Eine mehrschichtige, nebenläufige und getestete Java-Anwendung zur Verwaltung eines Verkaufsautomaten (Automat) mit begrenzter Kapazität für Kuchen und deren Hersteller\*innen.

## Funktionsübersicht

* **Geschäftslogik (GL):** Thread-sichere Verwaltung von Hersteller\*innen und Kuchen (`Kremkuchen`, `Obstkuchen`, `Obsttorte`), Fachnummernvergabe, Kapazitätsprüfung, Allergen-Tracking (Gluten, Erdnuss, Haselnuss, Sesamsamen) sowie Inspektionen und Haltbarkeitsberechnung.
* **Event-basierte CLI:** Zustandsbasierte Konsolenoberfläche mit Beobachtern (Observer Pattern) für Kapazitätswarnungen (> 90 %) und Allergenänderungen. Inklusive einer alternativ konfigurierten CLI-Variante.
* **JavaFX GUI:** Skalierbare grafische Oberfläche mit Live-Aktualisierung, Sortierfunktionen (Fachnummer, Hersteller\*in, Inspektionsdatum, Rest-Haltbarkeit), Drag & Drop zum Fächertausch und nicht-sperrendem Einfügen.
* **Persistenz (I/O):** Speichern und Laden des Systemzustands mittels Java Object Serialization (`JOS`) oder JavaBeans Persistence (`JBP`).
* **Netzwerkmodus (Net):** Client-Server-Architektur über `TCP` oder `UDP` (inkl. Paketverlust- und Reihenfolgebehandlung bei UDP) für den gleichzeitigen Zugriff mehrerer CLI-Clients.
* **Simulationen:** Drei nebenläufige Simulationsszenarien zum Testen der Thread-Sicherheit unter Last.

---

## Projektstruktur

Das Projekt ist modular aufgebaut und basiert auf dem vorgegebenen `contract`-Modul (`belegProg3`):

```text
├── contract/          # Vorgegebene Interfaces für Kuchen, Verkaufsobjekte, Allergene etc.
├── gl/                # Geschäftslogik (Domain-Modelle, Automatenverwaltung, Thread-Synchronisation)
├── cli/               # Konsolen-UI, Event-System, Beobachter & alternative Konfiguration
├── gui/               # JavaFX-Anwendung
├── io/                # Persistenz-Layer (JOS / JBP)
├── net/               # TCP/UDP Server und Netzwerk-Clients
├── simulation/        # Nebenläufige Simulationsprogramme (Simulation 1–3)
└── Checklist.*.md     # Abgabe-Checklisten im Projekt-Root
```

---

## Ausführung & Startparameter

### 1. CLI (Lokal & Netzwerk-Client)
Startet die Konsolenanwendung. Über Kommandozeilenargumente werden Kapazität oder Netzwerkprotokoll festgelegt:

* **Lokal mit Kapazität:** `java ... <Kapazität>` (z. B. `java ... 20`)
* **Als Netzwerk-Client:** `java ... <TCP|UDP>` (Server muss bereits laufen)

#### Befehlsübersicht (CLI)
Wechsel der Modi:
* `:c` – Einfügemodus
* `:r` – Anzeigemodus
* `:u` – Änderungsmodus
* `:d` – Löschmodus
* `:p` – Persistenzmodus
* `:x` – Anwendung beenden

Aktionen je Modus:
* **Einfügemodus (`:c`):**
  * `[Hersteller]` – Legt eine neue Hersteller\*in an.
  * `[Kuchensorte] [Hersteller] [Preis] [Nährwert] [Haltbarkeit] [Allergene|,] [[Obstsorte]] [[Kremsorte]]` – Fügt einen Kuchen ein (fehlende optionale Werte erhalten Defaults).
    * *Beispiel 1:* `Kremkuchen Alice 4,50 386 36 Gluten,Erdnuss Butter`
    * *Beispiel 2:* `Obsttorte Bob 7,50 632 24 Gluten Apfel Sahne`
* **Anzeigemodus (`:r`):**
  * `hersteller` – Listet alle Hersteller\*innen inkl. Kuchenanzahl auf.
  * `kuchen [[Kuchensorte]]` – Zeigt alle (oder nach Sorte gefilterte) Kuchen mit Fachnummer, Inspektionsdatum und Rest-Haltbarkeit in Sekunden an.
  * `allergene [i|e]` – Zeigt enthaltene (`i`) oder nicht enthaltene (`e`) Allergene im Automaten an.
* **Änderungsmodus (`:u`):**
  * `[Fachnummer]` – Setzt das Inspektionsdatum des Kuchens auf den aktuellen Zeitpunkt.
* **Löschmodus (`:d`):**
  * `[Hersteller]` – Löscht die Hersteller\*in.
  * `[Fachnummer]` – Entfernt den Kuchen aus dem entsprechenden Fach.
* **Persistenzmodus (`:p`):**
  * `save [JOS|JBP]` – Speichert den Zustand im Ausführungsverzeichnis.
  * `load [JOS|JBP]` – Lädt den Zustand aus dem Ausführungsverzeichnis.

#### Alternativ konfiguriertes CLI
Über die alternative `main`-Methode wird das CLI mit eingeschränkter Konfiguration (ohne Code-Duplizierung, nur über Listener-Konfiguration) gestartet:
* **Deaktivierte Funktionen:** *[Hier dokumentieren, z. B. Löschen von Hersteller\*innen und Auflisten der Allergene]*
* **Aktive Beobachter:** *[Hier dokumentieren, z. B. nur Kapazitäts-Beobachter aktiv]*

---

### 2. Netzwerk-Server
Startet den Server für die gemeinsame Nutzung der Geschäftslogik durch mehrere CLI-Clients:
* **Aufruf:** `java ... <TCP|UDP> <Kapazität>`

---

### 3. JavaFX GUI
Startet die grafische Benutzeroberfläche:
* **Aufruf:** `java ... <Kapazität>`
* **Bedienung:** Tabellen lassen sich per Spaltenklick sortieren. Fachnummern können per **Drag & Drop** innerhalb der Tabelle getauscht werden.

---

### 4. Simulationen
Alle Simulationen akzeptieren `0` als gültige Kapazität und laufen ohne künstliche Verzögerungen (`Thread.sleep` deaktiviert):

* **Simulation 1:** 1 Produzent und 1 Konsument arbeiten kontinuierlich ohne `wait`/`notify`.
  * *Aufruf:* `java ... <Kapazität>`
* **Simulation 2:** *n* Produzenten und *n* Konsumenten; Zustandsänderungen werden über einen Beobachter ausgegeben.
  * *Aufruf:* `java ... <Kapazität> <Anzahl_n>`
* **Simulation 3:** *n* Produzenten, *n* Konsumenten (löschen ältestes Inspektionsdatum) und *n* Inspektoren, synchronisiert via `wait`/`notify` (bzw. `await`/`signal`). Ein einzelner Monitor-Thread gibt periodisch den Gesamtzustand aus.
  * *Aufruf:* `java ... <Kapazität> <Anzahl_n> <Intervall_ms>`

---

## Qualitätssicherung & Konventionen

* **Unit-Tests:** Deterministisch, schnell, isoliert (kein I/O, kein Netzwerk, keine Threads/Sleeps) und mit genau einer falsifizierbaren Zusicherung pro Testfall.
* **Quellenkennzeichnung:** Übernommener Code (ab 3 zusammenhängenden Anweisungen) ist im Quellcode durch `// QUELLE: <Quelle>` und `// QUELLE ENDE` markiert. Unit-Tests wurden vollständig ohne KI-Unterstützung erstellt.