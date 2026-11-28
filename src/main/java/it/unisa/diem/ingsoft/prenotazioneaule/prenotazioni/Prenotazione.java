/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package it.unisa.diem.ingsoft.prenotazioneaule.prenotazioni;
import it.unisa.diem.ingsoft.prenotazioneaule.persone.Docente;
import java.time.LocalDate;
import it.unisa.diem.ingsoft.prenotazioneaule.spazi.Aula;

/**
 *
 * @author andre
 */
public class Prenotazione {
    private LocalDate dataInizio;
    private LocalDate dataFine;
    private boolean ricorrente;
    private Aula aula;
    private Docente docente;
    private String tipoAttivita;
    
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
    
    public void setDataInizio(LocalDate dataInizio){
        this.dataInizio=dataInizio;
    }
    
    public void setDataFine(LocalDate dataFine){
        this.dataFine=dataFine;
    }
    public void setRicorrente(boolean ricorrente){
        this.ricorrente=ricorrente;
    }
    
    public void setAula(Aula aula){
        this.aula=aula;
    }
    
    public void setDocente(Docente docente){
        this.docente=docente;
    }
    
    public void setTipoAttivita(String tipoAttivita){
        
        if(tipoAttivita == null || tipoAttivita.trim().isEmpty()){
            throw new IllegalArgumentException("Il tipo di attività non può essere vuoto");
        }
        
        this.tipoAttivita=tipoAttivita.trim();
    }
    
    public LocalDate getDataInizio(){
        return dataInizio; 
    }
    
    public LocalDate getDataFine(){
        return dataFine; 
    }
    
    public boolean isRicorrente(){
        return ricorrente; 
    }
    
    public Aula getAula(){
        return aula;
    }
    
    public Docente getDocente(){
        return docente;
    }
    
    public String getTipoAttivita(){
        return tipoAttivita;
    }
    
    @Override
    public String toString() {
        return String.format("PRENOTAZIONE %s: {data inizio: %s,  data fine: %s, ricorrente: %b, aula: %s, docente: %s, tipo attivita: %s}", dataInizio, dataFine, ricorrente, aula.toString(), docente.toString(), tipoAttivita);
    }
}
