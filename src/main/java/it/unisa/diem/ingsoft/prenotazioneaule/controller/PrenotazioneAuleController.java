/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.ingsoft.prenotazioneaule.controller;

import java.net.URL;
import java.util.ResourceBundle;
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

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void onSalva(ActionEvent event) {
    }

    @FXML
    private void onEsci(ActionEvent event) {
    }

    
}
