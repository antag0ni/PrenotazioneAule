/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package it.unisa.diem.ingsoft.prenotazioneaule.model;
import it.unisa.diem.ingsoft.prenotazioneaule.model.Docente;
import it.unisa.diem.ingsoft.prenotazioneaule.model.Aula;
import java.time.LocalDate;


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
     * @brief descrizione tipo attività.
     */
    private String tipoAttivita;
    
    
    /**
     * @brief Costruisce un nuovo docente.
     * @param[in] dataInizio data inizio prenotazione.
     * @param[in] dataFine data fine prenotazione.
     * @param[in] ricorrente ricorrenza prenotazione.
     * @param[in] aula aula prenotata.
     * @param[in] docente docente prenotato.
     * @param[in] tipoAttivita tipo attività prenotazione.
     */
    public Prenotazione(LocalDate dataInizio, LocalDate dataFine, boolean ricorrente, Aula aula, Docente docente,String tipoAttivita){
        if(dataInizio == null || dataFine == null)
            throw new IllegalArgumentException("Le date non possono essere null");

        if(dataInizio.isAfter(dataFine))
            throw new IllegalArgumentException("La data iniziale deve precedere quella finale");

        if(aula == null || docente == null)
            throw new IllegalArgumentException("Aula e docente non possono essere null");

        if(tipoAttivita == null || tipoAttivita.trim().isEmpty())
            throw new IllegalArgumentException("Il tipo di attività non può essere vuoto");

        this.dataInizio = dataInizio;
        this.dataFine = dataFine;
        this.ricorrente = ricorrente;
        this.aula = aula;
        this.docente = docente;
        this.tipoAttivita = tipoAttivita.trim();
    }
    
    /**
     * @brief Imposta la data di inizio della prenotazione.
     * @param[in] dataInizio Nuova data di inizio della prenotazione.
     */
    public void setDataInizio(LocalDate dataInizio){
        this.dataInizio=dataInizio;
    }
    
    /**
     * @brief Imposta la data di fine della prenotazione.
     * @param[in] dataFine Nuova data di fine della prenotazione.
     */
    public void setDataFine(LocalDate dataFine){
        this.dataFine=dataFine;
    }
    
    /**
     * @brief Imposta la ricorrenza della prenotazione.
     * @param[in] ricorrente Valore booleano che indica se la prenotazione è ricorrente.
     */
    public void setRicorrente(boolean ricorrente){
        this.ricorrente=ricorrente;
    }
    
    /**
     * @brief Imposta l'aula della prenotazione.
     * @param[in] aula Nuova aula da prenotare.
     */

    public void setAula(Aula aula){
        this.aula=aula;
    }
    
    /**
     * @brief Imposta il docente della prenotazione.
     * @param[in] docente Nuovo docente che effettua la prenotazione.
     */
    public void setDocente(Docente docente){
        this.docente=docente;
    }
    
    /**
     * @brief Imposta il tipo di attività della prenotazione.
     * @param[in] tipoAttivita Nuovo tipo di attività previsto nella prenotazione.
     */
    public void setTipoAttivita(String tipoAttivita){
        
        if(tipoAttivita == null || tipoAttivita.trim().isEmpty()){
            throw new IllegalArgumentException("Il tipo di attività non può essere vuoto");
        }
        
        this.tipoAttivita=tipoAttivita.trim();
    }
    
    /**
     * @brief Restituisce la data di inizio della prenotazione.
     * @return La data di inizio della prenotazione.
     */
    public LocalDate getDataInizio(){
        return dataInizio; 
    }
    
    /**
     * @brief Restituisce la data di fine della prenotazione.
     * @return La data di fine della prenotazione.
     */
    public LocalDate getDataFine(){
        return dataFine; 
    }
    
    /**
     * @brief Restituisce lo stato di ricorrenza della prenotazione.
     * @return True se la prenotazione è ricorrente, false altrimenti.
     */
    public boolean isRicorrente(){
        return ricorrente; 
    }
    
    /**
     * @brief Restituisce l'aula associata alla prenotazione.
     * @return L'aula prenotata.
     */
    public Aula getAula(){
        return aula;
    }
    
    /**
     * @brief Restituisce il docente associato alla prenotazione.
     * @return Il docente che ha effettuato la prenotazione.
     */
    public Docente getDocente(){
        return docente;
    }
    
    /**
     * @brief Restituisce il tipo di attività della prenotazione.
     * @return Il tipo di attività previsto nella prenotazione.
     */
    public String getTipoAttivita(){
        return tipoAttivita;
    }
    
    /**
     * @brief Sovrascrittura del metodo toString per la classe Prenotazione.
     * @return Una stringa descrittiva contenente tutti i dati della prenotazione.
     */
    @Override
    public String toString() {
        return String.format("PRENOTAZIONE %s: {data inizio: %s,  data fine: %s, ricorrente: %b, aula: %s, docente: %s, tipo attivita: %s}", dataInizio, dataFine, ricorrente, aula.toString(), docente.toString(), tipoAttivita);
    }
}
