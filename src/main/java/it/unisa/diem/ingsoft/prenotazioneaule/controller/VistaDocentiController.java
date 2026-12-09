/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.ingsoft.prenotazioneaule.controller;

import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoDuplicatoException;
import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoInUsoException;
import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoNonTrovatoException;
import it.unisa.diem.ingsoft.prenotazioneaule.model.Docente;
import it.unisa.diem.ingsoft.prenotazioneaule.model.ElencoDocenti;
import it.unisa.diem.ingsoft.prenotazioneaule.model.GestoreElenchi;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 * @author Vincenzo
 */
public class VistaDocentiController implements Initializable {
    //colonne
    @FXML
    private TableColumn<Docente,String> nomeClmn,cognomeClmn,emailClmn;
    //bottone "aggiungi"
    @FXML 
    private Button salvaBtn;
    //riso
    @FXML
    private TextField cercaCognome;
    @FXML
    private TextField identificativo;//corrisponde al campo "email"
    @FXML
    private TableView<Docente> tabella;
    @FXML
    private TextField nome;
    @FXML
    private TextField cognome;
    @FXML
    private TextField email;
    
    private GestoreElenchi gestore;
    
    /**
     * @brief Metodo setter per l'attributo GestoreElenchi del controller, chiamando la mostraTutti() per popolare la tabella.
     * @param[in] gestore Il riferimento al GestoreDocenti.
     */
    public void setGestore(GestoreElenchi gestore){
       this.gestore=gestore;
       mostraTutti(null);
    }
    
    /**
     * @brief Funzione per mostrare all'utente i messaggi di errore. 
     * @param messaggio Il messaggio di errore.
     */
    private void mostraErrore(String messaggio) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(null);
        alert.setContentText(messaggio);
        alert.showAndWait();
    }
    
    /**
     * @brief Mostra tutti i Docenti.
     * @param e Evento.
     */
    @FXML
    private void mostraTutti(ActionEvent e){
        tabella.setItems(FXCollections.observableArrayList(gestore.elencoDocenti.getDocenti()));
    }
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
       tabella.getSelectionModel().selectedItemProperty().addListener(
       (proprietaOsservata, vecchioDocenteSelezionato, nuovoDocenteSelezionato)->{
           if(nuovoDocenteSelezionato!=null){
               nome.setText(nuovoDocenteSelezionato.getNome());
               cognome.setText(nuovoDocenteSelezionato.getCognome());
               email.setText(nuovoDocenteSelezionato.getEmail());
               //importante: l'email non è modificabile!
               email.setDisable(true);
           }
       }
       );
    }    
    //scelta progettuale: il team di progettisti ha deciso di mantenere due cerca() per la classe Docente distinte.
    /**
     * 
     * @param[in] event 
     */
    @FXML
    private void cerca(ActionEvent event) {
        List<Docente> risultatiCerca=new ArrayList<>();
        try{
            if(identificativo.getText().trim().isEmpty()&&cercaCognome.getText().trim().isEmpty()){
                //importante: se l'utente non inserisce criteri di ricerca, il programma mostra TUTTI i docenti.
                mostraTutti(null);
                return;
            }
            if(!identificativo.getText().trim().isEmpty()){
                risultatiCerca.add(gestore.elencoDocenti.cercaPerEmail(identificativo.getText()));
            } else{
                risultatiCerca=gestore.elencoDocenti.cercaPerCognome(cercaCognome.getText());
            }
        } catch(ElementoNonTrovatoException ex){
        //mostra tabella
        }
        tabella.setItems(FXCollections.observableArrayList(risultatiCerca));
        
    }
    /**
     * @brief Permette di salvare un docente.
     * @param event Evento su cui il listener è in ascolto.
     */
    @FXML
    private void salva(ActionEvent event) {
        if (gestore == null) {
            mostraErrore("Errore interno: gestore docenti non inizializzato.");
            return;
        }
        try{
            Docente selezionato=tabella.getSelectionModel().getSelectedItem();
            if(selezionato==null){
                gestore.elencoDocenti.inserisciDocente(new Docente(nome.getText().trim(), cognome.getText().trim(), email.getText().trim()));
            } else {
                gestore.elencoDocenti.modificaDocente(selezionato.getEmail().trim(),nome.getText().trim(), cognome.getText().trim());
            }
            //popolo la tabella
            mostraTutti(null);
            annulla(null);
        } catch (IllegalArgumentException | ElementoDuplicatoException | ElementoNonTrovatoException ex){
        mostraErrore("Attenzione! I dati inseriti non risultano validi.");}
    }

    
    /**
     * @brief Funzione per eliminare Docenti dall'archivio Docenti.
     * @param event Evento su cui il listener è in ascolto.
     */
    @FXML
    private void elimina(ActionEvent event) {
        Docente d = tabella.getSelectionModel().getSelectedItem();
        if (d == null) return;
        try{
            gestore.verificaEliminabile(d);
            gestore.elencoDocenti.rimuoviDocente(d);
            mostraTutti(null);
            annulla(null);
        } catch (ElementoInUsoException | ElementoNonTrovatoException ex) {
            mostraErrore("Non è stato possibile rimuovere questo docente.");
        }
    }

    /**
     * @brief Funzione per svuotare il form di inserimento/modifica docente.
     * @param event Evento su cui il listener è in ascolto.
     */
    @FXML
    private void annulla(ActionEvent event) {
        tabella.getSelectionModel().clearSelection();
        nome.clear(); cognome.clear(); email.clear();
        email.setDisable(false);
    }
    
}
