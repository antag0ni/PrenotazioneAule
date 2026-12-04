package it.unisa.diem.ingsoft.prenotazioneaule.model;

import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoDuplicatoException;
import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoNonTrovatoException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.Locale;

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
public class ElencoAule implements Serializable {
    
    /** @brief Versione di serializzazione della classe. */
    private static final long serialVersionUID = 1L;
    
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
        String chiave = a.getCodice();
        if (aule.containsKey(chiave)) {
            throw new ElementoDuplicatoException("Esiste gia' un'aula con codice: " + chiave);
        }
        aule.put(chiave, a);
    }
    
    /**
     * @brief Aggiorna i dati modificabili (nome, edificio, piano, capienza) di un'aula esistente.
     *
     * Il codice identificativo univoco dell'aula rimane invariato.
     *
     * @param[in] codice         Codice univoco dell'aula da modificare.
     * @param[in] nuovoNome      Nuovo nome dell'aula.
     * @param[in] nuovoEdificio  Nuovo edificio dell'aula.
     * @param[in] nuovoPiano     Nuovo piano dell'aula.
     * @param[in] nuovaCapienza  Nuova capienza massima dell'aula.
     * @throws ElementoNonTrovatoException Se non esiste alcuna aula con il codice indicato.
     * @throws IllegalArgumentException Se i nuovi valori non sono validi.
     */
    public void modificaAula(String codice, String nuovoNome, String nuovoEdificio, int nuovoPiano, int nuovaCapienza) 
            throws ElementoNonTrovatoException {
        Aula trovata = cercaPerCodice(codice);
        if (trovata == null) {
            throw new ElementoNonTrovatoException("Nessuna aula trovata con codice: " + codice);
        }
        if (nuovoNome == null || nuovoNome.trim().isEmpty() || nuovoEdificio == null || nuovoEdificio.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome ed edificio dell'aula non possono essere vuoti.");
        }
        if (nuovaCapienza <= 0) {
            throw new IllegalArgumentException("La capienza dell'aula deve essere maggiore di zero.");
        }
        trovata.setNome(nuovoNome.trim());
        trovata.setEdificio(nuovoEdificio.trim());
        trovata.setPiano(nuovoPiano);
        trovata.setCapienza(nuovaCapienza);
    }
  
    /**
     * @brief Rimuove un'aula dall'elenco dato il suo codice identificativo.
     *
     * @param[in] codice Codice univoco dell'aula da rimuovere (non sensibile a spazi e maiuscole).
     * @return L'aula rimossa.
     * @throws ElementoNonTrovatoException Se non esiste alcuna aula con il codice indicato.
     */
    public Aula rimuoviAula(String codice) throws ElementoNonTrovatoException {
        Aula trovata = cercaPerCodice(codice);
        if (trovata == null) {
            throw new ElementoNonTrovatoException("Nessuna aula trovata con codice: " + codice);
        }
        aule.remove(normalizzaCodice(codice));
        return trovata;
    }
    
    /**
     * @brief Cerca un'aula tramite il suo codice identificativo univoco.
     *
     * @param[in] codice Codice univoco dell'aula.
     * @return L'istanza di Aula corrispondente, oppure null se non trovata.
     */
    public Aula cercaPerCodice(String codice) {
        if (codice == null || normalizzaCodice(codice).isEmpty()) {
            return null;
        }
        return aule.get(normalizzaCodice(codice));
    }
    
    /**
     * @brief Cerca un'aula tramite il suo nome.
     *
     * @param[in] nome Nome dell'aula.
     * @return L'istanza dell' Aula corrispondente, oppure null se non trovata.
     */
    public Aula cercaPerNome(String nome) {
        // TO DO
        return null;
    }
    
    /**
     * @brief Cerca le aule con la capienza maggiore o uguale di una capienza minima.
     *
     * @param[in] capienzaMinima Capienza minima dell'aula richiesta.
     * @return List delle aule con capienza maggiore o uguale a capienzaMinima, oppure null se non trovata.
     */
    public List<Aula> cercaPerCapienzaMinima(int capienzaMinima) {
        // TO DO
        return null;
    }
    
    /**
     * @brief Restituisce la lista completa delle aule registrate nell'elenco.
     *
     * @return Copia della lista contenente tutte le aule presenti.
     */
    public List<Aula> getAule() {
        return new ArrayList<>(aule.values());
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
     * @brief Normalizza il codice dell'aula rimuovendo spazi superflui e convertendo in maiuscolo.
     *
     * @param[in] codice Codice da normalizzare.
     * @return Codice normalizzato.
     */
    private String normalizzaCodice(String codice) {
        return codice.trim().toUpperCase(Locale.ROOT);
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