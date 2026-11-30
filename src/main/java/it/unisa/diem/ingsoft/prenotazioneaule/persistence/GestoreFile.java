/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.ingsoft.prenotazioneaule.persistence;

import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoDuplicatoException;
import it.unisa.diem.ingsoft.prenotazioneaule.model.Aula;
import it.unisa.diem.ingsoft.prenotazioneaule.model.Docente;
import it.unisa.diem.ingsoft.prenotazioneaule.model.ElencoAule;
import it.unisa.diem.ingsoft.prenotazioneaule.model.ElencoDocenti;
import it.unisa.diem.ingsoft.prenotazioneaule.model.ElencoPrenotazioni;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

/**
 *
 * @author Vincenzo
 */
public class GestoreFile {
    /**
     * @brief Elenco delle prenotazioni.
     */
    private ElencoPrenotazioni prenotazioni;
    /**
     * @brief Elenco dei docenti.
     */
    private ElencoDocenti docenti;
    /**
     * @brief Elenco delle aule.
     */
    private ElencoAule aule;
    
    /**
     * @brief Costruttore della classe GestoreFile.
     * @return Un oggetto GestoreFile.
     */
    public GestoreFile(){
        this.aule=new ElencoAule();
        this.prenotazioni=new ElencoPrenotazioni();
        this.docenti=new ElencoDocenti();
    }
    
    /**
     * @brief Costruisce a runtime la collection incapsulata di ElencoDocenti a partire da un file.
     * @param[in] nomefile Nome del file con cui popolare la collection.
     */
    public void popolaDocenti(String nomefile){
        if(nomefile==null) return;
        try(ObjectInputStream ois=new ObjectInputStream(new FileInputStream(nomefile))){
            while(true){
                try{
                    Docente d=(Docente)ois.readObject();
                    docenti.inserisciDocente(d);
                
                } catch(ElementoDuplicatoException|EOFException e){
                    //se trovo una eccezione di end of file smetto di leggere
                    break;
                }
            
            }
        }catch(ClassNotFoundException e){
            System.err.println("Classe Docente " + e.getMessage());
        }catch(IOException e){
            System.err.println("Errore di I/O: "+e.getMessage());
        }
    }
    
    /**
     * @brief Costruisce a runtime la collection incapsulata di ElencoAule a partire da un file.
     * @param[in] nomefile Nome del file con cui popolare la collection.
     */
    public void popolaAule(String nomefile){
        if(nomefile==null) return;
        try(ObjectInputStream ois=new ObjectInputStream(new FileInputStream(nomefile))){
            while(true){
                try{
                    Aula a=(Aula)ois.readObject();
                    aule.inserisciAula(a);
                
                } catch(ElementoDuplicatoException | EOFException e){
                    //se trovo una eccezione di end of file smetto di leggere
                    break;
                }
            
            }
        }catch(ClassNotFoundException e){
            System.err.println("Classe Aula " + e.getMessage());
        }catch(IOException e){
            System.err.println("Errore di I/O: "+e.getMessage());
        }
    }
    
}
