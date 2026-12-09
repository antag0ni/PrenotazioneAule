/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.ingsoft.prenotazioneaule.controller;

import it.unisa.diem.ingsoft.prenotazioneaule.model.ElencoAule;
import it.unisa.diem.ingsoft.prenotazioneaule.model.ElencoDocenti;
import it.unisa.diem.ingsoft.prenotazioneaule.model.ElencoPrenotazioni;
import it.unisa.diem.ingsoft.prenotazioneaule.model.GestoreElenchi;
import it.unisa.diem.ingsoft.prenotazioneaule.persistence.GestoreFile;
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
    
    @FXML
    private VistaAuleController auleController;
    @FXML
    private VistaDocentiController docentiController;

    /**
     * Initializes the controller class.
     */
    private GestoreElenchi gestoreElenchi;
    private GestoreFile gestoreFile;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // DA MODIFICARE CON GESTORE FILE
        ElencoAule aule = new ElencoAule();
        ElencoDocenti docenti = new ElencoDocenti();
        ElencoPrenotazioni prenotazioni = new ElencoPrenotazioni();
        
        gestoreElenchi = new GestoreElenchi(aule, docenti, prenotazioni);
        
        auleController.setGestore(gestoreElenchi);
        docentiController.setGestore(gestoreElenchi);
    }    

    @FXML
    private void onSalva(ActionEvent event) {
    }

    @FXML
    private void onEsci(ActionEvent event) {
    }

    
}
