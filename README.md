# BlueGuard

**BlueGuard** è una piattaforma Java stand-alone sviluppata per il coordinamento delle emergenze ambientali legate all'inquinamento delle risorse idriche (oceani, mari, fiumi e laghi). Il sistema funge da centrale operativa centralizzata: riceve segnalazioni, calcola oggettivamente l'indice di rischio di ogni evento e gestisce l'assegnazione automatica dei mezzi di bonifica più idonei fino alla rendicontazione finale nello storico.

---

## Funzionalità principali

* **Autenticazione Operatore:** accesso protetto tramite username e password verificati tra gli operatori autorizzati della centrale operativa.
* **Acquisizione e Catalogazione Eventi:** registrazione di segnalazioni di inquinamento con coordinate geografiche, data di rilevamento, estensione dell'area colpita ($km^2$), zona marina interessata e tipologia di agente inquinante (*Liquidi Chimici*, *Macro-rifiuti* o *Micro-rifiuti*), associando automaticamente i parametri di tossicità e dispersione.
* **Analisi del Rischio e Coda di Priorità:** calcolo automatico dell'Indice di Rischio (IR) incrociando pericolosità dell'inquinante, superficie colpita e criticità della zona (es. Zone Acquatiche Protette), mantenendo le emergenze ordinate per priorità decrescente.
* **Gestione Flotta e Assegnazione Automatica:** monitoraggio in tempo reale dello stato operativo (Libero / Occupato) e dell'autonomia residua, con controllo automatico di compatibilità tecnica e stima di tempi/consumi prima di assegnare la missione al mezzo ottimale.
* **Gestione Ricariche e Rifornimenti:** ripristino manuale dell'autonomia al 100% per i mezzi disponibili, con segnalazioni visive automatiche quando si scende sotto la soglia di sicurezza (4h per i Droni Acquatici, 40h per i Battelli Ecologici, 60h per le Navi Skimmer).
* **Simulazione Missioni e Storico:** tracciamento automatico dello svolgimento e della chiusura della missione (proporzionale alla durata stimata), aggiornamento della posizione del mezzo, riduzione dell'autonomia e salvataggio dell'intervento nello storico cronologico (`dd/MM/yyyy`).

---

## Tipologie di mezzi

La flotta gestita dal sistema comprende tre categorie ispirate a unità reali:
* **Drone Acquatico** *(ispirato a Jellyfishbot, IADYS)*: alimentato a batteria, dotato di filtrazione per **micro-rifiuti** (microplastiche e microfibre).
* **Battello Ecologico** *(ispirato a Pelikan, Garbage)*: unità polivalente a carburante per la raccolta di **macro-rifiuti** solidi e la dissoluzione di **liquidi chimici**.
* **Nave Skimmer** *(ispirata alle unità Lamor)*: unità navale ad alta capacità a carburante per sversamenti estesi di **liquidi chimici** e idrocarburi.

---

## Architettura e tecnologie

* **Linguaggio:** Java (OOP)
* **Ambiente di sviluppo:** Eclipse IDE
* **Pattern architetturali:** MVC (separazione tra Model, View e Controller) e pattern **DAO** (*Data Access Object*) per astrarre la persistenza dei dati.
* **Dati iniziali:** nella versione attuale viene utilizzata un'implementazione in-memory (`CentraleDAOInMemory`) con **3 centrali operative, 45 mezzi e 90 eventi**, predisposta per una futura integrazione con database SQLite tramite JDBC.

---

## Documentazione

Tutta la documentazione di analisi e progettazione è consultabile nella cartella [`docs/`](docs/):
* [Documento di Visione](docs/DocumentoVisione.pdf)
* [Documento dei Requisiti](docs/DocumentoRequisiti.pdf)
* [Documento dei Casi d'Uso](docs/DocumentoCasiD'Uso.pdf)

---

## Avvio del progetto

1. Clona la repository o scarica il progetto.
2. Importa la cartella in **Eclipse IDE** (`File → Import → Existing Projects into Workspace`).
3. Esegui la classe principale contenente il metodo `main` presente all'interno della cartella `src/`.

---

## Autore

* **Alessandro Amaddeo**
