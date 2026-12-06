/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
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
 * @author andre
 */
public class VistaDocentiController implements Initializable {

    @FXML
    private TextField cercaCognome;
    @FXML
    private TextField identificativo;
    @FXML
    private TableView<?> tabella;
    @FXML
    private TextField nome;
    @FXML
    private TextField cognome;
    @FXML
    private TextField email;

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
    private void mostraTutti(ActionEvent event) {
    }

    @FXML
    private void nuovo(ActionEvent event) {
    }

    @FXML
    private void salva(ActionEvent event) {
    }

    @FXML
    private void elimina(ActionEvent event) {
    }
    
}
