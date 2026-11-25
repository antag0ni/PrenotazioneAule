/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.ingsoft.prenotazioneaule.persone;

/**
 *
 * @author Vincenzo
 * 
 * 
 * @brief Rappresenta un docente dell'archivio, identificato univocamente da nome, cognome ed email.
 */
public class Docente {
    private String name;
    private String surname;
    private String email;
    
    /**
     * @brief Costruisce un nuovo docente.
     * @param[in] name    Nome del docente.
     * @param[in] surname Cognome del docente.
     * @param[in] email   E-mail istituzionale univoca.
     */
    public Docente(String name,String surname,String email){
        this.name=name;
        this.surname=surname;
        this.email=email;
    }
    
    /**
     * @brief Imposta il nome del docente.
     * @param[in] name Nuovo nome del docente.
     */
    public void setName(String name){this.name=name;}
    /**
     * @brief Imposta il cognome del docente.
     * @param[in] name Nuovo cognome del docente.
     */
    public void setSurname(String surname){this.surname=surname;}
    /**
     * @brief Imposta l'email del docente.
     * @param[in] name Nuova email del docente.
     */
    public void setEmail(String email){this.email=email;}
    
    /**
     * @brief Restituisce il nome del docente.
     * @return Il nome del docente di interesse.
     */
    public String getName(){return name;}
    /**
     * @brief Restituisce il cognome del docente.
     * @return Il nome del docente di interesse.
     */
    public String getSurname(){return surname;}
    /**
     * @brief Restituisce l'email del docente.
     * @return L'email del docente di interesse.
     */
    public String getEmail(){return email;}
    
    
}
