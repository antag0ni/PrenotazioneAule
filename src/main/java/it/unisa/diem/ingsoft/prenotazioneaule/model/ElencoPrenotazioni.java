
package it.unisa.diem.ingsoft.prenotazioneaule.model;

import java.util.ArrayList;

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
     * @return true se l'inserimento ha avuto successo, false altrimenti.
     */
    public boolean aggiungiPrenotazione(Prenotazione prenotazione) {
        if (prenotazione == null) {
            return false;
        }
        return elencoPrenotazioni.add(prenotazione);
    }

    /**
     * @brief Rimuove una prenotazione dall'elenco.
     * @param[in] prenotazione Prenotazione da rimuovere.
     * @return true se la rimozione ha avuto successo, false altrimenti.
     */
    public boolean rimuoviPrenotazione(Prenotazione prenotazione) {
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
     * @brief Restituisce una rappresentazione testuale dell'elenco.
     * @return Stringa contenente la descrizione delle prenotazioni,
     *         ciascuna su una riga separata.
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
