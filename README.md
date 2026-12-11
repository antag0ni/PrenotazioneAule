<div align="center">
  <img src="src/main/resources/it/unisa/diem/ingsoft/prenotazioneaule/images/icon.png" alt="Icona PrenotazioneAule" width="120">

  # PrenotazioneAule
  **Applicazione desktop JavaFX per la gestione delle aule e delle prenotazioni universitarie**

  Progetto del corso di Ingegneria del Software · Ingegneria Informatica · Università degli Studi di Salerno
</div>

<p align="center">
  <img src="src/main/resources/it/unisa/diem/ingsoft/prenotazioneaule/images/screenshot.png" alt="Screenshot dell'applicazione" width="900">
</p>

## Panoramica

PrenotazioneAule è un’applicazione desktop pensata per supportare la gestione delle risorse e delle attività di un dipartimento universitario. Il progetto comprende viste per gestire aule e docenti e una sezione dedicata alle prenotazioni.

## Funzionalità
 
### Aule
- Inserimento, modifica e cancellazione (consentita solo se l'aula non ha prenotazioni associate)
- Elenco e ricerca per nome, codice univoco o capienza minima
- Ricerca delle **aule disponibili** in una data e fascia oraria
 
### Docenti
- Inserimento, modifica e cancellazione (consentita solo se il docente non ha prenotazioni associate)
- Elenco ordinato per cognome e nome
- Ricerca per nome, cognome o e-mail istituzionale (che funge da identificativo univoco)
 
### Prenotazioni
- Inserimento di prenotazioni **singole** o **ricorrenti settimanali**
- Visualizzazione ordinata per data e ora, con filtri per aula e/o docente
- Modifica di una singola occorrenza
- Cancellazione di una singola occorrenza oppure di tutte le occorrenze future di una serie
- Controllo automatico dei conflitti su aula e docente
 
### Persistenza e affidabilità
- L'archivio (aule, docenti, prenotazioni) viene salvato su file dopo ogni operazione confermata e ripristinato all'avvio
- Se il salvataggio fallisce, l'operazione non viene presentata come confermata e l'archivio resta invariato
- Se il file non è leggibile o contiene dati non validi, l'errore viene segnalato e il file non viene sostituito con un archivio vuoto
 
## Architettura
 
Il progetto è organizzato nei seguenti package (`it.unisa.diem.ingsoft.prenotazioneaule`):
 
| Package | Responsabilità |
|---|---|
| `model` | Entità e logica di dominio  |
| `controller` | Controller della GUI  |
| `persistence` | Salvataggio e ripristino dell'archivio su file |
| `exceptions` | Eccezioni di dominio |
 
La classe `GestioneElenchi` funge da aggregato che raccoglie gli elenchi di aule, docenti e prenotazioni e coordina i controlli di consistenza tra di essi.

## Tecnologie

- Java
- JavaFX e FXML
- Maven
- JUnit 5

## Documentazione
 
Le classi sono documentate con **Doxygen**. Per generare la documentazione HTML:
 
```bash
doxygen Doxyfile
```
 
L'output viene creato nella cartella `docs/doxygen/html`.

 ## Requisiti

- JDK 11 o superiore (consigliato JDK 17 o 21)
- Apache Maven 3.8 o superiore

Verificare l'installazione con:

```bash
java -version
mvn -version
```

## Compilazione

Dalla directory principale del progetto eseguire:

```bash
mvn clean package
```

Per saltare l'esecuzione dei test:

```bash
mvn clean package -DskipTests
```

Il file JAR verrà generato nella directory:

```
target/
```

## Avvio dell'applicazione

Poiché il progetto utilizza **JavaFX**, l'applicazione va avviata tramite il plugin Maven:

```bash
mvn javafx:run
```

> **Nota:** il comando `java -jar target/PrenotazioneAule-<versione>.jar` non funziona perché il JAR non contiene le librerie JavaFX necessarie all'esecuzione.
 
## Team
 
**GRUPPO 27**

Gionatan Conti • Vincenzo Barra • Christian Guadagno • Andrea Ferrandino
 
## Contesto accademico
 
Progetto sviluppato per il corso di *Ingegneria del Software* (DIEM – Università di Salerno), con le fasi di Requirements Engineering, Design, Implementazione e Testing.
