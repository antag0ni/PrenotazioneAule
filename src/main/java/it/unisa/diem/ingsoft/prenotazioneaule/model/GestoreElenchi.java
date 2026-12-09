package it.unisa.diem.ingsoft.prenotazioneaule.model;

import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoNonTrovatoException;

/**
 * @brief Condivide gli elenchi dell'archivio e verifica le associazioni tra
 * aule, docenti e prenotazioni.
 * @author Vincenzo, Christian
 */
public class GestoreElenchi {

    public ElencoAule elencoAule;
    public ElencoDocenti elencoDocenti;
    public ElencoPrenotazioni elencoPrenotazioni;

    /**
     * @brief Inizializza il gestore con i tre elenchi dell'archivio.
     * @details Conserva i riferimenti agli elenchi ricevuti, così il gestore e
     * i controller lavorano sugli stessi dati.
     * @param elencoAule Elenco delle aule.
     * @param elencoDocenti Elenco dei docenti.
     * @param elencoPrenotazioni Elenco delle prenotazioni.
     */
    public GestoreElenchi(ElencoAule elencoAule, ElencoDocenti elencoDocenti,
            ElencoPrenotazioni elencoPrenotazioni) {
        this.elencoAule = elencoAule;
        this.elencoDocenti = elencoDocenti;
        this.elencoPrenotazioni = elencoPrenotazioni;
    }

    /**
     * @brief Verifica se l'aula ha almeno una prenotazione in archivio.
     * @param aula Aula da controllare.
     * @return true se esiste una prenotazione associata, false altrimenti.
     * @throws IllegalArgumentException Se l'aula è null.
     * @throws ElementoNonTrovatoException Se propagata da cercaPerAula.
     */
    public boolean isAssociata(Aula aula) throws ElementoNonTrovatoException {
        return !elencoPrenotazioni.cercaPerAula(aula).isEmpty();
    }

    /**
     * @brief Verifica se il docente ha almeno una prenotazione in archivio.
     * @param docente Docente da controllare.
     * @return true se esiste una prenotazione associata, false altrimenti.
     * @throws IllegalArgumentException Se il docente è null.
     */
    public boolean isAssociato(Docente docente) {
        return !elencoPrenotazioni.cercaPerDocente(docente).isEmpty();
    }
}
