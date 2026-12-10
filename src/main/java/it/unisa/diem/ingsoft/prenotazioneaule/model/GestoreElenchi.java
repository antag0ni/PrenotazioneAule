package it.unisa.diem.ingsoft.prenotazioneaule.model;

import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoInUsoException;
import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoNonTrovatoException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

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

    /**
     * @brief Cerca e restituisce l'elenco delle aule disponibili per una
     * determinata data e fascia oraria.
     *
     * Il metodo filtra le aule registrate verificando che soddisfino
     * l'eventuale requisito di capienza minima e che non abbiano prenotazioni
     * già esistenti in conflitto con l'intervallo temporale richiesto.
     *
     * @param data La data per cui si desidera verificare la disponibilità (non
     * può essere null).
     * @param inizio L'orario di inizio della fascia richiesta (deve essere
     * strettamente precedente a fine).
     * @param fine L'orario di fine della fascia richiesta (non può essere
     * null).
     * @param capienzaMinima Il numero minimo di posti richiesti per l'aula; può
     * essere null se non ci sono vincoli di capienza.
     *
     * @return Una lista di oggetti Aula disponibili che rispettano tutti i
     * criteri; la lista sarà vuota se nessuna aula soddisfa i requisiti.
     *
     * @throws IllegalArgumentException Se data, inizio o fine sono null, se
     * inizio non è precedente a fine, oppure se capienzaMinima è un valore
     * negativo.
     */
    public List<Aula> cercaAuleDisponibili(LocalDate data,
            LocalTime inizio, LocalTime fine, Integer capienzaMinima) {
        if (data == null || inizio == null || fine == null
                || !inizio.isBefore(fine)) {
            throw new IllegalArgumentException("Data o fascia oraria non valida.");
        }
        if (capienzaMinima != null && capienzaMinima < 0) {
            throw new IllegalArgumentException("La capienza minima non può essere negativa.");
        }

        return elencoAule.getAule().stream()
                .filter(aula -> capienzaMinima == null || aula.getCapienza() >= capienzaMinima)
                .filter(aula -> elencoPrenotazioni.getElencoPrenotazioni().stream()
                .noneMatch(p -> p.getAula().equals(aula)
                && p.getData().equals(data)
                && inizio.isBefore(p.getOraFine())
                && fine.isAfter(p.getOraInizio())))
                .collect(Collectors.toList());
    }
}
