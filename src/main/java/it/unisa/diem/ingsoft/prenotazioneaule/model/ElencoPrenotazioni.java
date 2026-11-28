/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package it.unisa.diem.ingsoft.prenotazioneaule.model;

import java.util.ArrayList;

/**
 *
 * @author andre
 */
public class ElencoPrenotazioni {
    /**
     * @brief struttura dati contente un elenco prenotazioni
     */
    private final ArrayList<Prenotazione> elencoPrenotazioni;
    
    /**
     * @brief costruisce un nuovo elenco di prenotazioni
     */
    public ElencoPrenotazioni(){
        this.elencoPrenotazioni= new ArrayList<>();
    }
    
    /**
     * @brief imposta un ArrayList ottenuto in input da utilizzare come elenco prenotazioni
     * @param[in] elencoPrenotazioni Nuovo elenco prenotazioni.
     */
    public ArrayList getElencoPrenotazioni(ArrayList<Prenotazione> elencoPrenotazioni){
        return elencoPrenotazioni;
    }
    
    /**
     * @brief restituisce l'ArrayList contenente l'elenco delle prenotazioni
     * @return Elenco prenotazioni
     */
    public ArrayList getElencoPrenotazioni(){
        return elencoPrenotazioni;
    }
    
    /**
     * @brief aggiunge una nuova prenotazione ricevuta da parametro e ritorna l'esito dell'operazione
     * @param[in] prenotazione Nuova da inserire
     * @return esito operazione di inserimento
     */
    public boolean aggiungiPrenotazione(Prenotazione prenotazione){
        return elencoPrenotazioni.add(prenotazione);
    }
    
    /**
     * @brief rimuove un aula ricevuta da parametro e ritorna l'esito dell'operazione
     * @param[in] prenotazione Da rimuovere
     * @return esito operazione di rimozione
     */
    public boolean rimuoviPrenotazione(Prenotazione prenotazione){
        return elencoPrenotazioni.remove(prenotazione);
    }
    
    /**
     * @brief ritorna il numero di prenotazioni presenti in elenco
     * @return size di elencoPrenotazioni
     */
    public int getNumeroPrenotazioni(){
        return elencoPrenotazioni.size();
    }
    
    /**
     * @brief Restituisce una rappresentazione testuale dell'intero elenco prenotazioni.
     * @return Stringa contenente la descrizione di tutte le prenotazioni presenti, una per riga.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Prenotazione p : elencoPrenotazioni) {
            sb.append(p.toString()).append(System.lineSeparator());
        }
        return sb.toString();
    }
    
}
