/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.ingsoft.prenotazioneaule.model;

import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoDuplicatoException;
import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoNonTrovatoException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author Vincenzo
 * @brief Gestisce l'archivio dei docenti, garantendone l'univocità tramite
 * e-mail e supportando ricerche, ordinamento e persistenza.
 */
public class ElencoDocenti implements Serializable {

    /**
     * @brief Collection docenti.
     */
    private final Map<String, Docente> elenco;

    /**
     * @brief Costruttore della classe ElencoDocenti.
     */
    public ElencoDocenti() {
        this.elenco = new HashMap<>();
    }

    /**
     * @brief Restituisce la lista completa di tutti i docenti registrati
     * nell'elenco.
     * @return Copia della lista contenente tutti i docenti presenti.
     */
    public List<Docente> getDocenti() {
        return new ArrayList<>(elenco.values());
    }

    /**
     * @brief Inserisce un docente in elenco.
     * @param[in] docente Il docente da inserire.
     */
    //nota: tutti i controlli sulla validità di docente sono nella classe Docente.
    public void inserisciDocente(Docente docente) throws ElementoDuplicatoException {
        if (docente == null) {
            return;
        }
        if (elenco.containsKey(docente.getEmail())) {
            throw new ElementoDuplicatoException();
        }
        elenco.put(docente.getEmail().trim().toLowerCase(), docente);
    }

    /**
     * @brief Aggiorna i dati modificabili (nome, cognome) di un docente
     * esistente.
     *
     * La mail del docente rimane invariata.
     *
     * @param[in] email Codice univoco del docente da modificare.
     * @param[in] nuovoNome Nuovo nome del docente.
     * @param[in] nuovoCognome Nuovo cognome del docente.
     * @throws ElementoNonTrovatoException Se non esiste alcun docente con la
     * mail indicata.
     * @throws IllegalArgumentException Se i nuovi valori non sono validi.
     */
    public void modificaDocente(String email, String nuovoNome, String nuovoCognome)
            throws ElementoNonTrovatoException {
        if (email == null || nuovoNome == null || nuovoCognome == null
        || !Docente.controllaEmail(email.trim())
        || nuovoNome.trim().isEmpty() || nuovoCognome.trim().isEmpty()) {
    throw new IllegalArgumentException("Uno o più parametri non sono validi!");
}
        Docente d=cercaPerEmail(email.trim());//NB: non mi serve la toLowerCase() perchè la regex in controllaEmail() accetta le maiuscole
        d.setCognome(nuovoCognome);
        d.setNome(nuovoNome);
    }

    /**
     * @brief Rimuove un docente dall'elenco
     * @param[in] docente Il docente da rimuovere
     * @throws ElementoNonTrovatoException Se non esiste il docente.
     */
    public void rimuoviDocente(Docente docente) throws ElementoNonTrovatoException {
        if (docente == null) {
            return;
        }
        if (elenco.remove(docente.getEmail()) == null) {
    throw new ElementoNonTrovatoException("Docente non presente in elenco.");
}
    }

    /**
     * @brief Conta il numero di Docenti presenti in elenco.
     * @return Il numero di Docenti in elenco.
     */
    public int getNumeroDocenti() {
        return elenco.size();
    }


    //Funzionalità di ricerca per i Docenti dell'elenco
    /**
     * @brief Ricerca un Docente in base al campo Email.
     * @param[in] email La email del Docente di interesse.
     * @return Il docente di interesse.
     * @throws IllegalArgumentException Se l'email passata come parametro non
     * risulta valida.
     * @throws ElementoNonTrovatoException Se non trova nessun docente per
     * quella email.
     */
    public Docente cercaPerEmail(String email) throws ElementoNonTrovatoException {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("L'e-mail di ricerca non puo' essere vuota.");
        }
        Docente match = elenco.get(email.trim().toLowerCase());
        if (match == null) {
            throw new ElementoNonTrovatoException("Docente non presente in elenco.");
        }
        return match;//nota: questa funzione non ritorna mai null. 
    }

    /**
     * @brief Ricerca tutti i Docenti per un dato cognome.
     * @param[in] cognome Il cognome di interesse.
     * @return La lista di Docenti che soddisfano il criterio di ricerca.
     */
    public List<Docente> cercaPerCognome(String cognome) {
        if (cognome == null || cognome.trim().isEmpty()) {
            return new ArrayList<>();
        }
        String query = cognome.trim().toLowerCase();
        List<Docente> docentiRichiesti = new ArrayList<>();
        for (Docente d : elenco.values()) {
            if (d.getCognome().toLowerCase().contains(query)) {
                docentiRichiesti.add(d);
            }
        }
        return docentiRichiesti;
    }

    /**
     * @brief Ricerca tutti i Docenti per un dato nome.
     * @param[in] nome Il nome di interesse.
     * @return La lista di Docenti che soddisfano il criterio di ricerca.
     */
    public List<Docente> cercaPerNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            return new ArrayList<>();
        }
        String query = nome.trim().toLowerCase();
        List<Docente> docentiRichiesti = new ArrayList<>();
        for (Docente d : elenco.values()) {
            if (d.getNome().toLowerCase().contains(query)) {
                docentiRichiesti.add(d);
            }
        }
        return docentiRichiesti;
    }

    /**
     * @brief Restituisce una rappresentazione testuale dell'intero elenco
     * Docenti.
     *
     * @return Stringa contenente la descrizione di tutte i docenti presenti,
     * uno per riga.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Docente d : elenco.values()) {
            sb.append(d.toString()).append(System.lineSeparator());
        }
        return sb.toString();
    }

}
