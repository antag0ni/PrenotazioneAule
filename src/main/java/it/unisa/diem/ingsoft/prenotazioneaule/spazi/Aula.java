package it.unisa.diem.ingsoft.prenotazioneaule.spazi;

import java.util.Objects;

/**
 * @file Aula.java
 * @brief Definisce la classe Aula del sistema di prenotazione aule.
 */

/**
 * @brief Rappresenta un'aula prenotabile.
 *
 * Un'aula è identificata da un codice univoco e descritta dalla sua capienza,
 * dall'edificio in cui si trova e dal piano.
 *
 * @author Gionatan
 * 
 */
public class Aula {

    /** @brief Codice identificativo univoco dell'aula. */
    private final String codice;

    /** @brief Numero massimo di posti disponibili. */
    private int capienza;

    /** @brief Nome dell'edificio che ospita l'aula. */
    private String edificio;

    /** @brief Piano dell'edificio in cui si trova l'aula. */
    private int piano;

    /**
     * @brief Costruisce una nuova aula.
     *
     * @param[in] codice   Codice identificativo univoco dell'aula.
     * @param[in] capienza Numero massimo di posti.
     * @param[in] edificio Nome dell'edificio.
     * @param[in] piano    Piano in cui si trova l'aula.
     * @throws IllegalArgumentException Se nome o edificio sono vuoti, oppure se la capienza e' minore o uguale a zero.
     */
    public Aula(String codice, int capienza, String edificio, int piano) {
        
        if (codice == null || codice.trim().isEmpty() || edificio == null || edificio.trim().isEmpty()) {
            throw new IllegalArgumentException("Codice ed edificio dell'aula non possono essere vuoti.");
        }
        if (capienza <= 0) {
            throw new IllegalArgumentException("La capienza dell'aula deve essere maggiore di zero.");
        }
        
        this.codice = codice.trim().toUpperCase();
        this.capienza = capienza;
        this.edificio = edificio.trim();
        this.piano = piano;
    }

    /**
     * @brief Restituisce il codice dell'aula.
     * @return Il codice identificativo univoco.
     */
    public String getCodice() {
        return codice;
    }

    /**
     * @brief Restituisce la capienza dell'aula.
     * @return Il numero massimo di posti.
     */
    public int getCapienza() {
        return capienza;
    }

    /**
     * @brief Restituisce l'edificio dell'aula.
     * @return Il nome dell'edificio.
     */
    public String getEdificio() {
        return edificio;
    }

    /**
     * @brief Restituisce il piano dell'aula.
     * @return Il piano in cui si trova l'aula.
     */
    public int getPiano() {
        return piano;
    }

    /**
     * @brief Imposta la capienza dell'aula.
     * @param[in] capienza Il nuovo numero massimo di posti.
     * @throws IllegalArgumentException Se la capienza e' minore o uguale a zero.
     */
    public void setCapienza(int capienza) {
        if (capienza <= 0 ) {
            throw new IllegalArgumentException("La capienza dell'aula deve essere maggiore di zero.");
        }
        this.capienza = capienza;
    }

    /**
     * @brief Imposta l'edificio dell'aula.
     * @param[in] edificio Il nuovo nome dell'edificio.
     * @throws IllegalArgumentException Se l'edificio e' nullo o vuoto.
     */
    public void setEdificio(String edificio) {
        if (edificio == null || edificio.trim().isEmpty()) {
            throw new IllegalArgumentException("L'edificio non può essere vuoto");
        }
        this.edificio = edificio;
    }

    /**
     * @brief Imposta il piano dell'aula.
     * @param[in] piano Il nuovo piano.
     */
    public void setPiano(int piano) {
        this.piano = piano;
    }

    /**
     * @brief Confronta questa aula con un altro oggetto per verificarne l'uguaglianza.
     *
     * Due aule sono considerate uguali se hanno lo stesso codice identificativo univoco.
     *
     * @param[in] o Oggetto da confrontare con questa aula.
     * @return true se gli oggetti rappresentano la stessa aula (stesso codice), false altrimenti.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (this == null || !(o instanceof Aula)) return false;
        Aula aula = (Aula) o;
        return Objects.equals(codice, aula.codice);
        
    }

    /**
     * @brief Restituisce il codice hash dell'aula.
     *
     * Il valore e' calcolato esclusivamente a partire dal codice univoco dell'aula,
     * coerentemente con il metodo equals(Object).
     *
     * @return Valore hash intero dell'aula.
     */
    @Override
    public int hashCode() {
        return Objects.hash(codice);
    }
    
    /**
     * @brief Restituisce una rappresentazione testuale dell'aula.
     * @return Stringa nel formato "AULA codice: {capienza, edificio, piano}".
     */
    @Override
    public String toString() {
        return String.format("AULA %s: {capienza: %d,  edificio: %s, piano: %d}", codice, capienza, edificio, piano);
    }
}