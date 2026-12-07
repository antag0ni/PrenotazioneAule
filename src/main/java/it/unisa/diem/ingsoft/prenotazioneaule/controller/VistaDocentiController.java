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
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 * @author Vincenzo
 */
public class VistaDocentiController implements Initializable {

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
     * @param[in] gestore Il riferimento al GestoreElenchi.
     */
    public void setGestore(GestoreElenchi gestore){
       this.gestore=gestore;
       mostraTutti(null);
    }
    
    /**
     * @brif Inizializza la vista della tabella dei Docenti.
     * @param e Evento.
     */
    @FXML
    private void mostraTutti(ActionEvent e){
        tabella.setItems(FXCollections.observableArrayList(gestore.getElencoDocenti().getDocenti()));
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
            if(!identificativo.getText().trim().isEmpty()){
                risultatiCerca.add(gestore.getElencoDocenti().cercaPerEmail(identificativo.getText()));
            } else{
                risultatiCerca=gestore.getElencoDocenti().cercaPerCognome(cercaCognome.getText());
            }
        } catch(ElementoNonTrovatoException ex){
        //mostra tabella
        }
        tabella.setItems(FXCollections.observableArrayList(risultatiCerca));
        
    }
    /**
     * @brief Permette di salvare un docente.
     * @param event 
     */
    @FXML
    private void salva(ActionEvent event) {
        try{
            Docente selezionato=tabella.getSelectionModel().getSelectedItem();
            if(selezionato==null){
                gestore.inserisciDocente(new Docente(nome.getText(), cognome.getText(), email.getText()));
            } else {
                gestore.modificaDocente(selezionato.getEmail(),nome.getText(), cognome.getText());
            }
            //popolo la tabella
            mostraTutti(null);
            nuovo(null);
        } catch (IllegalArgumentException | ElementoDuplicatoException | ElementoNonTrovatoException ex){}
    }

    @FXML
    private void elimina(ActionEvent event) {
        Docente d = tabella.getSelectionModel().getSelectedItem();
        if (d == null) return;
        try {
            gestore.rimuoviDocente(d);
            mostraTutti(null);
            nuovo(null);
        } catch (ElementoInUsoException ex) {
            new Alert(Alert.AlertType.ERROR,
                "Impossibile eliminare: il docente ha prenotazioni associate.").showAndWait();
        } catch (ElementoNonTrovatoException ex) {
            new Alert(Alert.AlertType.ERROR, "Docente non trovato.").showAndWait();
    }
    }

    @FXML
    private void nuovo(ActionEvent event) {
        tabella.getSelectionModel().clearSelection();
        nome.clear(); cognome.clear(); email.clear();
        email.setDisable(false);
    }
    
}
