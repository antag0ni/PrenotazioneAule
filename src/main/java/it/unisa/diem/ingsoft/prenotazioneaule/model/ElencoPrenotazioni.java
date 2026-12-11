package it.unisa.diem.ingsoft.prenotazioneaule.model;

import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoDuplicatoException;
import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoInUsoException;
import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoNonTrovatoException;
import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.SovrapposizioneException;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author Andrea
 */

/**
 * @brief Classe che rappresenta un elenco di prenotazioni.
 */
public class ElencoPrenotazioni implements Serializable {
    private static final long serialVersionUID = 1L;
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
    
    public ElencoPrenotazioni(ElencoPrenotazioni elenco) {

        if (elenco == null) {
            throw new IllegalArgumentException(
                "L'elenco non può essere null!"
            );
        }

        this.elencoPrenotazioni = new ArrayList<>(
            elenco.elencoPrenotazioni
        );
    }

    /**
     * @brief Restituisce un riferimento dell'elenco delle prenotazioni.
     * @return Riferimento elenco prenotazioni.
     */
    public ArrayList<Prenotazione> getElencoPrenotazioni() {
        return elencoPrenotazioni;
    }

    /**
     * @brief Aggiunge una prenotazione all'elenco.
     * @param[in] prenotazione Prenotazione da aggiungere.
     * @throws ElementoDuplicatoException Se esiste gia' una prenotazione.
     * @throws SovrapposizioneException Se esiste gia' una prenotazione nella fascia oraria di una delle occorrenze.
     * @throws ElementoInUsoException Se esiste già una prenotazione a nome del Docente nella fascia oraria.
     */
    public void inserisciPrenotazione(Prenotazione prenotazione) throws 
            ElementoDuplicatoException, SovrapposizioneException, ElementoInUsoException {
        
        // #CONTROLLO IAExc
        if(prenotazione == null) 
            throw new IllegalArgumentException(
                "La prenotazione non può essere null!"
            );
        
        // #CONTROLLO DUPLICATO
        if(elencoPrenotazioni.contains(prenotazione))
            throw new ElementoDuplicatoException(
                "Prenotazione già esistente!"
            );
        
        // #CONTROLLO SOVRAPPOSIZIONE
        if(esisteSovrapposizione(prenotazione))
            throw new SovrapposizioneException(
                "Esiste già una prenotazione in questo intervallo orario!"
            );
        // #CONTROLLO DOCENTE
        this.verificaSovrapposizioneDocente(prenotazione);
        
        // CONTROLLI PASSATI, SI PROSEGUE ALL'AGGIUNTA
        elencoPrenotazioni.add(prenotazione);
        //JUNIT DA IMPLEMENTARE!!
    }
    
    /**
     * @brief Verifica la sovrapposizione oraria di una prenotazione rispetto a una prenotazione presente in elenco
     * @param[in] prenotazione Prenotazione da verificare
     * @return true se c'è una sovrapposizione, false altrimenti
     */
    private boolean esisteSovrapposizione(Prenotazione prenotazione){
        
        return elencoPrenotazioni.stream().anyMatch(p -> p.getAula().equals(prenotazione.getAula()) && p.getData().equals(prenotazione.getData()) && prenotazione.getOraInizio().isBefore(p.getOraFine()) && prenotazione.getOraFine().isAfter(p.getOraInizio()));
        
    }
    
    /**
     * @brief Aggiunge una serie di prenotazioni all'elenco.
     * @param[in] prenotazione Prenotazione da aggiungere.
     * @param[in] numeroRicorrenze Numero di occorrenze della prenotazione ricorrente.
     * @throws SovrapposizioneException Se esiste gia' una prenotazione nella fascia oraria di una delle occorrenze.
     * @throws ElementoDuplicatoException Se esiste gia' una prenotazione identica nella fascia oraria di una delle occorrenze.
     * @throws ElementoInUsoException Se esiste già una prenotazione a nome del Docente nella fasca oraria di una delle occorrenze.
     */
    public void inserisciPrenotazione(Prenotazione prenotazione, int numeroRicorrenze) throws
            ElementoDuplicatoException, SovrapposizioneException, ElementoInUsoException{
        // #CONTROLLO Null
        if(prenotazione == null) 
            throw new IllegalArgumentException(
                "La prenotazione non può essere null!"
            );
        // #CONTROLLO ZeroOrNegative
        if(numeroRicorrenze <= 0)
            throw new IllegalArgumentException(
                "Il numero di ricorrenze deve essere positivo!"
            );
        
        List<Prenotazione> ricorrenze = new ArrayList<>();
        
        for (int i = 0; i < numeroRicorrenze; i++) {

            Prenotazione nextPrenotazione = new Prenotazione(
                prenotazione.getData().plusDays(7L * i),
                prenotazione.getOraInizio(),
                prenotazione.getOraFine(),
                prenotazione.getAula(),
                prenotazione.getDocente(),
                prenotazione.getTipoAttivita(),
                prenotazione.getDenominazioneAttivita(),
                prenotazione.getSerieID()
            );

            if (elencoPrenotazioni.contains(nextPrenotazione))
                throw new ElementoDuplicatoException(
                    "Esiste già una prenotazione identica."
                );

            if (esisteSovrapposizione(nextPrenotazione))
                throw new SovrapposizioneException(
                    "Esiste già una prenotazione sovrapposta."
                );
            this.verificaSovrapposizioneDocente(nextPrenotazione);
            ricorrenze.add(nextPrenotazione);
        }
        
        elencoPrenotazioni.addAll(ricorrenze);
    }

    /**
     * @brief Aggiorna i dati modificabili di una prenotazione esistente.
     *
     * La prenotazione da modificare viene identificata tramite l'oggetto
     * passato. Tutti i suoi attributi vengono sostituiti con i nuovi valori.
     *
     * @param[in] prenotazione Prenotazione esistente da modificare.
     * @param[in] nuovaData Nuova data di svolgimento della prenotazione.
     * @param[in] nuovaOraInizio Nuovo orario di inizio.
     * @param[in] nuovaOraFine Nuovo orario di fine.
     * @param[in] nuovaAula Nuova aula associata alla prenotazione.
     * @param[in] nuovoDocente Nuovo docente associato alla prenotazione.
     * @param[in] nuovoTipoAttivita Nuovo tipo di attività svolta.
     * @param[in] descrizioneAttivita Nuova descrizione attivita
     * @throws ElementoNonTrovatoException Se la prenotazione indicata non
     * esiste.
     * @throws IllegalArgumentException Se mancano dati obbligatori,
     * l'ora finale non segue quella iniziale o il tipo di attività è vuoto.
     * @throws SovrapposizioneException Se esiste già una prenotazione nella fascia oraria.
     * @throws ElementoInUsoException Se esiste già una prenotazione a nome del docente nella fascia oraria.
     */
    public void modificaPrenotazione(Prenotazione prenotazione,
            LocalDate nuovaData,
            LocalTime nuovaOraInizio, LocalTime nuovaOraFine, Aula nuovaAula, Docente nuovoDocente,
            String nuovoTipoAttivita, String descrizioneAttivita)
            throws SovrapposizioneException, ElementoNonTrovatoException, ElementoDuplicatoException, ElementoInUsoException {
        // #CONTROLLO Null
        if(prenotazione == null) 
            throw new IllegalArgumentException(
                "La prenotazione non può essere null!"
            );
        // #CONTROLLO ElementoNonTrovatoException
        if(!elencoPrenotazioni.contains(prenotazione))
            throw new ElementoNonTrovatoException (
                "La prenotazione non esiste in elenco!"
            );
        
        
        ElencoPrenotazioni ep = new ElencoPrenotazioni(this);
        
        ep.rimuoviPrenotazione(prenotazione,false);
        
        Prenotazione nuovaPrenotazione = new Prenotazione(nuovaData,
            nuovaOraInizio, nuovaOraFine, nuovaAula, nuovoDocente,
            nuovoTipoAttivita, descrizioneAttivita,false);
        
        // #CONTROLLO DUPLICATO
        if(ep.getElencoPrenotazioni().contains(nuovaPrenotazione))
            throw new ElementoDuplicatoException(
                "La prenotazione da modificata coinciderebbe con una prenotazione già esistente!"
            );
        
        // #CONTROLLO SOVRAPPOSIZIONE
        if(ep.esisteSovrapposizione(nuovaPrenotazione))
            throw new SovrapposizioneException(
                "Esiste già una prenotazione in questo intervallo orario!"
            );
        // #CONTROLLO DOCENTE
        ep.verificaSovrapposizioneDocente(nuovaPrenotazione);
        
        int indice = elencoPrenotazioni.indexOf(prenotazione);

        elencoPrenotazioni.set(indice, nuovaPrenotazione);
        
    }

    /**
     * @brief Rimuove una prenotazione dall'elenco.
     * @param[in] prenotazione Prenotazione da rimuovere.
     * @throws ElementoNonTrovatoException Se la prenotazione indicata non
     * esiste.
     */
    public void rimuoviPrenotazione(Prenotazione prenotazione,boolean rimuoviRicorrenze) throws ElementoNonTrovatoException {
        //todo
        if(prenotazione == null) 
            throw new IllegalArgumentException(
                "La prenotazione non può essere null!"
            );
        // #CONTROLLO ElementoNonTrovatoException
        if(!elencoPrenotazioni.contains(prenotazione))
            throw new ElementoNonTrovatoException (
                "La prenotazione non esiste in elenco!"
            );
        if(rimuoviRicorrenze){
            elencoPrenotazioni.removeIf(p -> p.getSerieID().equals(prenotazione.getSerieID())&& !p.getData().isBefore(prenotazione.getData()));
            return;
        }
        elencoPrenotazioni.remove(prenotazione);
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
        // #CONTROLLO Null
        if(aula == null || data == null || oraInizio == null)
            throw new IllegalArgumentException(
                "I parametri non possono essere null!"
            );
        //Ricerca di una prenotazione corrispondente
        Prenotazione pTrovata = elencoPrenotazioni.stream().filter(p -> p.getAula().equals(aula) && p.getData().equals(data) && p.getOraInizio().equals(oraInizio)).findFirst().orElse(null);
        // #CONTROLLO ElementoNonTrovatoException
        if(pTrovata == null)
            throw new ElementoNonTrovatoException(
                "Non esiste in elenco una prenotazione con queste caratteristiche!"
            );
        //Restituisco prenotazione corrispondente
        return pTrovata;
        
    }

    /**
     * @brief Cerca tutte le prenotazioni associate a un docente.
     *
     * @param[in] docente Docente di cui si vogliono ottenere le prenotazioni.
     * @return Lista delle prenotazioni del docente indicato. La lista è vuota
     * se il docente non ha alcuna prenotazione.
     * @throws IllegalArgumentException Se il docente è null.
     */
    public List<Prenotazione> cercaPerDocente(Docente docente) {
        
        // #CONTROLLO Null
        if(docente == null)
            throw new IllegalArgumentException(
                "Docente non puo essere null!"
            );
        
        // Creazione lista filtrata per docente
        List<Prenotazione> elencoDiDocente = elencoPrenotazioni.stream().filter(p -> p.getDocente().equals(docente)).collect(Collectors.toList());
        
        return elencoDiDocente;
        
    }
    
    /**
     * @brief Funzione che verifica che un Docente non possa prenotare più aule contemporaneamente.
     * @param prenotazione La Prenotazione da effettuare.
     * @throws ElementoInUsoException Qualora il docente abbia effettuato una prenotazione nella fascia oraria, il sistema lancia una ElementoInUsoException.
     * @throws IllegalArgumentException Qualora l'aula sia null.
     */
    public void verificaSovrapposizioneDocente(Prenotazione prenotazione) throws ElementoInUsoException{
        if(prenotazione==null) throw new IllegalArgumentException("Prenotazione e/o docente non possono essere null!");
        Docente docente=prenotazione.getDocente();
        List<Prenotazione> prenotate=this.cercaPerDocente(docente);
        for(Prenotazione p: prenotate){
            if(p.getData().equals(prenotazione.getData()) &&    //primo check: stessa data
               p.getOraInizio().isBefore(prenotazione.getOraFine()) && //secondo check: inizio nuova prenotazione precede la fine della prenotazione esistente
               p.getOraFine().isAfter(prenotazione.getOraInizio())){ //terzo check: la fine della nuova prenotazione segue l'inizio della sovrapposizione => si sovrappongono o sono uguali
                throw new ElementoInUsoException("Il docente risulta presente in aula:"+p.getAula().getNome()+" nella fascia oraria"+p.getOraInizio()+" - " +p.getOraFine()+" in data: "+p.getData());
            }
        }
    }

    /**
     * @brief Cerca tutte le prenotazioni associate a un'aula.
     *
     * @param[in] aula Aula di cui si vogliono ottenere le prenotazioni.
     * @return Lista delle prenotazioni dell'aula indicata. La lista è vuota se
     * l'aula non ha alcuna prenotazione.
     * @throws IllegalArgumentException Se l'aula è null.
     */
    public List<Prenotazione> cercaPerAula(Aula aula){
        
        // #CONTROLLO Null
        if(aula == null)
            throw new IllegalArgumentException(
                "Aula non può essere null!"
            );
        
        // Creazione lista filtrata per Aula
        List<Prenotazione> elencoDiAula = elencoPrenotazioni.stream().filter(p -> p.getAula().equals(aula)).collect(Collectors.toList());
        
        return elencoDiAula;
        
    }
    
    /**
     * @brief Cerca le prenotazioni applicando in AND tutti i criteri valorizzati.
     *
     * Un criterio null, o una stringa vuota o di soli spazi, viene ignorato. Se
     * nessun criterio e' valorizzato, restituisce tutte le prenotazioni. Il codice e'
     * confrontato per uguaglianza (dopo normalizzazione), il nome per
     * sottostringa senza distinzione di maiuscole, la capienza come minimo.
     *
     * @param[in] aula Aula della prenotazione.
     * @param[in] docente Docente della prenotazione.
     * @return Lista delle aule che soddisfano tutti i criteri indicati; lista
     * vuota se nessuna aula corrisponde.
     */
    public List<Prenotazione> cerca(Aula aula, Docente docente) throws ElementoNonTrovatoException {
        List<Prenotazione> risultati = null;

        if (aula != null) {
            List<Prenotazione> perAula = cercaPerAula(aula);
            if (risultati == null) {
                risultati = perAula;
            } else {
                risultati.retainAll(perAula);
            }
        }

        if (docente != null) {
            List<Prenotazione> perDocente = cercaPerDocente(docente);
            if (risultati == null) {
                risultati = perDocente;
            } else {
                risultati.retainAll(perDocente);
            }
        }

        return risultati == null ? getElencoPrenotazioni() : risultati;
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
