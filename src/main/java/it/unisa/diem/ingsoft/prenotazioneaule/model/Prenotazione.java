package it.unisa.diem.ingsoft.prenotazioneaule.model;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 *
 * @author andre
 */
public class Prenotazione {

    /**
     * @brief data inizio prenotazione.
     */
    private LocalDate dataInizio;
    /**
     * @brief data fine prenotazione.
     */
    private LocalDate dataFine;
    /**
     * @brief ora inizio della prenotazione.
     */
    private LocalTime oraInizio;
    /**
     * @brief ora fine della prenotazione.
     */
    private LocalTime oraFine;
    /**
     * @brief ricorrenza prenotazione.
     */
    private boolean ricorrente;
    /**
     * @brief aula prenotata.
     */
    private Aula aula;
    /**
     * @brief docente prenotato.
     */
    private Docente docente;
    /**
     * @brief tipo di attività.
     */
    private String tipoAttivita;
    /**
     * @brief descrizione del tipo di attività.
     */
    private String denominazioneAttivita;

    /**
     * @brief Inizializza una nuova prenotazione.
     * @param[in] dataInizio data inizio prenotazione.
     * @param[in] dataFine data fine prenotazione.
     * @param[in] ricorrente ricorrenza prenotazione.
     * @param[in] aula aula prenotata.
     * @param[in] docente docente prenotato.
     * @param[in] tipoAttivita tipo attività prenotazione.
     */
    public Prenotazione(LocalDate dataInizio, LocalDate dataFine, LocalTime oraInizio, LocalTime oraFine, boolean ricorrente, Aula aula, Docente docente, String tipoAttivita) {
        if (dataInizio == null || dataFine == null) {
            throw new IllegalArgumentException("Le date non possono essere null");
        }

        if (dataInizio.isAfter(dataFine)) {
            throw new IllegalArgumentException("La data iniziale deve precedere quella finale");
        }

        if (aula == null || docente == null) {
            throw new IllegalArgumentException("Aula e docente non possono essere null");
        }

        if (tipoAttivita == null || tipoAttivita.trim().isEmpty()) {
            throw new IllegalArgumentException("Il tipo di attività non può essere vuoto");
        }

        this.dataInizio = dataInizio;
        this.dataFine = dataFine;
        this.ricorrente = ricorrente;
        this.aula = aula;
        this.docente = docente;
        this.tipoAttivita = tipoAttivita.trim();

        // AGGIUNGERE ORA INIZIO E ORA FINE
    }

    /**
     * @brief Restituisce la data di inizio della prenotazione.
     * @return La data di inizio della prenotazione.
     */
    public LocalDate getDataInizio() {
        return dataInizio;
    }

    /**
     * @brief Restituisce la data di fine della prenotazione.
     * @return La data di fine della prenotazione.
     */
    public LocalDate getDataFine() {
        return dataFine;
    }

    /**
     * @brief Restituisce l'ora di inizio della prenotazione.
     * @return L'ora di inizio della prenotazione.
     */
    public LocalTime getOraInizio() {
        return oraInizio;
    }

    /**
     * @brief Restituisce l'ora di fine della prenotazione.
     * @return L'ora di fine della prenotazione.
     */
    public LocalTime getOraFine() {
        return oraFine;
    }

    /**
     * @brief Restituisce l'aula associata alla prenotazione.
     * @return L'aula prenotata.
     */
    public Aula getAula() {
        return aula;
    }

    /**
     * @brief Restituisce il docente associato alla prenotazione.
     * @return Il docente che ha effettuato la prenotazione.
     */
    public Docente getDocente() {
        return docente;
    }

    /**
     * @brief Restituisce il tipo di attività della prenotazione.
     * @return Il tipo di attività previsto nella prenotazione.
     */
    public String getTipoAttivita() {
        return tipoAttivita;
    }

    /**
     * @brief Restituisce la descrizione dell'attività.
     * @return La descrizione del tipo di attività.
     */
    public String getDenominazioneAttivita() {
        return denominazioneAttivita;
    }

    /**
     * @brief Imposta la data di inizio della prenotazione.
     * @param[in] dataInizio Nuova data di inizio della prenotazione.
     */
    public void setDataInizio(LocalDate dataInizio) {
        this.dataInizio = dataInizio;
    }

    /**
     * @brief Imposta la data di fine della prenotazione.
     * @param[in] dataFine Nuova data di fine della prenotazione.
     */
    public void setDataFine(LocalDate dataFine) {
        this.dataFine = dataFine;
    }

    /**
     * @brief Imposta l'ora di inizio della prenotazione.
     * @param[in] oraInizio Nuova ora di inizio della prenotazione.
     */
    public void setOraInizio(LocalTime oraInizio) {
        this.oraInizio = oraInizio;
    }

    /**
     * @brief Imposta l'ora di fine della prenotazione.
     * @param[in] oraFine Nuova ora di fine della prenotazione.
     */
    public void setOraFine(LocalTime oraFine) {
        this.oraFine = oraFine;
    }

    /**
     * @brief Imposta l'aula della prenotazione.
     * @param[in] aula Nuova aula da prenotare.
     */
    public void setAula(Aula aula) {
        this.aula = aula;
    }

    /**
     * @brief Imposta il docente della prenotazione.
     * @param[in] docente Nuovo docente che effettua la prenotazione.
     */
    public void setDocente(Docente docente) {
        this.docente = docente;
    }

    /**
     * @brief Imposta il tipo di attività della prenotazione.
     * @param[in] tipoAttivita Nuovo tipo di attività previsto nella
     * prenotazione.
     */
    public void setTipoAttivita(String tipoAttivita) {

        if (tipoAttivita == null || tipoAttivita.trim().isEmpty()) {
            throw new IllegalArgumentException("Il tipo di attività non può essere vuoto");
        }

        this.tipoAttivita = tipoAttivita.trim();
    }

    /**
     * @brief Imposta la descrizione dell'attività.
     * @param[in] denominazioneAttivita Nuova descrizione del tipo di attività.
     */
    public void setDenominazioneAttivita(String denominazioneAttivita) {
        // TO-DO
    }

    /**
     * @brief Imposta la ricorrenza della prenotazione.
     * @param[in] ricorrente Valore booleano che indica se la prenotazione è
     * ricorrente.
     */
    public void setRicorrente(boolean ricorrente) {
        this.ricorrente = ricorrente;
    }

    /**
     * @brief Restituisce lo stato di ricorrenza della prenotazione.
     * @return True se la prenotazione è ricorrente, false altrimenti.
     */
    public boolean isRicorrente() {
        return ricorrente;
    }

    /**
     * @brief Verifica sovrapposizione della prenotazione.
     * @return True se le prenotazioni si sovrappongono, false altrimenti.
     */
    public boolean sovrappone(Prenotazione p) {
        //TO-DO
        return false;
    }

    /**
     * @brief Sovrascrittura del metodo toString per la classe Prenotazione.
     * @return Una stringa descrittiva contenente tutti i dati della
     * prenotazione.
     */
    @Override
    public String toString() {
        return String.format("PRENOTAZIONE %s: {data inizio: %s,  data fine: %s, ricorrente: %b, aula: %s, docente: %s, tipo attivita: %s}", dataInizio, dataFine, ricorrente, aula.toString(), docente.toString(), tipoAttivita);
    }
}
