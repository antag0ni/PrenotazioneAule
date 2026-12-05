package it.unisa.diem.ingsoft.prenotazioneaule.model;

import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoDuplicatoException;
import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoNonTrovatoException;
import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.SovrapposizioneException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * @brief Classe che rappresenta un elenco di prenotazioni.
 */
public class ElencoPrenotazioni {

    /**
     * @brief Elenco delle prenotazioni memorizzate.
     */
    private final ArrayList<Prenotazione> elencoPrenotazioni;

    /**
     * @brief Costruisce un nuovo elenco di prenotazioni vuoto.
     */
    public ElencoPrenotazioni() {
        this.elencoPrenotazioni = new ArrayList<>();
    }

    /**
     * @brief Restituisce una copia dell'elenco delle prenotazioni.
     * @return Copia dell'elenco delle prenotazioni.
     */
    public ArrayList<Prenotazione> getElencoPrenotazioni() {
        return new ArrayList<>(elencoPrenotazioni);
    }

    /**
     * @brief Aggiunge una prenotazione all'elenco.
     * @param[in] prenotazione Prenotazione da aggiungere.
     * @throws ElementoDuplicatoException Se esiste gia' una prenotazione.
     * @throws SovrapposizioneException Se esiste gia' una prenotazione nella fascia oraria di una delle occorrenze.
     */
    public void inserisciPrenotazione(Prenotazione prenotazione) throws 
            ElementoDuplicatoException, SovrapposizioneException {
        //TODO
        
    }
    
    /**
     * @brief Aggiunge una serie di prenotazioni all'elenco.
     * @param[in] prenotazione Prenotazione da aggiungere.
     * @param[in] numeroRicorrenze Numero di occorrenze della prenotazione ricorrente.
     * @throws SovrapposizioneException Se esiste gia' una prenotazione nella fascia oraria di una delle occorrenze.
     * @throws ElementoDuplicatoException Se esiste gia' una prenotazione identica nella fascia oraria di una delle occorrenze.
     */
    public void inserisciPrenotazione(Prenotazione prenotazione, int numeroRicorrenze) throws
            ElementoDuplicatoException, SovrapposizioneException{
        //TODO: overload di inserisci prenotazione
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
     * @return true se la rimozione ha avuto successo, false altrimenti.
     */
    public boolean rimuoviPrenotazione(Prenotazione prenotazione) throws ElementoNonTrovatoException {
        return elencoPrenotazioni.remove(prenotazione);
    }

    /**
     * @brief Restituisce il numero di prenotazioni presenti nell'elenco.
     * @return Numero di prenotazioni.
     */
    public int getNumeroPrenotazioni() {
        return elencoPrenotazioni.size();
    }

    /**
     * @brief Cerca una prenotazione specifica.
     *
     * La ricerca avviene confrontando i dati identificativi della prenotazione
     * (aula, data e fascia oraria).
     *
     * @param[in] aula Aula della prenotazione cercata.
     * @param[in] data Data della prenotazione cercata.
     * @param[in] oraInizio Orario di inizio della prenotazione cercata.
     * @return La prenotazione corrispondente ai criteri indicati.
     * @throws ElementoNonTrovatoException Se non esiste alcuna prenotazione
     * corrispondente ai criteri indicati.
     * @throws IllegalArgumentException Se uno dei parametri è null.
     */
    public Prenotazione cercaPrenotazione(Aula aula, LocalDate data,
            LocalTime oraInizio)
            throws ElementoNonTrovatoException {
        // TO-DO
        
        return null;
    }

    /**
     * @brief Cerca tutte le prenotazioni associate a un docente.
     *
     * @param[in] docente Docente di cui si vogliono ottenere le prenotazioni.
     * @return Lista delle prenotazioni del docente indicato. La lista è vuota
     * se il docente non ha alcuna prenotazione.
     * @throws ElementoNonTrovatoException Se il docente indicato non esiste.
     * @throws IllegalArgumentException Se il docente è null.
     */
    public List<Prenotazione> cercaPerDocente(Docente docente)
            throws ElementoNonTrovatoException {
        // TO-DO
        if(docente==null||docente.controllaEmail(docente.getEmail())){
            throw new IllegalArgumentException();
        }
        ArrayList<Prenotazione> prenotazioni=new ArrayList<>();
        boolean flag=false;
        for(Prenotazione p: elencoPrenotazioni){
            if(p.getDocente().equals(docente)){ 
                prenotazioni.add(p);
                flag=true;
            }
        }
        if(flag)return prenotazioni;
        throw new ElementoNonTrovatoException();
    }

    /**
     * @brief Cerca tutte le prenotazioni associate a un'aula.
     *
     * @param[in] aula Aula di cui si vogliono ottenere le prenotazioni.
     * @return Lista delle prenotazioni dell'aula indicata. La lista è vuota se
     * l'aula non ha alcuna prenotazione.
     * @throws ElementoNonTrovatoException Se l'aula indicata non esiste.
     * @throws IllegalArgumentException Se l'aula è null.
     */
    public List<Prenotazione> cercaPerAula(Aula aula)
            throws ElementoNonTrovatoException {
        // TO-DO
        return null;
    }

    /**
     * @brief Restituisce una rappresentazione testuale dell'elenco.
     * @return Stringa contenente la descrizione delle prenotazioni, ciascuna su
     * una riga separata.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        for (Prenotazione p : elencoPrenotazioni) {
            sb.append(p).append(System.lineSeparator());
        }

        return sb.toString();
    }
}
