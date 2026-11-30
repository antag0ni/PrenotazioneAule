/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.ingsoft.prenotazioneaule.model;

import java.io.Serializable;
import java.util.Objects;

/**
 * @author Vincenzo
 * 
 * @brief Rappresenta un docente dell'archivio, identificato univocamente da nome, cognome ed email.
 */
public class Docente implements Serializable{
        
    private static final long serialVersionUID=1L;
    /**
     * @brief Nome del docente.
     */
    private String nome;
    /**
     * @brief Cognome del docente.
     */
    private String cognome;
    /**
     * @brief Email del docente.
     */
    private String email;
    
    /**
     * @brief Costruisce un nuovo docente.
     * @param[in] nome    Nome del docente.
     * @param[in] cognome Cognome del docente.
     * @param[in] email   E-mail istituzionale univoca.
     */
    public Docente(String nome, String cognome, String email) {
        
        if(nome==null||cognome==null||email==null||
           nome.trim().isEmpty()||cognome.trim().isEmpty()||email.trim().isEmpty()) 
            throw new IllegalArgumentException("I dati del docente non possono essere vuoti.");
        if(!controllaEmail(email.trim()))throw new IllegalArgumentException("L'Email inserita non è valida.");
        this.nome = nome.trim();
        this.cognome = cognome.trim();
        this.email = email.trim().toLowerCase();
        
    }
    
    /**
     * @brief Imposta il nome del docente.
     * @param[in] nome Nuovo nome del docente.
     */
    public void setNome(String nome) { 
            if (nome == null || nome.trim().isEmpty()) throw new IllegalArgumentException("Il nome del docente non puo' essere vuoto.");
            this.nome = nome.trim();
    }

    /**
     * @brief Imposta il cognome del docente.
     * @param[in] cognome Nuovo cognome del docente.
     */
    public void setCognome(String cognome) {
        if (cognome == null || cognome.trim().isEmpty()) throw new IllegalArgumentException("Il cognome del docente non puo' essere vuoto.");
        this.cognome = cognome.trim(); 
    }

    /**
     * @brief Imposta l'email del docente.
     * @param[in] email Nuova email del docente.
     */
    public void setEmail(String email) { 
        if(email==null||!controllaEmail(email.trim())||email.trim().isEmpty()) throw new IllegalArgumentException("L'Email inserita non è valida.");
        this.email = email.trim().toLowerCase();     
    }
    
    /**
     * @brief Restituisce il nome del docente.
     * @return Il nome del docente di interesse.
     */
    public String getNome() { 
        return nome; 
    }

    /**
     * @brief Restituisce il cognome del docente.
     * @return Il cognome del docente di interesse.
     */
    public String getCognome() { 
        return cognome; 
    }
    
    /**
     * @brief Restituisce l'email del docente.
     * @return L'email del docente di interesse.
     */
    public String getEmail() { 
        return email; 
    }
    /**
     * @brief Controlla che la mail del docente sia valida mediante il metodo matches e un'espressione regolare.
     * @param[in] email La email da controllare.
     * @return True se la mail è valida. False altrimenti.
     */
    public static boolean controllaEmail(String email){
        if(email==null||email.trim().isEmpty()) return false;
        return email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");  
    }
    /**
     * @brief Sovrascrittura del metodo toString() per la classe Docente.
     * @return Una stringa descrittiva.
     */
    @Override
    public String toString(){
        StringBuilder sb=new StringBuilder();
        sb.append("Docente: "+nome+" "+cognome+" Email docente: "+email+"\n");
        return sb.toString();
    }
    
    /**
     * @brief Sovrascrittura del metodo equals() per la classe Docente.
     * @param[in] obj L'oggetto da confrontare con questo docente.
     * @return True se obj è di classe Docente e verifica la relazione di uguaglianza, false altrimenti.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Docente altro = (Docente) obj;
        return Objects.equals(email, altro.email);
    }
    /**
     * @brief Sovrascrittura del metodo hashCode() per la classe Docente (sull'attributo email).
     * @return Il codice di hash.
     */
    @Override
    public int hashCode() {
        return Objects.hash(email);
    }
}