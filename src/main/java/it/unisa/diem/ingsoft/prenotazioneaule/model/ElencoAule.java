package it.unisa.diem.ingsoft.prenotazioneaule.model;

import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoDuplicatoException;
import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoNonTrovatoException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.Locale;

/**
 * @file ElencoAule.java
 * @brief Definisce la classe ElencoAule per la gestione delle aule
 * universitarie.
 */
/**
 * @brief Gestisce la collezione delle aule universitarie registrate nel
 * sistema.
 *
 * Consente l'inserimento, la rimozione e la consultazione del numero totale di
 * aule, garantendo l'univocita' del codice identificativo.
 *
 * @author Gionatan
 */
public class ElencoAule implements Serializable {

    /**
     * @brief Versione di serializzazione della classe.
     */
    private static final long serialVersionUID = 1L;

    /**
     * @brief Mappa delle aule indicizzata per codice identificativo univoco.
     */
    private final Map<String, Aula> aule;

    /**
     * @brief Costruisce un elenco aule vuoto.
     */
    public ElencoAule() {
        aule = new HashMap<>();
    }

    /**
     * @brief Inserisce una nuova aula nell'elenco.
     *
     * @param[in] a Aula da inserire.
     * @throws IllegalArgumentException Se l'aula passata e' null.
     * @throws ElementoDuplicatoException Se esiste gia' un'aula con lo stesso
     * codice.
     */
    public void inserisciAula(Aula a) throws ElementoDuplicatoException {
        if (a == null) {
            throw new IllegalArgumentException("L'aula non puo' essere null.");
        }
        String chiave = a.getCodice();
        if (aule.containsKey(chiave)) {
            throw new ElementoDuplicatoException("Esiste gia' un'aula con codice: " + chiave);
        }
        aule.put(chiave, a);
    }

    /**
     * @brief Aggiorna i dati modificabili (nome, edificio, piano, capienza) di
     * un'aula esistente.
     *
     * Il codice identificativo univoco dell'aula rimane invariato.
     *
     * @param[in] codice Codice univoco dell'aula da modificare.
     * @param[in] nuovoNome Nuovo nome dell'aula.
     * @param[in] nuovoEdificio Nuovo edificio dell'aula.
     * @param[in] nuovoPiano Nuovo piano dell'aula.
     * @param[in] nuovaCapienza Nuova capienza massima dell'aula.
     * @throws ElementoNonTrovatoException Se non esiste alcuna aula con il
     * codice indicato.
     * @throws IllegalArgumentException Se i nuovi valori non sono validi.
     */
    public void modificaAula(String codice, String nuovoNome, String nuovoEdificio, int nuovoPiano, int nuovaCapienza)
            throws ElementoNonTrovatoException {
        Aula trovata = cercaPerCodice(codice);
        if (trovata == null) {
            throw new ElementoNonTrovatoException("Nessuna aula trovata con codice: " + codice);
        }
        if (nuovoNome == null || nuovoNome.trim().isEmpty() || nuovoEdificio == null || nuovoEdificio.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome ed edificio dell'aula non possono essere vuoti.");
        }
        if (nuovaCapienza <= 0) {
            throw new IllegalArgumentException("La capienza dell'aula deve essere maggiore di zero.");
        }
        trovata.setNome(nuovoNome.trim());
        trovata.setEdificio(nuovoEdificio.trim());
        trovata.setPiano(nuovoPiano);
        trovata.setCapienza(nuovaCapienza);
    }

    /**
     * @brief Rimuove un'aula dall'elenco dato il suo codice identificativo.
     *
     * @param[in] codice Codice univoco dell'aula da rimuovere (non sensibile a
     * spazi e maiuscole).
     * @return L'aula rimossa.
     * @throws ElementoNonTrovatoException Se non esiste alcuna aula con il
     * codice indicato.
     */
    public Aula rimuoviAula(String codice) throws ElementoNonTrovatoException {
        Aula trovata = cercaPerCodice(codice);
        if (trovata == null) {
            throw new ElementoNonTrovatoException("Nessuna aula trovata con codice: " + codice);
        }
        aule.remove(Aula.normalizzaCodice(codice));
        return trovata;
    }

    /**
     * @brief Restituisce la lista completa delle aule registrate nell'elenco.
     *
     * @return Copia della lista contenente tutte le aule presenti.
     */
    public List<Aula> getAule() {
        return new ArrayList<>(aule.values());
    }

    /**
     * @brief Restituisce il numero totale di aule registrate nell'elenco.
     *
     * @return Numero di aule presenti.
     */
    public int getNumeroAule() {
        return aule.size();
    }

    /**
     * @brief Cerca un'aula tramite il suo codice identificativo univoco.
     *
     * Il confronto avviene dopo la normalizzazione del codice (spazi e
     * maiuscole).
     *
     * @param[in] codice Codice univoco dell'aula.
     * @return L'istanza di Aula corrispondente, oppure null se il codice e'
     * null, vuoto o non corrisponde ad alcuna aula.
     */
    public Aula cercaPerCodice(String codice) {
        if (codice == null || Aula.normalizzaCodice(codice).isEmpty()) {
            return null;
        }
        return aule.get(Aula.normalizzaCodice(codice));
    }

    /**
     * @brief Cerca le aule il cui nome contiene la stringa indicata.
     *
     * La ricerca e' per sottostringa e non distingue maiuscole e minuscole.
     *
     * @param[in] nome Nome, anche parziale, dell'aula.
     * @return Lista delle aule corrispondenti; lista vuota se il nome e' null,
     * vuoto o non vi sono corrispondenze.
     */
    public List<Aula> cercaPerNome(String nome) {
        List<Aula> list = new ArrayList<>();
        if (nome == null || nome.trim().isEmpty()) {
            return list;
        }
        String nomeNorm = nome.trim().toLowerCase(Locale.ROOT);
        for (Aula a : aule.values()) {
            if (a.getNome().toLowerCase(Locale.ROOT).contains(nomeNorm)) {
                list.add(a);
            }
        }
        return list;
    }

    /**
     * @brief Cerca le aule con capienza maggiore o uguale a una capienza
     * minima.
     *
     * @param[in] capienzaMinima Capienza minima richiesta (deve essere
     * positiva).
     * @return Lista delle aule con capienza maggiore o uguale a capienzaMinima;
     * lista vuota se nessuna aula soddisfa il criterio.
     * @throws IllegalArgumentException Se capienzaMinima non e' maggiore di
     * zero.
     */
    public List<Aula> cercaPerCapienzaMinima(int capienzaMinima) {
        List<Aula> list = new ArrayList<>();
        if (capienzaMinima <= 0) {
            throw new IllegalArgumentException("La capienza dell'aula deve essere maggiore di zero.");
        }
        for (Aula a : aule.values()) {
            if (a.getCapienza() >= capienzaMinima) {
                list.add(a);
            }
        }
        return list;
    }

    /**
     * @brief Cerca le aule applicando in AND tutti i criteri valorizzati.
     *
     * Un criterio null, o una stringa vuota o di soli spazi, viene ignorato. Se
     * nessun criterio e' valorizzato, restituisce tutte le aule. Il codice e'
     * confrontato per uguaglianza (dopo normalizzazione), il nome per
     * sottostringa senza distinzione di maiuscole, la capienza come minimo.
     *
     * @param[in] codice Codice univoco dell'aula (opzionale).
     * @param[in] nome Nome, anche parziale, dell'aula (opzionale).
     * @param[in] capienzaMinima Capienza minima richiesta (opzionale).
     * @return Lista delle aule che soddisfano tutti i criteri indicati; lista
     * vuota se nessuna aula corrisponde.
     * @throws IllegalArgumentException Se capienzaMinima e' valorizzata ma non
     * maggiore di zero.
     */
    public List<Aula> cerca(String codice, String nome, Integer capienzaMinima) {
        List<Aula> risultati = null;

        if (codice != null && !codice.trim().isEmpty()) {
            risultati = new ArrayList<>();
            Aula aula = cercaPerCodice(codice);
            if (aula != null) {
                risultati.add(aula);
            }
        }

        if (nome != null && !nome.trim().isEmpty()) {
            List<Aula> perNome = cercaPerNome(nome);
            if (risultati == null) {
                risultati = perNome;
            } else {
                risultati.retainAll(perNome);
            }
        }

        if (capienzaMinima != null) {
            List<Aula> perCapienza = cercaPerCapienzaMinima(capienzaMinima);
            if (risultati == null) {
                risultati = perCapienza;
            } else {
                risultati.retainAll(perCapienza);
            }
        }

        return risultati == null ? getAule() : risultati;
    }

    /**
     * @brief Restituisce una rappresentazione testuale dell'intero elenco aule.
     *
     * @return Stringa contenente la descrizione di tutte le aule presenti, una
     * per riga.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Aula a : aule.values()) {
            sb.append(a.toString()).append(System.lineSeparator());
        }
        return sb.toString();
    }
}
