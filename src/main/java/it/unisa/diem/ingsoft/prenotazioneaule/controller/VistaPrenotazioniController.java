/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.ingsoft.prenotazioneaule.controller;

import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoDuplicatoException;
import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoInUsoException;
import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoNonTrovatoException;
import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.SovrapposizioneException;
import it.unisa.diem.ingsoft.prenotazioneaule.model.Aula;
import it.unisa.diem.ingsoft.prenotazioneaule.model.Docente;
import it.unisa.diem.ingsoft.prenotazioneaule.model.GestoreElenchi;
import it.unisa.diem.ingsoft.prenotazioneaule.model.Prenotazione;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ListCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import javafx.util.converter.BooleanStringConverter;
import javafx.util.converter.IntegerStringConverter;
import javafx.util.converter.LocalDateStringConverter;
import javafx.util.converter.LocalTimeStringConverter;

/**
 * FXML Controller class
 *
 * @author Andrea
 */
public class VistaPrenotazioniController implements Initializable {

    @FXML
    private Button salvaBtn;
    @FXML
    private Button rimuoviFiltriBtn;
    @FXML
    private TableColumn<Prenotazione, LocalDate> dataClm;
    @FXML
    private TableColumn<Prenotazione, String> aulaClm;
    @FXML
    private TableColumn<Prenotazione, String> docenteClm;
    @FXML
    private TableColumn<Prenotazione, LocalTime> oraInizioClm;
    @FXML
    private TableColumn<Prenotazione, LocalTime> oraFineClm;
    @FXML
    private TableColumn<Prenotazione, String> tipoClm;
    @FXML
    private TableColumn<Prenotazione, String> attivitaClm;
    @FXML
    private TableColumn<Prenotazione, Boolean> ricorrenteClm;
    @FXML
    private ComboBox<Aula> filtroAulaCmb;
    @FXML
    private ComboBox<Docente> filtroDocenteCmb;
    @FXML
    private TableView<Prenotazione> tabella;
    @FXML
    private Button cancellaSelezionataBtn;
    @FXML
    private Button cancellaFutureBtn;
    @FXML
    private ComboBox<Aula> aulaCmb;
    @FXML
    private ComboBox<Docente> docenteCmb;
    @FXML
    private TextField tipoAttivitaTfd;
    @FXML
    private TextField nomeAttivitaTfd;
    @FXML
    private DatePicker dataDp;
    @FXML
    private TextField oraInizioTfd;
    @FXML
    private TextField oraFineTfd;
    @FXML
    private CheckBox ripetiOgniSettimanaChk;
    @FXML
    private TextField ripetiPerTfd;
    @FXML
    private Button prenotaBtn;
    @FXML
    private Button annullaBtn;
    @FXML
    private Button cercaDisponibilitaAuleBtn;

    private GestoreElenchi gestore;

    private ObservableList<Prenotazione> elencoPrenotazioniOsservabile = FXCollections.observableArrayList();

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        tabella.setItems(elencoPrenotazioniOsservabile);
        tabella.setEditable(true);

        DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE;

        dataClm.setCellFactory(TextFieldTableCell.forTableColumn(new StringConverter<LocalDate>() {

            @Override
            public String toString(LocalDate data) {
                return data == null ? "" : formatter.format(data);
            }

            @Override
            public LocalDate fromString(String testo) {
                try {
                    return LocalDate.parse(testo.trim(), formatter);

                } catch (DateTimeParseException e) {
                    mostraErrore("Formato data non valido! Utilizzare yyyy-MM-dd (es. 2026-12-10).");
                    return null;
                }
            }
        })
        );

        aulaClm.setCellValueFactory(cellData -> {
            Aula a = cellData.getValue().getAula();

            Aula aggiornata = gestore.elencoAule.cercaPerCodice(a.getCodice());
            if (aggiornata != null) {
                a = aggiornata;
            }

            return new SimpleStringProperty(a.getNome());
        });
        docenteClm.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getDocente().getNome() + " " + cellData.getValue().getDocente().getCognome()));

        oraInizioClm.setCellFactory(TextFieldTableCell.forTableColumn(new StringConverter<LocalTime>() {

            private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");

            @Override
            public String toString(LocalTime ora) {
                return ora == null ? "" : formatter.format(ora);
            }

            @Override
            public LocalTime fromString(String testo) {
                try {
                    return LocalTime.parse(testo.trim(), formatter);

                } catch (DateTimeParseException e) {
                    mostraErrore("Formato ora non valido! Utilizzare HH:mm (es. 09:30).");
                    return null;
                }
            }
        })
        );

        oraFineClm.setCellFactory(TextFieldTableCell.forTableColumn(new StringConverter<LocalTime>() {

            private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");

            @Override
            public String toString(LocalTime ora) {
                return ora == null ? "" : formatter.format(ora);
            }

            @Override
            public LocalTime fromString(String testo) {
                try {
                    return LocalTime.parse(testo.trim(), formatter);

                } catch (DateTimeParseException e) {
                    mostraErrore("Formato ora non valido! Utilizzare HH:mm (es. 18:30).");
                    return null;
                }
            }
        })
        );

        tipoClm.setCellFactory(TextFieldTableCell.forTableColumn());
        attivitaClm.setCellFactory(TextFieldTableCell.forTableColumn());
        ricorrenteClm.setCellFactory(TextFieldTableCell.forTableColumn(new StringConverter<Boolean>() {
            @Override
            public String toString(Boolean valore) {
                return valore != null && valore ? "Sì" : "No";
            }

            @Override
            public Boolean fromString(String testo) {
                return testo != null && testo.trim().equalsIgnoreCase("sì")
                        || testo != null && testo.trim().equalsIgnoreCase("si");
            }
        }));
        dataClm.setOnEditCommit(this::aggiornaData);
        oraInizioClm.setOnEditCommit(this::aggiornaOraInizio);
        oraFineClm.setOnEditCommit(this::aggiornaOraFine);
        tipoClm.setOnEditCommit(this::aggiornaTipo);
        attivitaClm.setOnEditCommit(this::aggiornaAttivita);

        aulaClm.setCellFactory(TextFieldTableCell.forTableColumn());
        docenteClm.setCellFactory(TextFieldTableCell.forTableColumn());
        docenteClm.setCellValueFactory(cellData -> {
            Docente d = cellData.getValue().getDocente();
            try {
                d = gestore.elencoDocenti.cercaPerEmail(d.getEmail());
            } catch (ElementoNonTrovatoException | IllegalArgumentException ex) {
                
            }
            return new SimpleStringProperty(d.getNome() + " " + d.getCognome());
        });

        aulaClm.setOnEditCommit(this::aggiornaAula);
        docenteClm.setOnEditCommit(this::aggiornaDocente);

        aulaCmb.setCellFactory(lv -> new ListCell<Aula>() {
            @Override
            protected void updateItem(Aula aula, boolean empty) {
                super.updateItem(aula, empty);
                setText(empty || aula == null ? null : aula.getNome());
            }
        });

        docenteCmb.setCellFactory(lv -> new ListCell<Docente>() {
            @Override
            protected void updateItem(Docente docente, boolean empty) {
                super.updateItem(docente, empty);
                setText(empty || docente == null ? null
                        : docente.getNome() + " " + docente.getCognome());
            }
        });

        filtroAulaCmb.setCellFactory(lv -> new ListCell<Aula>() {
            @Override
            protected void updateItem(Aula aula, boolean empty) {
                super.updateItem(aula, empty);
                setText(empty || aula == null ? null : aula.getNome());
            }
        });

        filtroDocenteCmb.setCellFactory(lv -> new ListCell<Docente>() {
            @Override
            protected void updateItem(Docente docente, boolean empty) {
                super.updateItem(docente, empty);
                setText(empty || docente == null ? null
                        : docente.getNome() + " " + docente.getCognome());
            }
        });

        aulaCmb.setButtonCell(new ListCell<Aula>() {
            @Override
            protected void updateItem(Aula aula, boolean empty) {
                super.updateItem(aula, empty);
                setText(empty || aula == null ? null : aula.getNome());
            }
        });

        docenteCmb.setButtonCell(new ListCell<Docente>() {
            @Override
            protected void updateItem(Docente docente, boolean empty) {
                super.updateItem(docente, empty);
                setText(empty || docente == null ? null
                        : docente.getNome() + " " + docente.getCognome());
            }
        });

        filtroAulaCmb.setButtonCell(new ListCell<Aula>() {
            @Override
            protected void updateItem(Aula aula, boolean empty) {
                super.updateItem(aula, empty);
                setText(empty || aula == null ? null : aula.getNome());
            }
        });

        filtroDocenteCmb.setButtonCell(new ListCell<Docente>() {
            @Override
            protected void updateItem(Docente docente, boolean empty) {
                super.updateItem(docente, empty);
                setText(empty || docente == null ? null
                        : docente.getNome() + " " + docente.getCognome());
            }
        });

        tabella.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            aggiornaBottone(newValue);
        });

        ripetiPerTfd.disableProperty().bind(ripetiOgniSettimanaChk.selectedProperty().not());

        ripetiOgniSettimanaChk.selectedProperty().addListener((obs, oldValue, selected) -> {
            if (!selected) {
                ripetiPerTfd.clear();
            }
        });

    }

    public void aggiorna() {
        inizializzaComboBox(null);   // ricarica anche le ComboBox con i docenti aggiornati
        cerca();                     // riapplica i filtri correnti e ripopola la tabella
        tabella.refresh();
    }

    /**
     * @brief aggiorna la visibilità del bottone cancella prenotazioni future
     * basandosi sul se si ha selezionato una prenotazione ricorrente(bottone
     * interagibile) o meno (bottone non interagibile).
     *
     * @param prenotazione Prenotazione selezionata
     */
    private void aggiornaBottone(Prenotazione prenotazione) {
        if (prenotazione != null && prenotazione.isRicorrente()) {
            cancellaFutureBtn.setDisable(false);
        } else {
            cancellaFutureBtn.setDisable(true);
        }
    }

    /**
     * @brief inizializza le Combo Box con i valori presenti negli elenchi
     *
     * @param[in] event Evento generato dal componente chiamante.
     */
    @FXML
    private void inizializzaComboBox(javafx.event.Event event) {

        // Caricamento delle aule
        ObservableList<Aula> elencoAule = FXCollections.observableArrayList(gestore.elencoAule.getAule());

        aulaCmb.setItems(elencoAule);
        filtroAulaCmb.setItems(elencoAule);

        // Caricamento dei docenti
        ObservableList<Docente> elencoDocenti = FXCollections.observableArrayList(gestore.elencoDocenti.getDocenti());

        docenteCmb.setItems(elencoDocenti);
        filtroDocenteCmb.setItems(elencoDocenti);

    }

    /**
     * @brief Aggiorna la Tabella con gli elementi presenti in prenotazioni
     *
     * @param[in] prenotazioni Prenotazioni da visualizzare nella tabella.
     */
    @FXML
    private void aggiornaTabella(List<Prenotazione> prenotazioni) {
        elencoPrenotazioniOsservabile.setAll(prenotazioni);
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
     * @brief Svuota i campi di inserimento.
     */
    private void clearFieldsInserimento() {
        tipoAttivitaTfd.clear();
        nomeAttivitaTfd.clear();
        dataDp.setValue(null);
        oraInizioTfd.clear();
        oraFineTfd.clear();
        ripetiPerTfd.clear();
        aulaCmb.setValue(null);
        docenteCmb.setValue(null);

    }

    /**
     * @brief Svuota i campi di visualizzazione.
     */
    private void clearFieldsVisualizzazione() {

        filtroAulaCmb.setValue(null);
        filtroDocenteCmb.setValue(null);

    }

    /**
     * @brief Imposta il gestore degli elenchi e carica le prenotazioni nella
     * tabella.
     *
     * @pre gestore != null
     * @param[in] gestore Gestore degli elenchi da utilizzare.
     */
    public void setGestore(GestoreElenchi gestore) {
        this.gestore = gestore;

        // Caricamento delle aule
        ObservableList<Aula> elencoAule = FXCollections.observableArrayList(gestore.elencoAule.getAule());

        aulaCmb.setItems(elencoAule);
        filtroAulaCmb.setItems(elencoAule);

        // Caricamento dei docenti
        ObservableList<Docente> elencoDocenti = FXCollections.observableArrayList(gestore.elencoDocenti.getDocenti());

        docenteCmb.setItems(elencoDocenti);
        filtroDocenteCmb.setItems(elencoDocenti);

        // Caricamento delle prenotazioni
        aggiornaTabella(gestore.elencoPrenotazioni.getElencoPrenotazioni());
    }

    /**
     * @brief Cerca le prenotazioni per Aula, Docente.
     *
     * I criteri vuoti vengono ignorati.
     *
     * @param[in] event Evento generato da uno dei ComboBox aula o docente.
     */
    @FXML
    private void cerca() {

        Aula cercaAula = filtroAulaCmb.getValue();

        Docente cercaDocente = filtroDocenteCmb.getValue();

        try {
            aggiornaTabella(gestore.elencoPrenotazioni.cerca(cercaAula, cercaDocente));
        } catch (ElementoNonTrovatoException | IllegalArgumentException ex) {
            aggiornaTabella(gestore.elencoPrenotazioni.getElencoPrenotazioni());
        }

    }

    /**
     * @brief Azzera i criteri di ricerca e mostra tutte le Prenotazioni.
     *
     * @param[in] event Evento generato dal pulsante.
     */
    @FXML
    private void mostraTutte(ActionEvent event) {
        filtroAulaCmb.setValue(null);
        filtroDocenteCmb.setValue(null);
        aggiornaTabella(gestore.elencoPrenotazioni.getElencoPrenotazioni());
    }

    /**
     * @brief Aggiunge una nuova prenotazione con i dati inseriti nei campi.
     *
     * Mostra un errore se oraInizio o oraFine non sono in formato HH:mm,
     * numeroRicorrenze è zero, negativo o contiene caratteri speciali, la
     * prenotazione o le prenotazioni si sovrappongono oppure sono duplicati di
     * prenotazioni già presenti in elenco. In caso di successo aggiorna la
     * tabella e svuota i campi.
     *
     * @param[in] event Evento generato dal pulsante.
     */
    @FXML
    private void aggiungi(ActionEvent event) {

        Aula aula = aulaCmb.getValue();
        if (aula == null) {
            mostraErrore("Compilare campo aula!");
            return;
        }
        Docente docente = docenteCmb.getValue();
        if (docente == null) {
            mostraErrore("Compilare campo docente!");
            return;
        }
        String tipoAttivita = tipoAttivitaTfd.getText();
        if (tipoAttivita == null || tipoAttivita.trim().isEmpty()) {
            mostraErrore("Compilare campo tipo attivita!");
            return;
        }
        String denominazioneAttivita = nomeAttivitaTfd.getText();
        if (denominazioneAttivita == null || denominazioneAttivita.trim().isEmpty()) {
            mostraErrore("Compilare campo denominazione!");
            return;
        }
        LocalDate data = dataDp.getValue();
        if (data == null) {
            mostraErrore("Compilare campo data!");
            return;
        }
        LocalTime oraInizio = null;
        try {
            oraInizio = LocalTime.parse(oraInizioTfd.getText(), DateTimeFormatter.ofPattern("HH:mm"));
        } catch (DateTimeParseException e) {
            mostraErrore("L'ora di inizio non è in formato HH:mm");
            return;
        }
        LocalTime oraFine = null;
        try {
            oraFine = LocalTime.parse(oraFineTfd.getText(), DateTimeFormatter.ofPattern("HH:mm"));
        } catch (DateTimeParseException e) {
            mostraErrore("L'ora di fine non è in formato HH:mm");
            return;
        }

        if (!oraFine.isAfter(oraInizio)) {
            mostraErrore("L'ora di fine deve essere successiva all'ora di inizio!");
            return;
        }

        if (ripetiOgniSettimanaChk.isSelected()) {
            try {
                if (ripetiPerTfd.getText() == null || ripetiPerTfd.getText().trim().isEmpty()) {
                    mostraErrore("Inserire il numero di ricorrenze o deselezionare la ricorrenza settimanale!");
                    return;
                }
                int numeroRicorrenza = Integer.parseInt(ripetiPerTfd.getText().trim());
                if (numeroRicorrenza <= 0) {
                    mostraErrore("Come numero di ricorrenze inserire un numero intero maggiore di 0 o deselezionare la ricorrenza settimanale!");
                    return;
                }

                Prenotazione prenotazioneRicorrente = new Prenotazione(data, oraInizio, oraFine, aula, docente, tipoAttivita, denominazioneAttivita, true);
                try {
                    gestore.elencoPrenotazioni.inserisciPrenotazione(prenotazioneRicorrente, numeroRicorrenza);
                } catch (SovrapposizioneException | ElementoInUsoException ex) {
                    if (ex instanceof SovrapposizioneException) {
                        mostraErrore("Una o più delle fasce orarie delle ricorrenze della prenotazione si sovrappongono con una o più fasce orarie di prenotazioni presenti in elenco!");
                    } else {
                        mostraErrore("Il docente risulta impegnato in un'altra aula.");
                    }
                    return;
                } catch (ElementoDuplicatoException ex) {
                    mostraErrore("Una o più ricorrenze della prenotazione sono già presenti in elenco!");
                    return;
                }
                aggiornaTabella(gestore.elencoPrenotazioni.getElencoPrenotazioni());
                clearFieldsInserimento();
                return;

            } catch (NumberFormatException e) {
                mostraErrore("Per il numero di ricorrenze settimanali inserire un numero intero valido, senza lettere o caratteri speciali");
                return;

            }
        }

        Prenotazione prenotazione = new Prenotazione(data, oraInizio, oraFine, aula, docente, tipoAttivita, denominazioneAttivita, false);
        try {
            gestore.elencoPrenotazioni.inserisciPrenotazione(prenotazione);
        } catch (SovrapposizioneException | ElementoInUsoException ex) {
            if (ex instanceof SovrapposizioneException) {
                mostraErrore("La fascia oraria della prenotazione si sovrappone con la fascia oraria di una prenotazione presente in elenco!");
            } else {
                mostraErrore("Il docente risulta impegnato in un'altra aula.");
            }
            return;
        } catch (ElementoDuplicatoException ex) {
            mostraErrore("La prenotazione è già presente in elenco!");
            return;
        }
        aggiornaTabella(gestore.elencoPrenotazioni.getElencoPrenotazioni());
        clearFieldsInserimento();

    }

    /**
     * @brief Elimina la prenotazione selezionata nella tabella.
     *
     * Mostra un errore se non si è selezionata una prenotazione da cancellare.
     * La rimozione dalla tabella mantiene attivo l'eventuale filtro di ricerca.
     *
     * @param[in] event Evento generato dal pulsante.
     */
    @FXML
    private void eliminaPrenotazione(ActionEvent event) {
        Prenotazione p = tabella.getSelectionModel().getSelectedItem();
        if (p == null) {
            mostraErrore("Seleziona una prenotazione da eliminare!");
            return;
        }

        if (event.getSource() == cancellaSelezionataBtn) {

            try {
                gestore.elencoPrenotazioni.rimuoviPrenotazione(p, false);
            } catch (ElementoNonTrovatoException ex) {
                mostraErrore("La presentazione selezionata non è presente in elenco!");
                return;
            }

        } else if (event.getSource() == cancellaFutureBtn) {

            try {
                gestore.elencoPrenotazioni.rimuoviPrenotazione(p, true);
            } catch (ElementoNonTrovatoException ex) {
                mostraErrore("La presentazione selezionata non è presennte in elenco!");
            }
        }

        aggiornaTabella(gestore.elencoPrenotazioni.getElencoPrenotazioni());

    }

    /**
     * @brief Applica la modifica ai dati di una prenotazione tramite l'elenco.
     *
     * Mostra un errore se un criterio va in conflitto con altre prenotazioni
     * oppure utilizza un valore impossibile per quel campo. Aggiorna l'elenco
     * nel caso di modifica avvenuta.
     *
     * @param[in] prenotazione Prenotazione da modificare.
     * @param[in] data Nuova data della prenotazione.
     * @param[in] oraInizio Nuovo orario di inizio.
     * @param[in] oraFine Nuovo orario di fine.
     * @param[in] aula Nuova aula.
     * @param[in] docente Nuovo docente.
     * @param[in] tipoAttivita Nuovo tipo di attività.
     * @param[in] denominazioneAttivita Nuova denominazione dell'attività.
     */
    private void applicaModifica(Prenotazione prenotazione, LocalDate data, LocalTime oraInizio, LocalTime oraFine, Aula aula, Docente docente, String tipoAttivita, String denominazioneAttivita) {
        try {
            gestore.elencoPrenotazioni.modificaPrenotazione(prenotazione, data, oraInizio, oraFine, aula, docente, tipoAttivita, denominazioneAttivita);
        } catch (SovrapposizioneException | ElementoInUsoException ex) {
            if (ex instanceof SovrapposizioneException) {
                mostraErrore("La fascia oraria della prenotazione si sovrappone con la fascia oraria di una prenotazione presente in elenco!");
            } else {
                mostraErrore("Il docente risulta impegnato in un'altra aula.");
            }
            tabella.refresh();
            return;
        } catch (ElementoDuplicatoException ex) {
            mostraErrore("La prenotazione è già presente in elenco!");
            tabella.refresh();
            return;
        } catch (ElementoNonTrovatoException | IllegalArgumentException ex) {
            mostraErrore(ex.getMessage());
            tabella.refresh();
            return;
        }
        aggiornaTabella(gestore.elencoPrenotazioni.getElencoPrenotazioni());
    }

    /**
     * @brief Applica la modifica dell'aula di una prenotazione.
     *
     * Cerca l'aula corrispondente al nome inserito nella tabella. Se l'aula non
     * esiste, mostra un messaggio di errore. Altrimenti applica la modifica
     * alla prenotazione.
     *
     * @param[in] event Evento generato dalla modifica della cella.
     */
    @FXML
    private void aggiornaAula(TableColumn.CellEditEvent<Prenotazione, String> event) {

        Prenotazione prenotazione = event.getRowValue();
        String nuovoNome = event.getNewValue();

        Aula nuovaAula = aulaCmb.getItems().stream().filter(a -> a.getNome().equals(nuovoNome)).findFirst().orElse(null);

        if (nuovaAula == null) {
            mostraErrore("L'aula inserita non esiste!");
            tabella.refresh();
            return;
        }

        applicaModifica(prenotazione, prenotazione.getData(), prenotazione.getOraInizio(), prenotazione.getOraFine(), nuovaAula, prenotazione.getDocente(), prenotazione.getTipoAttivita(), prenotazione.getDenominazioneAttivita());
    }

    /**
     * @brief Applica la modifica del docente di una prenotazione.
     *
     * Cerca il docente corrispondente al nome e cognome inseriti nella tabella.
     * Se il docente non esiste, mostra un messaggio di errore. Altrimenti
     * applica la modifica alla prenotazione.
     *
     * @param[in] event Evento generato dalla modifica della cella.
     */
    @FXML
    private void aggiornaDocente(TableColumn.CellEditEvent<Prenotazione, String> event) {
        Prenotazione prenotazione = event.getRowValue();
        String nuovoNome = event.getNewValue();

        if (nuovoNome == null || nuovoNome.trim().isEmpty()) {
            mostraErrore("Inserire nome e cognome del docente!");
            tabella.refresh();
            return;
        }

        String nominativo = nuovoNome.trim().replaceAll("\\s+", " ");

        Docente nuovoDocente = docenteCmb.getItems().stream().filter(d -> (d.getNome() + " " + d.getCognome()).trim().equalsIgnoreCase(nominativo)).findFirst().orElse(null);

        if (nuovoDocente == null) {
            mostraErrore("Il docente inserito non esiste!");
            tabella.refresh();
            return;
        }

        applicaModifica(prenotazione, prenotazione.getData(), prenotazione.getOraInizio(), prenotazione.getOraFine(), prenotazione.getAula(), nuovoDocente, prenotazione.getTipoAttivita(), prenotazione.getDenominazioneAttivita());
    }

    /**
     * @brief Gestisce la modifica della data di una prenotazione dalla tabella.
     *
     * @param[in] event Evento di modifica della cella della colonna data.
     */
    @FXML
    private void aggiornaData(TableColumn.CellEditEvent<Prenotazione, LocalDate> event) {

        Prenotazione p = event.getRowValue();
        LocalDate nuovaData = event.getNewValue();

        if (nuovaData == null) {
            tabella.refresh();
            return;
        }

        applicaModifica(p, event.getNewValue(), p.getOraInizio(), p.getOraFine(), p.getAula(), p.getDocente(), p.getTipoAttivita(), p.getDenominazioneAttivita());
    }

    /**
     * @brief Gestisce la modifica dell'orario di inizio di una prenotazione.
     *
     * Se il nuovo orario non è valido, mostra un errore e ripristina il valore
     * precedente.
     *
     * @param[in] event Evento di modifica della cella della colonna ora inizio.
     */
    @FXML
    private void aggiornaOraInizio(TableColumn.CellEditEvent<Prenotazione, LocalTime> event) {

        Prenotazione p = event.getRowValue();
        LocalTime nuovaOra = event.getNewValue();

        if (nuovaOra == null) {
            tabella.refresh();
            return;
        }

        applicaModifica(p, p.getData(), nuovaOra, p.getOraFine(), p.getAula(), p.getDocente(), p.getTipoAttivita(), p.getDenominazioneAttivita());
    }

    /**
     * @brief Gestisce la modifica dell'orario di fine di una prenotazione.
     *
     * Se il nuovo orario non è valido, mostra un errore e ripristina il valore
     * precedente.
     *
     * @param[in] event Evento di modifica della cella della colonna ora fine.
     */
    @FXML
    private void aggiornaOraFine(TableColumn.CellEditEvent<Prenotazione, LocalTime> event) {

        Prenotazione p = event.getRowValue();

        LocalTime nuovaOra = event.getNewValue();

        if (nuovaOra == null) {
            tabella.refresh();
            return;
        }

        applicaModifica(p, p.getData(), p.getOraInizio(), nuovaOra, p.getAula(), p.getDocente(), p.getTipoAttivita(), p.getDenominazioneAttivita());
    }

    /**
     * @brief Gestisce la modifica del tipo di attività di una prenotazione.
     *
     * @param[in] event Evento di modifica della cella della colonna tipo.
     */
    @FXML
    private void aggiornaTipo(TableColumn.CellEditEvent<Prenotazione, String> event) {

        Prenotazione p = event.getRowValue();

        applicaModifica(p, p.getData(), p.getOraInizio(), p.getOraFine(), p.getAula(), p.getDocente(), event.getNewValue(), p.getDenominazioneAttivita());
    }

    /**
     * @brief Gestisce la modifica della denominazione dell'attività.
     *
     * @param[in] event Evento di modifica della cella della colonna attività.
     */
    @FXML
    private void aggiornaAttivita(TableColumn.CellEditEvent<Prenotazione, String> event) {

        Prenotazione p = event.getRowValue();

        applicaModifica(p, p.getData(), p.getOraInizio(), p.getOraFine(), p.getAula(), p.getDocente(), p.getTipoAttivita(), event.getNewValue());
    }

    /**
     * @brief Rimuove i filtri di ricerca e aggiorna la tabella.
     */
    @FXML
    private void rimuoviFiltri() {
        filtroAulaCmb.setValue(null);
        filtroDocenteCmb.setValue(null);
        aggiorna();
    }

    @FXML
    private void disponibilita(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    "/it/unisa/diem/ingsoft/prenotazioneaule/VistaDisponibilita.fxml"));
            Parent root = loader.load();

            VistaDisponibilitaController controller = loader.getController();
            controller.setGestore(gestore);

            Stage finestra = new Stage();
            finestra.setTitle("Ricerca aule disponibili");
            Stage owner = (Stage) ((Node) event.getSource()).getScene().getWindow();
            finestra.initOwner(owner);
            finestra.getIcons().addAll(owner.getIcons());
            finestra.initModality(Modality.APPLICATION_MODAL);
            finestra.setScene(new Scene(root));
            finestra.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Errore");
            alert.setHeaderText("Impossibile aprire la ricerca disponibilità");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }

    @FXML
    private void annulla(ActionEvent event) {
        clearFieldsInserimento();
    }

}
