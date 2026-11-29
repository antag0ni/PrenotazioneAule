/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.ingsoft.prenotazioneaule.model;
import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoNonTrovatoException;
import java.io.BufferedReader;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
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
     * @brief Conta il numero di Docenti presenti in elenco.
     * @return Il numero di Docenti in elenco.
     */
    public int getNumeroDocenti(){
        return elenco.size();
    }
    
    /**
     * @brief Svuota la struttura dati elenco.
     */
    public void svuota(){
        elenco.clear();
    }
    
    /**
     * @brief Costruisce a runtime la collection elenco a partire da un file.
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
    
    /**
     * @brief Salva la collection incapsulata su un file.
     * @param[in] nomefile Il nome del file di destinazione.
     */
    public void salvaSuFile(String nomefile){
        if(nomefile==null) return;
        try(ObjectOutputStream oos=new ObjectOutputStream(new FileOutputStream(nomefile))){
            //salvo ogni elemento della mappa
            for(Docente d:elenco.values()){
                oos.writeObject(d);
            }
        } catch(IOException ex){
            System.err.println("Errore durante il salvataggio: "+ex.getMessage());
        }
    }
    
    /**
     * @brief Restituisce una vista non modificabile dell'elenco Docenti incapsulato.
     * @return La suddetta vista.
     */
    public Collection<Docente> getElenco(){
        return Collections.unmodifiableCollection(elenco.values());
    }
    
    //Funzionalità di ricerca per i Docenti dell'elenco
    
    /**
     * @brief Ricerca un Docente in base al campo Email.
     * @param[in] email La email del Docente di interesse.
     * @return Il docente di interesse.
     * @throws IllegalArgumentException Se l'email passata come parametro non risulta valida.
     * @throws ElementoNonTrovatoException Se non trova nessun docente per quella email.
     */
    public Docente ricercaPerEmail(String email) throws ElementoNonTrovatoException{
        if(email==null||email.trim().isEmpty()) throw new IllegalArgumentException("L'e-mail di ricerca non puo' essere vuota.");
        Docente match=elenco.get(email.trim().toLowerCase());
        if(match==null) throw new ElementoNonTrovatoException("Docente non presente in elenco.");
        return match;//nota: questa funzione non ritorna mai null. 
    }
    
    /**
     * @brief Ricerca tutti i Docenti per un dato cognome.
     * @param[in] cognome Il cognome di interesse.
     * @return La lista di Docenti che soddisfano il criterio di ricerca.
     */
    public List<Docente> ricercaPerCognome(String cognome){
        if(cognome==null||cognome.trim().isEmpty()) return new ArrayList<>();
        String query=cognome.trim().toLowerCase();
        List<Docente> docentiRichiesti=new ArrayList<>();
        for(Docente d: elenco.values()){
            if(d.getCognome().toLowerCase().contains(query)) docentiRichiesti.add(d);
        }
        return docentiRichiesti;
    }
    
    /**
     * @brief Ricerca tutti i Docenti per un dato nome.
     * @param[in] nome Il nome di interesse.
     * @return La lista di Docenti che soddisfano il criterio di ricerca.
     */
    public List<Docente> ricercaPerNome(String nome){
        if(nome==null||nome.trim().isEmpty()) return new ArrayList<>();
        String query=nome.trim().toLowerCase();
        List<Docente> docentiRichiesti=new ArrayList<>();
        for(Docente d: elenco.values()){
            if(d.getNome().toLowerCase().contains(query)) docentiRichiesti.add(d);
        }
        return docentiRichiesti;
    }
    
    //Gestione Import/Export csv?
   
}
