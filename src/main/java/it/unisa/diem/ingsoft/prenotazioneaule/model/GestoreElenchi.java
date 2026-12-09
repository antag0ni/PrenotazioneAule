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
     * @brief Verifica se un'aula o un docente ha prenotazioni in archivio.
     * @param risorsa Aula o docente da controllare.
     * @return true se esiste almeno una prenotazione associata, false
     * altrimenti.
     * @throws IllegalArgumentException Se risorsa è null o ha un tipo non
     * supportato.
     * @throws ElementoNonTrovatoException Se propagata da cercaPerAula.
     */
    public boolean isAssociata(Object risorsa) throws ElementoNonTrovatoException {
        if (risorsa instanceof Aula) {
            return !elencoPrenotazioni.cercaPerAula((Aula) risorsa).isEmpty();
        }

        if (risorsa instanceof Docente) {
            return !elencoPrenotazioni.cercaPerDocente((Docente) risorsa).isEmpty();
        }

        throw new IllegalArgumentException("Passa un'aula o un docente valido.");
    }
    
}
