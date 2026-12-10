package it.unisa.diem.ingsoft.prenotazioneaule.controller;

import it.unisa.diem.ingsoft.prenotazioneaule.model.ElencoAule;
import it.unisa.diem.ingsoft.prenotazioneaule.model.ElencoDocenti;
import it.unisa.diem.ingsoft.prenotazioneaule.model.ElencoPrenotazioni;
import it.unisa.diem.ingsoft.prenotazioneaule.model.GestoreElenchi;
import it.unisa.diem.ingsoft.prenotazioneaule.persistence.GestoreFile;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Tab;

/**
 * FXML Controller class
 *
 * @author Gionatan
 */
public class PrenotazioneAuleController implements Initializable {

    @FXML
    private MenuItem salvaArchivio;
    @FXML
    private MenuItem esci;
    @FXML
    private Tab schedaAule;
    @FXML
    private Tab schedaDocenti;
    @FXML
    private Tab schedaPrenotazioni;
    
    /** @brief Controller della vista delle aule, incluso dall'FXML. */
    @FXML
    private VistaAuleController auleController;
    /** @brief Controller della vista dei docenti, incluso dall'FXML. */
    @FXML
    private VistaDocentiController docentiController;
    /** @brief Controller della vista delle prenotazioni, incluso dall'FXML. */
    @FXML
    private VistaPrenotazioniController prenotazioniController;

    /** @brief Gestore degli elenchi condiviso con i controller delle viste. */
    private GestoreElenchi gestoreElenchi;
    /** @brief Gestore della persistenza su file. */
    private GestoreFile gestoreFile;
    
    /**
     * @brief Inizializza il controller.
     *
     * Crea gli elenchi (per ora vuoti) e il GestoreElenchi, poi lo passa ai
     * controller delle viste aule e docenti.
     *
     * @param[in] url URL usato per risolvere i percorsi relativi dell'oggetto
     * radice, oppure null.
     * @param[in] rb Risorse per la localizzazione, oppure null.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // DA MODIFICARE CON GESTORE FILE
        ElencoAule aule = new ElencoAule();
        ElencoDocenti docenti = new ElencoDocenti();
        ElencoPrenotazioni prenotazioni = new ElencoPrenotazioni();
        
        gestoreElenchi = new GestoreElenchi(aule, docenti, prenotazioni);
        
        auleController.setGestore(gestoreElenchi);
        docentiController.setGestore(gestoreElenchi);
        prenotazioniController.setGestore(gestoreElenchi);
    }    

    /**
     * @brief Salva l'archivio su file.
     *
     * @param[in] event Evento generato dalla voce di menu.
     */
    @FXML
    private void onSalva(ActionEvent event) {
        // TO-DO CON GESTORE FILE
    }

    /**
     * @brief Chiude l'applicazione.
     *
     * @param[in] event Evento generato dalla voce di menu.
     */
    @FXML
    private void onEsci(ActionEvent event) {
        Platform.exit();
    } 
}
