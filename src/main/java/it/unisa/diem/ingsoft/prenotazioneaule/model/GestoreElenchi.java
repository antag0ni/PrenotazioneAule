/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.ingsoft.prenotazioneaule.model;

import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoDuplicatoException;
import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoNonTrovatoException;
import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.SovrapposizioneException;
import it.unisa.diem.ingsoft.prenotazioneaule.persistence.GestoreFile;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 *
 * @author Vincenzo
 */
public class GestoreElenchi {
    private ElencoDocenti docenti;
    private ElencoAule aule;
    private ElencoPrenotazioni prenotazioni;
    
    /**
     * @brief Costruttore della classe GestoreElenchi.
     */
    public GestoreElenchi(){
        this.docenti=new ElencoDocenti();
        this.aule=new ElencoAule();
        this.prenotazioni=new ElencoPrenotazioni();
    }
    
    /**
     * @brief Costruttore della classe GestoreElenchi.
     */
    public GestoreElenchi(String nomefile){
        this.docenti=GestoreFile.leggiDocenti(nomefile);
        this.aule=GestoreFile.leggiAule(nomefile);
        this.prenotazioni=GestoreFile.leggiPrenotazioni(nomefile);
    }
    
    /**
     * @brief Inserisce una prenotazione in elenco.
     * @param[in] prenotazione La prenotazione da inserire.
     */
    public void inserisciPrenotazione(Prenotazione prenotazione){
        //todo
    }
    /**
     * @brief Aggiorna i dati modificabili di una prenotazione esistente.
     *
     * La prenotazione da modificare viene identificata tramite l'oggetto
     * passato. Tutti i suoi attributi vengono sostituiti con i nuovi valori.
     *
     * @param[in] prenotazione Prenotazione esistente da modificare.
     * @param[in] nuovaDataInizio Nuova data di inizio della prenotazione.
     * @param[in] nuovaDataFine Nuova data di fine della prenotazione.
     * @param[in] nuovaOraInizio Nuovo orario di inizio.
     * @param[in] nuovaOraFine Nuovo orario di fine.
     * @param[in] nuovaRicorrente true se la prenotazione è ricorrente, false
     * altrimenti.
     * @param[in] nuovaAula Nuova aula associata alla prenotazione.
     * @param[in] nuovoDocente Nuovo docente associato alla prenotazione.
     * @param[in] nuovoTipoAttivita Nuovo tipo di attività svolta.
     * @throws ElementoNonTrovatoException Se la prenotazione indicata non
     * esiste.
     * @throws IllegalArgumentException Se i nuovi valori non sono validi (ad
     * esempio dataFine precedente a dataInizio, oraFine precedente a oraInizio,
     * oppure valori null o tipo di attività vuoto).
     * @throws SovrapposizioneException Se esiste gia' una prenotazione nella fascia oraria.
     */
    public void modificaPrenotazione(Prenotazione prenotazione,
            LocalDate nuovaDataInizio, LocalDate nuovaDataFine,
            LocalTime nuovaOraInizio, LocalTime nuovaOraFine, Aula nuovaAula, Docente nuovoDocente,
            String nuovoTipoAttivita)
            throws ElementoDuplicatoException, SovrapposizioneException {
        // TO-DO
    }
    /**
     * @brief Rimuove una prenotazione dall'elenco.
     * @param[in] prenotazione Prenotazione da rimuovere.
     * @throws ElementoNonTrovatoException Se la prenotazione indicata non
     * esiste.
     */
    public void rimuoviPrenotazione(Prenotazione prenotazione) throws ElementoNonTrovatoException {
        //todo
    }
    
    /**
     * @brief Inserisce un docente in elenco.
     * @param[in] docente Il docente da inserire.
     */
    public void inserisciDocente(Docente docente) throws ElementoDuplicatoException {
        //todo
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
        //todo
    }
    /**
     * @brief Rimuove un docente e le relative prenotazioni.
     * @param[in] docente Docente da rimuovere.
     */
    public void rimuoviDocente(Docente docente){
        //todo
    }
    /**
     * @brief Inserisce una nuova aula nell'elenco.
     *
     * @param[in] a Aula da inserire.
     * @throws IllegalArgumentException Se l'aula passata e' null.
     * @throws ElementoDuplicatoException Se esiste gia' un'aula con lo stesso codice.
     */
    public void inserisciAula(Aula a) throws ElementoDuplicatoException {
        //todo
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
        //todo
    
    }
    /**
     * @brief Rimuove un'aula e le relative prenotazioni.
     * @param[in] aula Aula da rimuovere.
     */
    public void rimuoviAula(Aula aula){
        //todo
    }
    
}
