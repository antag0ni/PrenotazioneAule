/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.ingsoft.prenotazioneaule.model;

import it.unisa.diem.ingsoft.prenotazioneaule.persistence.GestoreFile;

/**
 *
 * @author Vincenzo
 */
public class GestoreElenchi {
    private ElencoDocenti docenti;
    private ElencoAule aule;
    private ElencoPrenotazioni prenotazioni;
    
    /**
     * @brief Costruttore della classe GestoreElenchi.
     */
    public GestoreElenchi(){
        this.docenti=new ElencoDocenti();
        this.aule=new ElencoAule();
        this.prenotazioni=new ElencoPrenotazioni();
    }
    
    /**
     * @brief Costruttore della classe GestoreElenchi.
     */
    public GestoreElenchi(String nomefile){
        this.docenti=GestoreFile.leggiDocenti(nomefile);
        this.aule=GestoreFile.leggiAule(nomefile);
        this.prenotazioni=GestoreFile.leggiPrenotazioni(nomefile);
    }
    
    /**
     * @brief Rimuove un docente e le relative prenotazioni.
     * @param[in] docente Docente da rimuovere.
     */
    public void rimuoviDocente(Docente docente){
    //todo
    }
    
    /**
     * @brief Rimuove un'aula e le relative prenotazioni.
     * @param[in] aula Aula da rimuovere.
     */
    public void rimuoviAula(Aula aula){
    
    }
    
}
