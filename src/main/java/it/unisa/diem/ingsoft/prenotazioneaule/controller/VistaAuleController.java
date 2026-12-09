/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.ingsoft.prenotazioneaule.controller;

import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoDuplicatoException;
import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoNonTrovatoException;
import it.unisa.diem.ingsoft.prenotazioneaule.model.Aula;
import it.unisa.diem.ingsoft.prenotazioneaule.model.GestoreElenchi;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.util.StringConverter;

/**
 * FXML Controller class
 *
 * @author Gionatan
 */
public class VistaAuleController implements Initializable {

    @FXML
    private TextField cercaNome;
    @FXML
    private TextField cercaCodice;
    @FXML
    private TextField minimo;
    @FXML
    private TextField codice;
    @FXML
    private TextField nome;
    @FXML
    private TextField edificio;
    @FXML
    private TextField piano;
    @FXML
    private TextField capienza;
    @FXML
    private Button cercaBtn;
    @FXML
    private Button mostraTutteBtn;
    @FXML
    private Button aggiungiBtn;
    @FXML
    private Button annullaBtn;
    @FXML
    private Button eliminaBtn;
    @FXML
    private TableView<Aula> tabella;
    @FXML
    private TableColumn<Aula, String> codiceClm;
    @FXML
    private TableColumn<Aula, String> nomeClm;
    @FXML
    private TableColumn<Aula, String> edificioClm;
    @FXML
    private TableColumn<Aula, Integer> pianoClm;
    @FXML
    private TableColumn<Aula, Integer> capienzaClm;
    
    
    private GestoreElenchi gestore;
    
    private ObservableList<Aula> elencoAuleOsservabile = FXCollections.observableArrayList();
    
    private static final StringConverter<Integer> CONVERTER_INTERO = new StringConverter<Integer>() {
    @Override
    public String toString(Integer valore) {
        return valore == null ? "" : valore.toString();
    }

    @Override
    public Integer fromString(String testo) {
        try {
            return Integer.valueOf(testo.trim());
        } catch (NumberFormatException | NullPointerException ex) {
            return null;
        }
    }
};
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        tabella.setItems(elencoAuleOsservabile);
        tabella.setEditable(true);
        nomeClm.setCellFactory(TextFieldTableCell.forTableColumn());
        edificioClm.setCellFactory(TextFieldTableCell.forTableColumn());
        pianoClm.setCellFactory(TextFieldTableCell.forTableColumn(CONVERTER_INTERO));
        capienzaClm.setCellFactory(TextFieldTableCell.forTableColumn(CONVERTER_INTERO));
    }

    private void aggiornaTabella(List<Aula> aule) {
        elencoAuleOsservabile.setAll(aule);
    }
    
    private void mostraErrore(String messaggio) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(null);
        alert.setContentText(messaggio);
        alert.showAndWait();
    }
    
    private void clearFields() {
        codice.clear();
        nome.clear();
        capienza.clear();
        edificio.clear();
        piano.clear();
        codice.requestFocus();
    }
    
    public void setGestore(GestoreElenchi gestore) {
        this.gestore = gestore;
        aggiornaTabella(gestore.elencoAule.getAule());
    }

    @FXML
    private void cerca(ActionEvent event) {
        String testoCapienza = minimo.getText().trim();
        Integer capienzaMinima = null;

        if (!testoCapienza.isEmpty()) {
            try {
                capienzaMinima = Integer.valueOf(testoCapienza);
            } catch (NumberFormatException ex) {
                mostraErrore("La capienza minima deve essere un numero intero.");
                minimo.requestFocus();
                return;
            }

            if (capienzaMinima <= 0) {
                mostraErrore("La capienza minima deve essere maggiore di zero.");
                minimo.requestFocus();
                return;
            }
        }
        aggiornaTabella(gestore.elencoAule.cerca(cercaCodice.getText(), cercaNome.getText(), capienzaMinima));
    }

    @FXML
    private void mostraTutte(ActionEvent event) {
        cercaNome.clear();
        cercaCodice.clear();
        minimo.clear();
        aggiornaTabella(gestore.elencoAule.getAule());
    }

    @FXML
    private void aggiungi(ActionEvent event) {
        try {
            int cap = Integer.parseInt(capienza.getText().trim());
            int pi = Integer.parseInt(piano.getText().trim());
            gestore.elencoAule.inserisciAula(new Aula(codice.getText(), nome.getText(), cap, edificio.getText(), pi));
            aggiornaTabella(gestore.elencoAule.getAule());
            clearFields();
        } catch (NumberFormatException ex) {
            mostraErrore("Piano e capienza devono essere numeri interi.");
        } catch (ElementoDuplicatoException | IllegalArgumentException ex) {
            mostraErrore(ex.getMessage());
        }
    }

    @FXML
    private void elimina(ActionEvent event) {
        Aula a = tabella.getSelectionModel().getSelectedItem();
        if (a == null) {
            mostraErrore("Seleziona un'aula da eliminare.");
            return;
        }
        /*
        if (gestore.isAssociata(a)) {
            mostraErrore("Impossibile eliminare un'aula assoiciata ad una prentazione.");
            return;
        }
        */
        try {
            gestore.elencoAule.rimuoviAula(a.getCodice());
            elencoAuleOsservabile.remove(a);   // mantiene il filtro di ricerca attivo
        } catch (ElementoNonTrovatoException ex) {
            mostraErrore(ex.getMessage());
        }
    }

    @FXML
    private void annulla(ActionEvent event) {
        tabella.getSelectionModel().clearSelection();
        clearFields();
    }

    private void applicaModifica(Aula a, String nome, String edificio, int piano, int capienza) {
        try {
            gestore.elencoAule.modificaAula(a.getCodice(), nome, edificio, piano, capienza);
        } catch (ElementoNonTrovatoException | IllegalArgumentException ex) {
            mostraErrore(ex.getMessage());
        } finally {
            tabella.refresh();
        }
    }

    @FXML
    private void aggiornaNome(TableColumn.CellEditEvent<Aula, String> event) {
        Aula a = event.getRowValue();
        applicaModifica(a, event.getNewValue(), a.getEdificio(), a.getPiano(), a.getCapienza());
        
    }

    @FXML
    private void aggiornaEdificio(TableColumn.CellEditEvent<Aula, String> event) {
        Aula a = event.getRowValue();
        applicaModifica(a, a.getNome(), event.getNewValue(), a.getPiano(), a.getCapienza());
    }

    @FXML
    private void aggiornaPiano(TableColumn.CellEditEvent<Aula, Integer> event) {
        Integer nuovo = event.getNewValue();
        if (nuovo == null) {
            mostraErrore("Il piano deve essere un numero intero.");
            tabella.refresh();
            return;
        }
        Aula a = event.getRowValue();
        applicaModifica(a, a.getNome(), a.getEdificio(), nuovo, a.getCapienza());
    }

    @FXML
    private void aggiornaCapienza(TableColumn.CellEditEvent<Aula, Integer> event) {
        Integer nuovo = event.getNewValue();
        if (nuovo == null) {
            mostraErrore("La capienza deve essere un numero intero positivo.");
            tabella.refresh();
            return;
        }
        Aula a = event.getRowValue();
        applicaModifica(a, a.getNome(), a.getEdificio(), a.getPiano(), nuovo);
    }

}
