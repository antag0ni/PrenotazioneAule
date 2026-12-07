package it.unisa.diem.ingsoft.prenotazioneaule.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;
import java.util.UUID;

/**
 * @brief Prenotazione con inizio e fine nella stessa giornata.
 * @author andre
 */
public class Prenotazione implements Serializable {

    private static final long serialVersionUID = 1L;

    private String serieID;
    private LocalDate data;
    private LocalTime oraInizio;
    private LocalTime oraFine;
    private boolean ricorrente;
    private Aula aula;
    private Docente docente;
    private String tipoAttivita;
    private String denominazioneAttivita;

    /**
     * @brief Costruisce una prenotazione nella data indicata.
     * @param data Data di svolgimento.
     * @param oraInizio Ora di inizio.
     * @param oraFine Ora di fine, successiva all'inizio.
     * @param aula Aula prenotata.
     * @param docente Docente responsabile.
     * @param tipoAttivita Tipo di attività.
     * @param denominazioneAttivita Denominazione dell'attività.
     * @param ricorrente Indica l'appartenenza a una ricorrenza.
     * @throws IllegalArgumentException Se mancano dati obbligatori,
     * le descrizioni sono vuote o l'intervallo è invalido.
     */
    public Prenotazione(LocalDate data,
            LocalTime oraInizio, LocalTime oraFine,
            Aula aula, Docente docente,
            String tipoAttivita, String denominazioneAttivita,
            boolean ricorrente) {

        if (data == null) {
            throw new IllegalArgumentException("La data non può essere null");
        }

        if (oraInizio == null || oraFine == null) {
            throw new IllegalArgumentException("Gli orari non possono essere null");
        }

        if (!oraInizio.isBefore(oraFine)) {
            throw new IllegalArgumentException(
                    "L'ora finale deve essere successiva a quella iniziale");
        }

        if (aula == null || docente == null) {
            throw new IllegalArgumentException(
                    "Aula e docente non possono essere null");
        }

        if (tipoAttivita == null || tipoAttivita.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Il tipo di attività non può essere vuoto");
        }

        if (denominazioneAttivita == null
                || denominazioneAttivita.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "La denominazione dell'attività non può essere vuota");
        }

        this.data = data;
        this.oraInizio = oraInizio;
        this.oraFine = oraFine;
        this.aula = aula;
        this.docente = docente;
        this.tipoAttivita = tipoAttivita.trim();
        this.denominazioneAttivita = denominazioneAttivita.trim();
        this.ricorrente = ricorrente;
        this.serieID = UUID.randomUUID().toString();
    }

    /**
     * @brief Costruisce un'occorrenza usando l'ID della serie.
     * @param data Data di svolgimento dell'occorrenza.
     * @param oraInizio Ora di inizio.
     * @param oraFine Ora di fine, successiva all'inizio.
     * @param aula Aula prenotata.
     * @param docente Docente responsabile.
     * @param tipoAttivita Tipo di attività.
     * @param denominazioneAttivita Denominazione dell'attività.
     * @param serieID Identificativo condiviso dalla serie.
     * @throws IllegalArgumentException Se i dati della prenotazione
     * sono invalidi oppure serieID è null o vuoto.
     */
    public Prenotazione(LocalDate data,
            LocalTime oraInizio, LocalTime oraFine,
            Aula aula, Docente docente,
            String tipoAttivita, String denominazioneAttivita,
            String serieID) {

        this(data, oraInizio, oraFine, aula, docente,
                tipoAttivita, denominazioneAttivita, true);

        if (serieID == null || serieID.trim().isEmpty()) {
            throw new IllegalArgumentException("ID serie non valido");
        }

        this.serieID = serieID;
    }

    /** @return L'identificativo associato alla serie. */
    public String getSerieID() {
        return serieID;
    }

    /** @return La data di svolgimento della prenotazione. */
    public LocalDate getData() {
        return data;
    }

    /** @return L'ora di inizio. */
    public LocalTime getOraInizio() {
        return oraInizio;
    }

    /** @return L'ora di fine. */
    public LocalTime getOraFine() {
        return oraFine;
    }

    /** @return L'aula prenotata. */
    public Aula getAula() {
        return aula;
    }

    /** @return Il docente responsabile. */
    public Docente getDocente() {
        return docente;
    }

    /** @return Il tipo di attività. */
    public String getTipoAttivita() {
        return tipoAttivita;
    }

    /** @return La denominazione dell'attività. */
    public String getDenominazioneAttivita() {
        return denominazioneAttivita;
    }

    /**
     * @param data Nuova data di svolgimento.
     * @throws IllegalArgumentException Se la data è null.
     */
    public void setData(LocalDate data) {
        if (data == null) {
            throw new IllegalArgumentException("La data non può essere null");
        }
        this.data = data;
    }

    /**
     * @param oraInizio Nuova ora di inizio.
     * @throws IllegalArgumentException Se è null o non precede la fine attuale.
     */
    public void setOraInizio(LocalTime oraInizio) {
        if (oraInizio == null || !oraInizio.isBefore(oraFine)) {
            throw new IllegalArgumentException(
                    "L'ora iniziale deve precedere quella finale");
        }
        this.oraInizio = oraInizio;
    }

    /**
     * @param oraFine Nuova ora di fine.
     * @throws IllegalArgumentException Se è null o non segue l'inizio attuale.
     */
    public void setOraFine(LocalTime oraFine) {
        if (oraFine == null || !oraInizio.isBefore(oraFine)) {
            throw new IllegalArgumentException(
                    "L'ora finale deve essere successiva a quella iniziale");
        }
        this.oraFine = oraFine;
    }

    /** @param aula Nuova aula da prenotare. */
    public void setAula(Aula aula) {
        this.aula = aula;
    }

    /** @param docente Nuovo docente responsabile. */
    public void setDocente(Docente docente) {
        this.docente = docente;
    }

    /**
     * @param tipoAttivita Nuovo tipo di attività.
     * @throws IllegalArgumentException Se il valore è null o vuoto.
     */
    public void setTipoAttivita(String tipoAttivita) {
        if (tipoAttivita == null || tipoAttivita.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Il tipo di attività non può essere vuoto");
        }
        this.tipoAttivita = tipoAttivita.trim();
    }

    /** @param denominazioneAttivita Nuova denominazione dell'attività. */
    public void setDenominazioneAttivita(String denominazioneAttivita) {
        // TO-DO
    }

    /** @param ricorrente Indica l'appartenenza a una ricorrenza. */
    public void setRicorrente(boolean ricorrente) {
        this.ricorrente = ricorrente;
    }

    /** @return true se la prenotazione è ricorrente. */
    public boolean isRicorrente() {
        return ricorrente;
    }

    /**
     * @brief Controllo delle sovrapposizioni da implementare.
     * @param p Prenotazione da confrontare.
     * @return Attualmente restituisce sempre false.
     */
    public boolean sovrappone(Prenotazione p) {
        // TO-DO
        return false;
    }
    
    @Override
    public boolean equals(Object obj){
        if(this == obj) return true;
        
        if(obj == null || getClass() != obj.getClass()) return false;
        
        Prenotazione p = (Prenotazione) obj;
        
        return ricorrente == p.ricorrente &&
               Objects.equals(serieID, p.serieID) &&
               Objects.equals(data, p.data) &&
               Objects.equals(oraInizio, p.oraInizio) &&
               Objects.equals(oraFine, p.oraFine) &&
               Objects.equals(aula, p.aula) &&
               Objects.equals(docente, p.docente) &&
               Objects.equals(tipoAttivita, p.tipoAttivita) &&
               Objects.equals(denominazioneAttivita, p.denominazioneAttivita);
    }
    
    /** @return Una descrizione della prenotazione. */
    @Override
    public String toString() {
        return String.format(
                "PRENOTAZIONE: {data: %s, ora inizio: %s, ora fine: %s, "
                + "ricorrente: %b, aula: %s, docente: %s, "
                + "tipo attivita: %s, denominazione attivita: %s}",
                data, oraInizio, oraFine, ricorrente, aula, docente,
                tipoAttivita, denominazioneAttivita);
    }
}