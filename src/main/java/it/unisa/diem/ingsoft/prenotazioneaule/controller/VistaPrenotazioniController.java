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
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 * @author andre
 */
public class VistaPrenotazioniController implements Initializable {

    @FXML
    private ComboBox<?> filtroAula;
    @FXML
    private ComboBox<?> filtroDocente;
    @FXML
    private TableView<?> tabella;
    @FXML
    private TableColumn<?, ?> inizioClm;
    @FXML
    private TableColumn<?, ?> fineClm;
    @FXML
    private TableColumn<?, ?> aulaClm;
    @FXML
    private TableColumn<?, ?> docenteClm;
    @FXML
    private Button future;
    @FXML
    private ComboBox<?> aula;
    @FXML
    private ComboBox<?> docente;
    @FXML
    private TextField tipo;
    @FXML
    private TextField titolo;
    @FXML
    private DatePicker dataInizio;
    @FXML
    private TextField oraInizio;
    @FXML
    private DatePicker dataFine;
    @FXML
    private TextField oraFine;
    @FXML
    private CheckBox settimanale;
    @FXML
    private DatePicker termine;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void aggiornaElenco(ActionEvent event) {
    }

    @FXML
    private void rimuoviFiltri(ActionEvent event) {
    }

    @FXML
    private void cancellaSingola(ActionEvent event) {
    }

    @FXML
    private void cancellaFuture(ActionEvent event) {
    }

    @FXML
    private void cambiaRicorrenza(ActionEvent event) {
    }

    @FXML
    private void salva(ActionEvent event) {
    }

    @FXML
    private void pulisci(ActionEvent event) {
    }

    @FXML
    private void disponibilita(ActionEvent event) {
    }
    
}
