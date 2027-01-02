# BlueGuard

<p align="center">
  <img src="docs/BlueGuardLogo.jpeg" alt="BlueGuard Logo" width="200">
</p>

**BlueGuard** è un applicativo Java stand-alone per il coordinamento delle emergenze ambientali legate all'inquinamento delle risorse idriche (oceani, mari, fiumi e laghi). Permette di catalogare le segnalazioni, calcolare oggettivamente la priorità di intervento e assegnare automaticamente i mezzi di bonifica più idonei fino alla registrazione dello storico.

---

## Funzionalità Principali

1. **Autenticazione Operatore**
   * Accesso protetto tramite username e password alla centrale operativa.
2. **Gestione Eventi e Priorità**
   * Registrazione di segnalazioni (coordinate, data, area in km², zona marina e tipologia di inquinante).
   * Calcolo automatico dell'Indice di Rischio (IR) e coda dinamica ordinata per urgenza decrescente.
3. **Gestione Flotta**
   * Monitoraggio in tempo reale di stato (Libero/Occupato) e autonomia residua dei mezzi.
   * Ricarica/rifornimento al 100% con allerte visive sotto la soglia di sicurezza.
4. **Coordinamento Missioni**
   * Assegnazione automatica del mezzo compatibile e con autonomia sufficiente.
   * Simulazione della missione e chiusura automatica con aggiornamento coordinate e consumi.
5. **Storico e Bilancio**
   * Consultazione cronologica degli interventi conclusi (`dd/MM/yyyy`).

---

## Mezzi di Bonifica

* **Drone Acquatico** *(batteria)* — Filtrazione **micro-rifiuti** (microplastiche e microfibre).
* **Battello Ecologico** *(carburante)* — Raccolta **macro-rifiuti** e dissoluzione **liquidi chimici**.
* **Nave Skimmer** *(carburante)* — Intervento su sversamenti estesi di **liquidi chimici** e idrocarburi.

---

## Tecnologie Implementate

![Java](https://img.shields.io/badge/Backend-Java-007396?style=for-the-badge&logo=openjdk&logoColor=white)
![Eclipse](https://img.shields.io/badge/IDE-Eclipse-2C2255?style=for-the-badge&logo=eclipseide&logoColor=white)
![Pattern](https://img.shields.io/badge/Architettura-MVC%20%2B%20DAO-4CAF50?style=for-the-badge)

* **Java (OOP):** Logica di dominio, calcolo del rischio e gestione della flotta.
* **Eclipse IDE:** Ambiente di sviluppo utilizzato per il progetto.
* **MVC & DAO:** Separazione tra interfaccia, logica e accesso ai dati (`CentraleDAOInMemory`, predisposto per futura integrazione SQLite/JDBC).

---

## Requisiti e Avvio

1. **Requisiti:**
   * Java Development Kit (JDK)
   * Eclipse IDE
2. **Clonare la repository:**
   ```bash
   git clone https://github.com/alessandroamaddeo01/BlueGuard.git
   ```
3. **Importare in Eclipse:**
   * Aprire Eclipse → `File → Import → Existing Projects into Workspace` e selezionare la cartella `BlueGuard`.
4. **Avviare l'applicazione:**
   * Eseguire la classe principale contenente il metodo `main` dentro `src/`.

---

## Guida Rapida (Dati di Prova)

All'avvio, il sistema carica automaticamente **3 centrali operative, 45 mezzi e 90 eventi** tramite `CentraleDAOInMemory`.
Nella schermata iniziale è presente un menù a tendina: in base alla centrale selezionata possono effettuare l'accesso solo gli operatori registrati per quella sede. Attualmente sono presenti 6 operatori distribuiti nelle 3 centrali operative.

| Centrale | Username | Password |
| :--- | :--- | :--- |
| `CENTRALE-01` | `Alessandro` | `pass0` |
| `CENTRALE-01` | `Laura` | `pass1` |
| `CENTRALE-02` | `Sofia` | `pass2` |
| `CENTRALE-02` | `Sara` | `pass3` |
| `CENTRALE-03` | `Maria` | `pass4` |
| `CENTRALE-03` | `Luigi` | `pass5` |

---

## Documentazione

* [Documento di Visione](docs/DocumentoVisione.pdf)
* [Documento dei Requisiti](docs/DocumentoRequisiti.pdf)
* [Documento dei Casi d'Uso](docs/DocumentoCasiD'Uso.pdf)
* [Diagramma delle Classi (Model)](docs/DiagrammaClassiModel.png)
* [Architettura MVC + DAO](docs/ArchitetturaMVC_DAO.png)
---

## Autore

* **Alessandro Amaddeo**
