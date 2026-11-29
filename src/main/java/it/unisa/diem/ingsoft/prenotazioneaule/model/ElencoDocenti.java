/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.ingsoft.prenotazioneaule.model;
import java.io.BufferedReader;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
/**
 * @author Vincenzo
 * @brief Gestisce l'archivio dei docenti, garantendone l'univocità tramite e-mail e supportando ricerche, ordinamento e persistenza.
 */
public class ElencoDocenti {
    
    /**
     * @brief Collection docenti.
     */
    private final Map<String,Docente> elenco;
    
    /**
     * @brief Costruttore della classe ElencoDocenti.
     */
    public ElencoDocenti(){
        this.elenco=new HashMap<>();
    }
    
    /**
     * @brief Inserisce un docente in elenco.
     * @param[in] docente Il docente da inserire.
     */
    //nota: tutti i controlli sulla validità di docente sono nella classe Docente.
    public void aggiungiDocente(Docente docente){
        if(docente==null) return;
        elenco.put(docente.getEmail(), docente);
    }
    /**
     * @brief Rimuove un docente dall'elenco
     * @param[in] docente Il docente da rimuovere
     */
    public void rimuoviDocente(Docente docente){
        if(docente==null) return;
        elenco.remove(docente.getEmail());
    }
    /**
     * @brief Costruisce a runtime la collection Docenti.
     * @param[in] nomefile Nome del file con cui popolare la collection.
     */
    public void popolaDocenti(String nomefile){
        if(nomefile==null) return;
        try(ObjectInputStream ois=new ObjectInputStream(new FileInputStream(nomefile))){
            while(true){
                try{
                    Docente d=(Docente)ois.readObject();
                    elenco.put(d.getEmail(),d);
                
                } catch(EOFException e){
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
    
}
