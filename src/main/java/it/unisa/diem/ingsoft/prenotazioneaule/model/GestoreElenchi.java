package it.unisa.diem.ingsoft.prenotazioneaule.model;

import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoInUsoException;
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
     * @brief Verifica che la risorsa non abbia prenotazioni associate in
     * archivio.
     * @param risorsa Aula o docente da controllare.
     * @throws ElementoInUsoException Se esiste almeno una prenotazione
     * associata.
     * @throws IllegalArgumentException Se la risorsa è null o ha un tipo non
     * supportato.
     */
    public void verificaEliminabile(Object risorsa) throws ElementoInUsoException {
        boolean aula = risorsa instanceof Aula;
        if (!aula && !(risorsa instanceof Docente)) {
            throw new IllegalArgumentException("Passa un'aula o un docente valido.");
        }

        for (Prenotazione prenotazione : elencoPrenotazioni.getElencoPrenotazioni()) {
            Object associato = aula ? prenotazione.getAula() : prenotazione.getDocente();
            if (risorsa.equals(associato)) {
                throw new ElementoInUsoException("La risorsa ha prenotazioni associate.");
            }
        }

    }
}
