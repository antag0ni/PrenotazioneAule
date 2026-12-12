/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.ingsoft.prenotazioneaule.controller;

import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoDuplicatoException;
import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoInUsoException;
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
 * @file VistaAuleController.java
 * @brief Definisce il controller della vista per la gestione delle aule.
 */

/**
 * @brief Controller FXML della vista di gestione delle aule.
 *
 * Permette di visualizzare le aule in una tabella, cercarle per codice, nome e
 * capienza minima, aggiungerne di nuove, eliminarle e modificarne i dati
 * direttamente dalle celle della tabella. La logica di dominio e' delegata al
 * GestoreElenchi.
 *
 * @author Gionatan
 */
public class VistaAuleController implements Initializable {

    /** @brief Campo di ricerca per nome (anche parziale). */
    @FXML
    private TextField cercaNome;
    /** @brief Campo di ricerca per codice identificativo. */
    @FXML
    private TextField cercaCodice;
    /** @brief Campo di ricerca per capienza minima. */
    @FXML
    private TextField minimo;
    /** @brief Campo di inserimento del codice della nuova aula. */
    @FXML
    private TextField codice;
    /** @brief Campo di inserimento del nome della nuova aula. */
    @FXML
    private TextField nome;
    /** @brief Campo di inserimento dell'edificio della nuova aula. */
    @FXML
    private TextField edificio;
    /** @brief Campo di inserimento del piano della nuova aula. */
    @FXML
    private TextField piano;
    /** @brief Campo di inserimento della capienza della nuova aula. */
    @FXML
    private TextField capienza;
    /** @brief Pulsante che avvia la ricerca. */
    @FXML
    private Button cercaBtn;
    /** @brief Pulsante che azzera i filtri e mostra tutte le aule. */
    @FXML
    private Button mostraTutteBtn;
    /** @brief Pulsante che aggiunge una nuova aula. */
    @FXML
    private Button aggiungiBtn;
    /** @brief Pulsante che annulla la selezione e svuota i campi. */
    @FXML
    private Button annullaBtn;
    /** @brief Pulsante che elimina l'aula selezionata. */
    @FXML
    private Button eliminaBtn;
    /** @brief Tabella che mostra l'elenco delle aule. */
    @FXML
    private TableView<Aula> tabella;
    /** @brief Colonna del codice dell'aula (non modificabile). */
    @FXML
    private TableColumn<Aula, String> codiceClm;
    /** @brief Colonna del nome dell'aula. */
    @FXML
    private TableColumn<Aula, String> nomeClm;
    /** @brief Colonna dell'edificio dell'aula. */
    @FXML
    private TableColumn<Aula, String> edificioClm;
    /** @brief Colonna del piano dell'aula. */
    @FXML
    private TableColumn<Aula, Integer> pianoClm;
    /** @brief Colonna della capienza dell'aula. */
    @FXML
    private TableColumn<Aula, Integer> capienzaClm;
    
    
    /** @brief Gestore degli elenchi a cui sono delegate le operazioni di dominio. */
    private GestoreElenchi gestore;
    
    /** @brief Lista osservabile collegata alla tabella delle aule. */
    private ObservableList<Aula> elencoAuleOsservabile = FXCollections.observableArrayList();
    
    /**
     * @brief Converter per le colonne di tipo intero.
     *
     * Converte un Integer in testo e viceversa. Se il testo non rappresenta un
     * intero valido (caratteri non numerici, decimali, testo vuoto) restituisce
     * null invece di lanciare un'eccezione, cosi' che il controller possa
     * segnalare l'errore all'utente.
     */
    private static final StringConverter<Integer> CONVERTER_INTERO = new StringConverter<Integer>() {
    /**
     * @brief Converte un intero nella sua rappresentazione testuale.
     * @param[in] valore Intero da convertire (puo' essere null).
     * @return Il valore come stringa, oppure stringa vuota se null.
     */
    @Override
    public String toString(Integer valore) {
        return valore == null ? "" : valore.toString();
    }

    /**
     * @brief Converte un testo in un intero.
     * @param[in] testo Testo inserito dall'utente.
     * @return L'intero corrispondente, oppure null se il testo non e' un
     * intero valido.
     */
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
     * @brief Inizializza il controller.
     *
     * Collega la tabella alla lista osservabile, la rende modificabile e
     * imposta le celle editabili delle colonne nome, edificio, piano e
     * capienza.
     *
     * @param[in] url URL usato per risolvere i percorsi relativi dell'oggetto
     * radice, oppure null.
     * @param[in] rb Risorse per la localizzazione, oppure null.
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

    /**
     * @brief Sostituisce il contenuto della tabella.
     *
     * @param[in] aule Aule da visualizzare nella tabella.
     */
    private void aggiornaTabella(List<Aula> aule) {
        elencoAuleOsservabile.setAll(aule);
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
    
    /**
     * @brief Svuota i campi di inserimento e porta il focus sul codice.
     */
    private void clearFields() {
        codice.clear();
        nome.clear();
        capienza.clear();
        edificio.clear();
        piano.clear();
        codice.requestFocus();
    }
    
    /**
     * @brief Imposta il gestore degli elenchi e carica le aule nella tabella.
     *
     * @pre gestore != null
     * @param[in] gestore Gestore degli elenchi da utilizzare.
     */
    public void setGestore(GestoreElenchi gestore) {
        this.gestore = gestore;
        aggiornaTabella(gestore.elencoAule.getAule());
    }

    /**
     * @brief Cerca le aule per codice, nome e capienza minima.
     *
     * I criteri vuoti vengono ignorati. Se la capienza minima non e' un intero
     * o non e' maggiore di zero, mostra un errore e non esegue la ricerca.
     *
     * @param[in] event Evento generato dal pulsante di ricerca.
     */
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

    /**
     * @brief Azzera i criteri di ricerca e mostra tutte le aule.
     *
     * @param[in] event Evento generato dal pulsante.
     */
    @FXML
    private void mostraTutte(ActionEvent event) {
        cercaNome.clear();
        cercaCodice.clear();
        minimo.clear();
        aggiornaTabella(gestore.elencoAule.getAule());
    }

    /**
     * @brief Aggiunge una nuova aula con i dati inseriti nei campi.
     *
     * Mostra un errore se piano o capienza non sono interi, se esiste gia'
     * un'aula con lo stesso codice o se i dati non sono validi. In caso di
     * successo aggiorna la tabella e svuota i campi.
     *
     * @param[in] event Evento generato dal pulsante.
     */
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

    /**
     * @brief Elimina l'aula selezionata nella tabella.
     *
     * Mostra un errore se nessuna aula e' selezionata. La rimozione dalla
     * tabella mantiene attivo l'eventuale filtro di ricerca.
     *
     * @param[in] event Evento generato dal pulsante.
     */
    @FXML
    private void elimina(ActionEvent event) {
        Aula a = tabella.getSelectionModel().getSelectedItem();
        if (a == null) {
            mostraErrore("Seleziona un'aula da eliminare.");
            return;
        }
        
        try {
            gestore.verificaEliminabile(a);
            gestore.elencoAule.rimuoviAula(a.getCodice());
            elencoAuleOsservabile.remove(a);   // mantiene il filtro di ricerca attivo
        } catch (ElementoInUsoException ex) {
            mostraErrore("Impossibile rimuovere l'aula: "+a.getNome()+" perchè risulta associata ad almeno una preonotazione. Rimuovi tutte le prenotazioni associate all'aula "+a.getNome()+" e riprova.");
        } catch (ElementoNonTrovatoException ex) {
            mostraErrore("Aula non trovata");
        }
    }

    /**
     * @brief Annulla la selezione nella tabella e svuota i campi di inserimento.
     *
     * @param[in] event Evento generato dal pulsante.
     */
    @FXML
    private void annulla(ActionEvent event) {
        tabella.getSelectionModel().clearSelection();
        clearFields();
    }

    /**
     * @brief Applica la modifica ai dati di un'aula tramite l'elenco.
     *
     * La validazione e' demandata a ElencoAule. In caso di errore mostra un
     * messaggio; in ogni caso aggiorna le celle della tabella, che mostrano il
     * nuovo valore oppure ripristinano quello precedente.
     *
     * @param[in] a Aula da modificare.
     * @param[in] nome Nuovo nome dell'aula.
     * @param[in] edificio Nuovo edificio dell'aula.
     * @param[in] piano Nuovo piano dell'aula.
     * @param[in] capienza Nuova capienza dell'aula.
     */
    private void applicaModifica(Aula a, String nome, String edificio, int piano, int capienza) {
        try {
            gestore.elencoAule.modificaAula(a.getCodice(), nome, edificio, piano, capienza);
        } catch (ElementoNonTrovatoException | IllegalArgumentException ex) {
            mostraErrore(ex.getMessage());
        } finally {
            tabella.refresh();
        }
    }

    /**
     * @brief Gestisce la modifica del nome di un'aula dalla tabella.
     *
     * @param[in] event Evento di modifica della cella della colonna nome.
     */
    @FXML
    private void aggiornaNome(TableColumn.CellEditEvent<Aula, String> event) {
        Aula a = event.getRowValue();
        applicaModifica(a, event.getNewValue(), a.getEdificio(), a.getPiano(), a.getCapienza());
        
    }

    /**
     * @brief Gestisce la modifica dell'edificio di un'aula dalla tabella.
     *
     * @param[in] event Evento di modifica della cella della colonna edificio.
     */
    @FXML
    private void aggiornaEdificio(TableColumn.CellEditEvent<Aula, String> event) {
        Aula a = event.getRowValue();
        applicaModifica(a, a.getNome(), event.getNewValue(), a.getPiano(), a.getCapienza());
    }

    /**
     * @brief Gestisce la modifica del piano di un'aula dalla tabella.
     *
     * Se il valore inserito non e' un intero valido mostra un errore e
     * ripristina il valore precedente.
     *
     * @param[in] event Evento di modifica della cella della colonna piano.
     */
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

    /**
     * @brief Gestisce la modifica della capienza di un'aula dalla tabella.
     *
     * Se il valore inserito non e' un intero valido mostra un errore e
     * ripristina il valore precedente. Un valore non positivo viene respinto
     * dalla validazione di ElencoAule.
     *
     * @param[in] event Evento di modifica della cella della colonna capienza.
     */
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