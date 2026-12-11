package it.unisa.diem.ingsoft.prenotazioneaule.controller;

import it.unisa.diem.ingsoft.prenotazioneaule.model.ElencoAule;
import it.unisa.diem.ingsoft.prenotazioneaule.model.ElencoDocenti;
import it.unisa.diem.ingsoft.prenotazioneaule.model.ElencoPrenotazioni;
import it.unisa.diem.ingsoft.prenotazioneaule.model.GestoreElenchi;
import it.unisa.diem.ingsoft.prenotazioneaule.persistence.GestoreFile;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Tab;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

/**
 * @brief Controller della finestra principale.
 *
 * Carica gli elenchi di aule, docenti e prenotazioni dai file di archivio, crea
 * il GestoreElenchi e lo passa ai controller delle viste. Gestisce inoltre il
 * salvataggio dell'archivio e la chiusura dell'applicazione.
 *
 * @author Gionatan
 */
public class PrenotazioneAuleController implements Initializable {

    /**
     * @brief Cartella che contiene i file dell'archivio.
     */
    private static final Path DIR_DATI = Paths.get(System.getProperty("user.home"), "PrenotazioneAule", "data");
    /**
     * @brief Percorso del file di archivio delle aule.
     */
    private static final String FILE_AULE = DIR_DATI.resolve("aule.dat").toString();
    /**
     * @brief Percorso del file di archivio dei docenti.
     */
    private static final String FILE_DOCENTI = DIR_DATI.resolve("docenti.dat").toString();
    /**
     * @brief Percorso del file di archivio delle prenotazioni.
     */
    private static final String FILE_PRENOTAZIONI = DIR_DATI.resolve("prenotazioni.dat").toString();

    /**
     * @brief Voce di menu per salvare l'archivio.
     */
    @FXML
    private MenuItem salvaArchivio;
    /**
     * @brief Voce di menu per chiudere l'applicazione.
     */
    @FXML
    private MenuItem esci;
    /**
     * @brief Scheda della vista delle aule.
     */
    @FXML
    private Tab schedaAule;
    /**
     * @brief Scheda della vista dei docenti.
     */
    @FXML
    private Tab schedaDocenti;
    /**
     * @brief Scheda della vista delle prenotazioni.
     */
    @FXML
    private Tab schedaPrenotazioni;

    /**
     * @brief Controller della vista delle aule, incluso dall'FXML.
     */
    @FXML
    private VistaAuleController auleController;
    /**
     * @brief Controller della vista dei docenti, incluso dall'FXML.
     */
    @FXML
    private VistaDocentiController docentiController;
    /**
     * @brief Controller della vista delle prenotazioni, incluso dall'FXML.
     */
    @FXML
    private VistaPrenotazioniController prenotazioniController;

    /**
     * @brief Gestore degli elenchi condiviso con i controller delle viste.
     */
    private GestoreElenchi gestoreElenchi;

    /**
     * @brief Elenco delle aule caricato dall'archivio.
     */
    private ElencoAule aule = new ElencoAule();
    /**
     * @brief Elenco dei docenti caricato dall'archivio.
     */
    private ElencoDocenti docenti = new ElencoDocenti();
    /**
     * @brief Elenco delle prenotazioni caricato dall'archivio.
     */
    private ElencoPrenotazioni prenotazioni = new ElencoPrenotazioni();

    /**
     * @brief Inizializza il controller.
     *
     * Crea la cartella dati se non esiste (se la creazione fallisce registra
     * l'errore nel log e lo mostra a schermo), carica gli elenchi dai file di
     * archivio (vuoti se il file non esiste), crea il GestoreElenchi e lo passa
     * ai controller delle viste aule, docenti e prenotazioni.
     *
     * @param[in] url URL usato per risolvere i percorsi relativi dell'oggetto
     * radice, oppure null.
     * @param[in] rb Risorse per la localizzazione, oppure null.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        try {
            Files.createDirectories(DIR_DATI);
        } catch (IOException ex) {
            Logger.getLogger(PrenotazioneAuleController.class.getName()).log(Level.SEVERE, null, ex);
            mostraErrore("Impossibile creare la cartella dei dati: " + ex.getMessage());
        }

        aule = caricaAule();
        docenti = caricaDocenti();
        prenotazioni = caricaPrenotazioni();

        gestoreElenchi = new GestoreElenchi(aule, docenti, prenotazioni);

        auleController.setGestore(gestoreElenchi);
        docentiController.setGestore(gestoreElenchi);
        prenotazioniController.setGestore(gestoreElenchi);

        schedaPrenotazioni.setOnSelectionChanged(e -> {
            if (schedaPrenotazioni.isSelected()) {
                prenotazioniController.aggiorna();
            }
        });
    }

    /**
     * @brief Carica l'elenco delle aule dall'archivio.
     *
     * Se il file non esiste (primo avvio) restituisce un elenco vuoto senza
     * segnalare errori. Se il file è illeggibile o corrotto registra l'errore
     * nel log, lo mostra a schermo e restituisce un elenco vuoto.
     *
     * @return L'elenco delle aule letto dal file, oppure un elenco vuoto.
     */
    private ElencoAule caricaAule() {
        try {
            return GestoreFile.leggiAule(FILE_AULE);
        } catch (FileNotFoundException ex) {
            return new ElencoAule(); // primo avvio: nessun errore da mostrare
        } catch (IOException ex) {
            Logger.getLogger(PrenotazioneAuleController.class.getName()).log(Level.SEVERE, null, ex);
            mostraErrore("Impossibile leggere l'archivio delle aule: " + ex.getMessage());
            return new ElencoAule();
        }
    }

    /**
     * @brief Carica l'elenco dei docenti dall'archivio.
     *
     * Se il file non esiste (primo avvio) restituisce un elenco vuoto senza
     * segnalare errori. Se il file è illeggibile o corrotto registra l'errore
     * nel log, lo mostra a schermo e restituisce un elenco vuoto.
     *
     * @return L'elenco dei docenti letto dal file, oppure un elenco vuoto.
     */
    private ElencoDocenti caricaDocenti() {
        try {
            return GestoreFile.leggiDocenti(FILE_DOCENTI);
        } catch (FileNotFoundException ex) {
            return new ElencoDocenti();
        } catch (IOException ex) {
            Logger.getLogger(PrenotazioneAuleController.class.getName()).log(Level.SEVERE, null, ex);
            mostraErrore("Impossibile leggere l'archivio dei docenti: " + ex.getMessage());
            return new ElencoDocenti();
        }
    }

    /**
     * @brief Carica l'elenco delle prenotazioni dall'archivio.
     *
     * Se il file non esiste (primo avvio) restituisce un elenco vuoto senza
     * segnalare errori. Se il file è illeggibile o corrotto registra l'errore
     * nel log, lo mostra a schermo e restituisce un elenco vuoto.
     *
     * @return L'elenco delle prenotazioni letto dal file, oppure un elenco
     * vuoto.
     */
    private ElencoPrenotazioni caricaPrenotazioni() {
        try {
            return GestoreFile.leggiPrenotazioni(FILE_PRENOTAZIONI);
        } catch (FileNotFoundException ex) {
            return new ElencoPrenotazioni();
        } catch (IOException ex) {
            Logger.getLogger(PrenotazioneAuleController.class.getName()).log(Level.SEVERE, null, ex);
            mostraErrore("Impossibile leggere l'archivio delle prenotazioni: " + ex.getMessage());
            return new ElencoPrenotazioni();
        }
    }

    /**
     * @brief Salva gli elenchi dell'archivio su file.
     *
     * Scrive gli elenchi di aule, docenti e prenotazioni nei rispettivi file
     * presenti nella cartella dati. Eventuali errori di scrittura vengono
     * propagati al chiamante.
     *
     * @throws IOException Se si verifica un errore durante il salvataggio di
     * uno o più file dell'archivio.
     */
    public void salvaArchivio() throws IOException {
        GestoreFile.salvaAule(aule, FILE_AULE);
        GestoreFile.salvaDocenti(docenti, FILE_DOCENTI);
        GestoreFile.salvaPrenotazioni(prenotazioni, FILE_PRENOTAZIONI);
    }

    /**
     * @brief Salva l'archivio su file.
     *
     * Scrive gli elenchi di aule, docenti e prenotazioni nei rispettivi file
     * della cartella dati. In caso di errore di scrittura registra l'errore nel
     * log e lo mostra a schermo.
     *
     * @param[in] event Evento generato dalla voce di menu.
     */
    @FXML
    private void onSalva(ActionEvent event) {
        try {
            this.salvaArchivio();
            mostraConferma("Archivio salvato correttamente.");
        } catch (IOException ex) {
            Logger.getLogger(PrenotazioneAuleController.class.getName()).log(Level.SEVERE, null, ex);
            mostraErrore("Impossibile salvare l'archivio: " + ex.getMessage());
        }
    }

    /**
     * @brief Chiude l'applicazione.
     *
     * @param[in] event Evento generato dalla voce di menu.
     */
    @FXML
    private void onEsci(ActionEvent event) {
        Stage stage = (Stage) schedaAule.getTabPane().getScene().getWindow();
        stage.fireEvent(new WindowEvent(stage, WindowEvent.WINDOW_CLOSE_REQUEST));
    }

    /**
     * @brief Mostra a schermo una finestra di errore.
     *
     * La finestra viene mostrata con Platform.runLater, quindi è sicuro
     * chiamare il metodo anche durante l'inizializzazione del controller.
     *
     * @param[in] messaggio Testo da mostrare all'utente.
     */
    private void mostraErrore(String messaggio) {
        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText(null);
            alert.setContentText(messaggio);
            alert.showAndWait();
        });
    }

    /**
     * @brief Mostra a schermo una finestra di conferma.
     *
     * @param[in] messaggio Testo da mostrare all'utente.
     */
    private void mostraConferma(String messaggio) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText(messaggio);
        alert.showAndWait();
    }

    /**
     * @brief Svuota l'archivio corrente.
     *
     * Crea nuovi elenchi vuoti di aule, docenti e prenotazioni, inizializza un
     * nuovo GestoreElenchi con tali elenchi e lo assegna ai controller delle
     * viste. I dati precedentemente caricati rimangono in memoria solo fino al
     * successivo salvataggio o alla chiusura dell'applicazione.
     *
     * @param[in] event Evento generato dalla voce di menu.
     */
    @FXML
    private void svuota(ActionEvent event) {
        aule = new ElencoAule();
        docenti = new ElencoDocenti();
        prenotazioni = new ElencoPrenotazioni();

        gestoreElenchi = new GestoreElenchi(aule, docenti, prenotazioni);

        auleController.setGestore(gestoreElenchi);
        docentiController.setGestore(gestoreElenchi);
        prenotazioniController.setGestore(gestoreElenchi);
    }

}
