/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.ingsoft.prenotazioneaule.controller;

import it.unisa.diem.ingsoft.prenotazioneaule.model.Aula;
import it.unisa.diem.ingsoft.prenotazioneaule.model.GestoreElenchi;
import java.net.URL;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 * @author Gionatan
 */
public class VistaDisponibilitaController implements Initializable {

    @FXML
    private DatePicker data;
    @FXML
    private TextField oraInizio;
    @FXML
    private TextField oraFine;
    @FXML
    private TextField capienzaMinima;
    @FXML
    private Label conteggio;

    @FXML
    private Button cercaBtn;
    @FXML
    private Button annullaBtn;
    @FXML
    private Button chiudi;

    @FXML
    private TableView<Aula> tabella;

    /**
     * @brief Lista osservabile collegata alla tabella delle aule.
     */
    private ObservableList<Aula> elencoAuleOsservabile = FXCollections.observableArrayList();
    @FXML
    private TableColumn<Aula, String> codiceClm;
    /**
     * @brief Colonna del nome dell'aula.
     */
    @FXML
    private TableColumn<Aula, String> nomeClm;
    /**
     * @brief Colonna dell'edificio dell'aula.
     */
    @FXML
    private TableColumn<Aula, String> edificioClm;
    /**
     * @brief Colonna del piano dell'aula.
     */
    @FXML
    private TableColumn<Aula, Integer> pianoClm;
    /**
     * @brief Colonna della capienza dell'aula.
     */
    @FXML
    private TableColumn<Aula, Integer> capienzaClm;

    /**
     * @brief Gestore degli elenchi a cui sono delegate le operazioni di
     * dominio.
     */
    private GestoreElenchi gestore;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        tabella.setItems(elencoAuleOsservabile);
    }

    /**
     * @brief Sostituisce il contenuto della tabella.
     *
     * @param[in] aule Aule da visualizzare nella tabella.
     */
    private void aggiornaTabella(List<Aula> aule) {
        elencoAuleOsservabile.setAll(aule);
        conteggio.setText("Aule visualizzate: " + aule.size());
    }

    public void setGestore(GestoreElenchi gestore) {
        this.gestore = gestore;
        aggiornaTabella(gestore.elencoAule.getAule());
    }

    private void clearFields() {
        data.setValue(null);
        oraInizio.clear();
        oraFine.clear();
        capienzaMinima.clear();
    }

    /**
     * @brief Mostra una finestra di dialogo di errore.
     *
     * @param[in] messaggio Testo dell'errore da mostrare.
     */
    private void mostraErrore(String messaggio) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(null);
        alert.setContentText(messaggio);
        alert.showAndWait();
    }

    @FXML
    private void cerca(ActionEvent event) {
        if (gestore == null) {
            return;
        }

        String testoCapienza = capienzaMinima.getText().trim();
        Integer cap = null;

        if (!testoCapienza.isEmpty()) {
            try {
                cap = Integer.valueOf(testoCapienza);
            } catch (NumberFormatException ex) {
                mostraErrore("La capienza minima deve essere un numero intero.");
                capienzaMinima.requestFocus();
                return;
            }

            if (cap <= 0) {
                mostraErrore("La capienza minima deve essere maggiore di zero.");
                capienzaMinima.requestFocus();
                return;
            }
        }

        if (data.getValue() == null) {
            mostraErrore("Seleziona una data.");
            return;
        }

        DateTimeFormatter formatoOra = DateTimeFormatter.ofPattern("HH:mm");
        LocalTime inizio;
        LocalTime fine;

        try {
            inizio = LocalTime.parse(oraInizio.getText().trim(), formatoOra);
        } catch (DateTimeParseException ex) {
            mostraErrore("Inserisci un'ora di inizio valida (es. 09:00).");
            oraInizio.requestFocus();
            return;
        }

        try {
            fine = LocalTime.parse(oraFine.getText().trim(), formatoOra);
        } catch (DateTimeParseException ex) {
            mostraErrore("Inserisci un'ora di fine valida (es. 11:00).");
            oraFine.requestFocus();
            return;
        }

        if (!fine.isAfter(inizio)) {
            mostraErrore("L'ora di fine deve essere successiva all'ora di inizio.");
            oraFine.requestFocus();
            return;
        }

        List<Aula> risultati = gestore.cercaAuleDisponibili(data.getValue(), inizio, fine, cap);

        this.aggiornaTabella(risultati);
        conteggio.setText("Aule disponibili: " + risultati.size());
    }

    @FXML
    private void annulla(ActionEvent event) {
        this.clearFields();
        if (gestore != null) {
            this.aggiornaTabella(gestore.elencoAule.getAule());
        }
    }

    @FXML
    private void chiudi(ActionEvent event) {
        javafx.stage.Stage stage = (javafx.stage.Stage) chiudi.getScene().getWindow();
        stage.close();
    }

}
