/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.ingsoft.prenotazioneaule.model;

import it.unisa.diem.ingsoft.prenotazioneaule.persistence.GestoreFile;

/**
 *
 * @author Vincenzo, Christian
 */
public class GestoreElenchi {

    public ElencoDocenti elencoDocenti;
    public ElencoAule elencoAule;
    public ElencoPrenotazioni elencoPrenotazioni;

    /**
     * @brief Costruttore della classe GestoreElenchi.
     */
    public GestoreElenchi(ElencoAule elencoAule, ElencoDocenti elencoDocenti, ElencoPrenotazioni elencoPrenotazioni) {
        this.elencoDocenti = elencoDocenti;
        this.elencoAule = elencoAule;
        this.elencoPrenotazioni = elencoPrenotazioni;
    }

    public boolean isAssociata(Aula a) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
}
