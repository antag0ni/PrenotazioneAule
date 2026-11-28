/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.ingsoft.prenotazioneaule.model;

import it.unisa.diem.ingsoft.prenotazioneaule.model.Aula;
import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoDuplicatoException;
import java.util.Map;
import java.util.HashMap;

/**
 * @file ElencoAule.java
 * @brief Definisce la classe ElencoAule per la gestione delle aule universitarie.
 */

/**
 * @brief Gestisce la collezione delle aule universitarie registrate nel sistema.
 *
 * Consente l'inserimento, la rimozione e la consultazione del numero totale
 * di aule, garantendo l'univocita' del codice identificativo.
 *
 * @author Gionatan
 */
public class ElencoAule {
    
    /** @brief Mappa delle aule indicizzata per codice identificativo univoco. */
    private final Map<String, Aula> aule;
    
    /**
     * @brief Costruisce un elenco aule vuoto.
     */
    public ElencoAule() {
        aule = new HashMap<>();
    }
    
    /**
     * @brief Inserisce una nuova aula nell'elenco.
     *
     * @param[in] a Aula da inserire.
     * @throws IllegalArgumentException Se l'aula passata e' null.
     * @throws ElementoDuplicatoException Se esiste gia' un'aula con lo stesso codice.
     */
    public void inserisciAula(Aula a) throws ElementoDuplicatoException {
        if (a == null) {
            throw new IllegalArgumentException("L'aula non puo' essere null.");
        }
        String chiave = a.getCodice().trim().toUpperCase();
        if (aule.containsKey(chiave)) {
            throw new ElementoDuplicatoException("Esiste gia' un'aula con codice: " + a.getCodice());
        }
        aule.put(a.getCodice(), a);
    }
    
    /**
     * @brief Rimuove un'aula dall'elenco dato il suo codice identificativo.
     *
     * @param[in] codice Codice univoco dell'aula da rimuovere.
     * @return L'aula rimossa, oppure null se non era presente nell'elenco.
     */
    public Aula rimuoviAula(String codice) {
        return aule.remove(codice);
    }
    
    /**
     * @brief Restituisce il numero totale di aule registrate nell'elenco.
     *
     * @return Numero di aule presenti.
     */
    public int getNumeroAule() {
        return aule.size();
    }
    
    /**
     * @brief Restituisce una rappresentazione testuale dell'intero elenco aule.
     *
     * @return Stringa contenente la descrizione di tutte le aule presenti, una per riga.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Aula a : aule.values()) {
            sb.append(a.toString()).append(System.lineSeparator());
        }
        return sb.toString();
    }
}