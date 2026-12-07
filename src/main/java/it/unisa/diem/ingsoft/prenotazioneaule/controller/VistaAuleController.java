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
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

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
    private TableView<?> tabella;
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

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void cerca(ActionEvent event) {
    }

    @FXML
    private void mostraTutte(ActionEvent event) {
    }


    @FXML
    private void salva(ActionEvent event) {
    }

    @FXML
    private void elimina(ActionEvent event) {
    }

    @FXML
    private void annulla(ActionEvent event) {
    }
    
}
