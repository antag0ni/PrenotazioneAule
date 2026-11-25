/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.ingsoft.prenotazioneaule.spazi;

/**
 *
 * @author Vincenzo
 */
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
 * @brief Rappresenta un'aula dell'archivio, identificata univocamente da capienza, edificio e piano.
 */
public class Aula {
    private String nome;
    private int capienza;
    private int piano;
    private String edificio;
    
    
    /**
     * @brief Costruisce una nuova aula.
     * @param[in] nome    Nome dell'aula.
     * @param[in] capienza Capienza dell'aula.
     * @param[in] piano   Nome del piano.
     * @param[in] edificio Nome dell'edificio.
     */
    public Aula(String nome,int capienza, int piano, String edificio){
        this.nome=nome;
        this.capienza=capienza;
        this.piano=piano;
        this.edificio=edificio;
    }
    
    /**
     * @brief Imposta il nome dell'aula.
     * @param[in] nome Nuovo nome dell'aula.
     */
    public void setNome(String nome){this.nome=nome;}
    /**
     * @brief Imposta la capienza dell'aula.
     * @param[in] capienza Nuova capienza dell'aula.
     */
    public void setCapienza(int capienza){this.capienza=capienza;}
    /**
     * @brief Imposta il piano dell'aula.
     * @param[in] piano Nuovo piano dell'aula.
     */
    public void setPiano(int piano){this.piano=piano;}
    /**
     * @brief Imposta l'edificio dell'aula.
     * @param[in] edificio Nuovo piano dell'aula.
     */
    public void setEdificio(String edificio){this.edificio=edificio;}
    /**
     * @brief Restituisce il nome dell'aula.
     * @return Il nome dell'aula di interesse.
     */
    public String getNome(){return nome;}
    /**
     * @brief Restituisce la capienza dell'aula.
     * @return La capienza dell'aula di interesse.
     */
    public int getCapienza(){return capienza;}
    /**
     * @brief Restituisce il piano ove è ubicata l'aula.
     * @return Il piano dell'aula di interesse.
     */
    public int getPiano(){return piano;}
    /**
     * @brief Restituisce l'edificio ove è ubicata l'aula.
     * @return L'edificio dell'aula di interesse.
     */
    public String getEdificio(){return edificio;}
    
}

