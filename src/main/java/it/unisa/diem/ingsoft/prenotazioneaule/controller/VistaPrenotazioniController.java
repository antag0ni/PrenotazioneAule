/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.ingsoft.prenotazioneaule.controller;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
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
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author Gionatan
 */
public class VistaPrenotazioniController implements Initializable {

    @FXML
    private ComboBox<?> filtroAula;
    @FXML
    private ComboBox<?> filtroDocente;
    @FXML
    private TableView<?> tabella;
    @FXML
    private TableColumn<?, ?> dataClm;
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
    private DatePicker data;
    @FXML
    private TextField oraInizio;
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
    private void disponibilita(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    "/it/unisa/diem/ingsoft/prenotazioneaule/VistaDisponibilita.fxml"));
            Parent root = loader.load();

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
    }
    
}
