/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.ingsoft.prenotazioneaule.model;

import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoDuplicatoException;
import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoNonTrovatoException;
import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.SovrapposizioneException;
import it.unisa.diem.ingsoft.prenotazioneaule.persistence.GestoreFile;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/**
 *
 * @author Vincenzo, Christian
 */
public class GestoreElenchi {

    private ElencoDocenti docenti;
    private ElencoAule aule;
    private ElencoPrenotazioni prenotazioni;

    /**
     * @brief Costruttore della classe GestoreElenchi.
     */
    public GestoreElenchi() {
        this.docenti = new ElencoDocenti();
        this.aule = new ElencoAule();
        this.prenotazioni = new ElencoPrenotazioni();
    }

    /**
     * @brief Costruttore della classe GestoreElenchi.
     */
    public GestoreElenchi(String nomefile) {
        this.docenti = GestoreFile.leggiDocenti(nomefile);
        this.aule = GestoreFile.leggiAule(nomefile);
        this.prenotazioni = GestoreFile.leggiPrenotazioni(nomefile);
    }

    /**
     * @brief Inserisce una prenotazione in elenco.
     * @param[in] prenotazione La prenotazione da inserire.
     */
    public void inserisciPrenotazione(Prenotazione prenotazione) {
        //todo
    }

    /**
     * @brief Aggiorna i dati modificabili di una prenotazione esistente.
     *
     * La prenotazione da modificare viene identificata tramite l'oggetto
     * passato. Tutti i suoi attributi vengono sostituiti con i nuovi valori.
     *
     * @param[in] prenotazioneSelezonata Prenotazione esistente da modificare.
     * @param[in] nuovaData Nuova data di svolgimento della prenotazione.
     * @param[in] nuovaOraInizio Nuovo orario di inizio.
     * @param[in] nuovaOraFine Nuovo orario di fine.
     * @param[in] nuovaAula Nuova aula associata alla prenotazione.
     * @param[in] nuovoDocente Nuovo docente associato alla prenotazione.
     * @param[in] nuovoTipoAttivita Nuovo tipo di attività svolta.
     * @throws ElementoNonTrovatoException Se la prenotazione indicata non
     * esiste.
     * @throws IllegalArgumentException Se mancano dati obbligatori, l'ora
     * finale non segue quella iniziale o il tipo di attività è vuoto.
     * @throws SovrapposizioneException Se esiste gia' una prenotazione nella
     * fascia oraria.
     */
    public void modificaPrenotazione(Prenotazione prenotazione,
            LocalDate nuovaData, LocalTime nuovaOraInizio, LocalTime nuovaOraFine,
            Aula nuovaAula, Docente nuovoDocente, String nuovoTipoAttivita,
            String nuovaDenominazioneAttivita)
            throws ElementoNonTrovatoException, SovrapposizioneException {

        if (prenotazione == null || nuovaData == null || nuovaOraInizio == null
                || nuovaOraFine == null || nuovaAula == null || nuovoDocente == null) {
            throw new IllegalArgumentException("Compila tutti i campi obbligatori.");
        }
        if (!nuovaOraInizio.isBefore(nuovaOraFine)) {
            throw new IllegalArgumentException("L'ora di fine deve seguire quella di inizio.");
        }
        if (nuovoTipoAttivita == null || nuovoTipoAttivita.trim().isEmpty()
                || nuovaDenominazioneAttivita == null
                || nuovaDenominazioneAttivita.trim().isEmpty()) {
            throw new IllegalArgumentException("Indica tipo e denominazione dell'attività.");
        }

        List<Prenotazione> elenco = prenotazioni.getElencoPrenotazioni();
        if (elenco.stream().noneMatch(p -> p == prenotazione)) {
            throw new ElementoNonTrovatoException("Prenotazione non presente in elenco.");
        }

        Aula aulaInArchivio = aule.cercaPerCodice(nuovaAula.getCodice());
        if (aulaInArchivio == null) {
            throw new ElementoNonTrovatoException("Aula non presente in elenco.");
        }
        Docente docenteInArchivio = docenti.cercaPerEmail(nuovoDocente.getEmail());

        for (Prenotazione corrente : elenco) {
            if (corrente == prenotazione || !nuovaData.equals(corrente.getData())) {
                continue;
            }

            boolean stessaAula = aulaInArchivio.equals(corrente.getAula());
            boolean stessoDocente = docenteInArchivio.equals(corrente.getDocente());
            boolean orariSovrapposti = nuovaOraInizio.isBefore(corrente.getOraFine())
                    && nuovaOraFine.isAfter(corrente.getOraInizio());

            if (orariSovrapposti && (stessaAula || stessoDocente)) {
                String risorsa = stessaAula ? "L'aula" : "Il docente";
                throw new SovrapposizioneException(risorsa
                        + " ha già una prenotazione il " + nuovaData
                        + " dalle " + corrente.getOraInizio()
                        + " alle " + corrente.getOraFine() + ".");
            }
        }

        // I setter controllano gli orari anche durante l'aggiornamento.
        if (nuovaOraInizio.isBefore(prenotazione.getOraFine())) {
            prenotazione.setOraInizio(nuovaOraInizio);
            prenotazione.setOraFine(nuovaOraFine);
        } else {
            prenotazione.setOraFine(nuovaOraFine);
            prenotazione.setOraInizio(nuovaOraInizio);
        }
        prenotazione.setData(nuovaData);
        prenotazione.setAula(aulaInArchivio);
        prenotazione.setDocente(docenteInArchivio);
        prenotazione.setTipoAttivita(nuovoTipoAttivita);
        prenotazione.setDenominazioneAttivita(nuovaDenominazioneAttivita);
    }

    /**
     * @brief Rimuove una prenotazione dall'elenco.
     * @param[in] prenotazione Prenotazione da rimuovere.
     * @throws ElementoNonTrovatoException Se la prenotazione indicata non
     * esiste.
     */
    public void rimuoviPrenotazione(Prenotazione prenotazione) throws ElementoNonTrovatoException {
        //todo
    }

    /**
     * @brief Inserisce un docente in elenco.
     * @param[in] docente Il docente da inserire.
     */
    public void inserisciDocente(Docente docente) throws ElementoDuplicatoException {
        //todo
    }

    /**
     * @brief Aggiorna i dati modificabili (nome, cognome) di un docente
     * esistente.
     *
     * La mail del docente rimane invariata.
     *
     * @param[in] email Codice univoco del docente da modificare.
     * @param[in] nuovoNome Nuovo nome del docente.
     * @param[in] nuovoCognome Nuovo cognome del docente.
     * @throws ElementoNonTrovatoException Se non esiste alcun docente con la
     * mail indicata.
     * @throws IllegalArgumentException Se i nuovi valori non sono validi.
     */
    public void modificaDocente(String email, String nuovoNome, String nuovoCognome)
            throws ElementoNonTrovatoException {
        //todo
    }

    /**
     * @brief Rimuove un docente e le relative prenotazioni.
     * @param[in] docente Docente da rimuovere.
     */
    public void rimuoviDocente(Docente docente) {
        //todo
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
        //todo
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
        //todo

    }

    /**
     * @brief Rimuove un'aula e le relative prenotazioni.
     * @param[in] aula Aula da rimuovere.
     */
    public void rimuoviAula(Aula aula) {
        //todo
    }

}
