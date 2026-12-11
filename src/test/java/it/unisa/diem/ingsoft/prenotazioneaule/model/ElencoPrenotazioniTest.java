/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package it.unisa.diem.ingsoft.prenotazioneaule.model;

import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoDuplicatoException;
import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoInUsoException;
import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoNonTrovatoException;
import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.SovrapposizioneException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test di ElencoPrenotazioni.
 *
 * ASSUNZIONE: Prenotazione ridefinisce equals/hashCode confrontando i dati
 * della prenotazione (aula, data, orari, docente, attivita') ma NON il serieID.
 *
 * @author Andrea
 */
public class ElencoPrenotazioniTest {

    //Istanze di test
    // Elenchi
    private ElencoPrenotazioni elencoPrenotazioni1;

    // Aule
    private Aula aula1;
    private Aula aula2;

    // Docenti
    private Docente docente1;
    private Docente docente2;

    // Prenotazioni
    private Prenotazione prenotazione1;
    private Prenotazione prenotazioneSovrapponente1;
    private Prenotazione prenotazione2;
    private Prenotazione prenotazioneRicorrente;
    private Prenotazione prenotazioneDuplicata;
    private Prenotazione prenotazioneConflittuale;
    private Prenotazione prenotazioneModificata;
    // stesso docente di prenotazione1, aula diversa, fascia che si sovrappone
    private Prenotazione prenotazioneDocenteImpegnato;

    public ElencoPrenotazioniTest() {
    }

    @BeforeEach
    public void setUp() {

        elencoPrenotazioni1 = new ElencoPrenotazioni();

        // Creazione aule
        aula1 = new Aula("A101", "Aula Informatica", 30, "Edificio A", 1);
        aula2 = new Aula("B202", "Aula Magna", 100, "Edificio B", 2);

        // Creazione docenti
        docente1 = new Docente("Mario", "Rossi", "mario.rossi@universita.it");
        docente2 = new Docente("Laura", "Bianchi", "laura.bianchi@universita.it");

        // #PRENOTAZIONI
        // Prenotazione valida
        prenotazione1 = new Prenotazione(
                LocalDate.of(2026, 12, 10),
                LocalTime.of(10, 0),
                LocalTime.of(11, 0),
                aula1,
                docente1,
                "Lezione",
                "Programmazione Java",
                false
        );

        // Prenotazione che si sovrappone a prenotazione1 (stessa aula)
        prenotazioneSovrapponente1 = new Prenotazione(
                LocalDate.of(2026, 12, 10),
                LocalTime.of(10, 30),
                LocalTime.of(11, 30),
                aula1,
                docente2,
                "Lezione",
                "Basi di dati",
                false
        );

        prenotazioneConflittuale = new Prenotazione(
                LocalDate.of(2026, 12, 10),
                LocalTime.of(14, 30),
                LocalTime.of(15, 30),
                aula1,
                docente2,
                "Lezione",
                "Basi di dati",
                false
        );

        // Prenotazione valida, senza sovrapposizioni
        prenotazione2 = new Prenotazione(
                LocalDate.of(2026, 12, 10),
                LocalTime.of(11, 0),
                LocalTime.of(12, 0),
                aula2,
                docente2,
                "Lezione",
                "Sistemi operativi",
                false
        );

        // Prenotazione da far ricorrere
        prenotazioneRicorrente = new Prenotazione(
                LocalDate.of(2026, 12, 10),
                LocalTime.of(14, 0),
                LocalTime.of(16, 0),
                aula1,
                docente1,
                "Lezione",
                "Programmazione Java",
                true
        );

        // Identica alla seconda ricorrenza di prenotazioneRicorrente
        prenotazioneDuplicata = new Prenotazione(
                LocalDate.of(2026, 12, 17),
                LocalTime.of(14, 0),
                LocalTime.of(16, 0),
                aula1,
                docente1,
                "Lezione",
                "Programmazione Java",
                true
        );

        // Nuova prenotazione valida dopo la modifica
        prenotazioneModificata = new Prenotazione(
                LocalDate.of(2026, 12, 11),
                LocalTime.of(9, 0),
                LocalTime.of(10, 0),
                aula2,
                docente2,
                "Lezione",
                "Reti di calcolatori",
                false
        );

        // Il docente1 sarebbe contemporaneamente in aula1 (prenotazione1) e in aula2
        prenotazioneDocenteImpegnato = new Prenotazione(
                LocalDate.of(2026, 12, 10),
                LocalTime.of(10, 30),
                LocalTime.of(11, 30),
                aula2,
                docente1,
                "Lezione",
                "Analisi matematica",
                false
        );

    }

    /** Crea una prenotazione singola con dati liberi. */
    private Prenotazione crea(Aula aula, Docente docente, LocalDate data, LocalTime inizio, LocalTime fine) {
        return new Prenotazione(data, inizio, fine, aula, docente, "Lezione", "Attivita' di test", false);
    }

    // ---------------------------------------------------------------- costruttori

    @Test
    public void testCostruttoreCopia_Null() {
        assertThrows(IllegalArgumentException.class, () -> new ElencoPrenotazioni(null));
    }

    @Test
    public void testCostruttoreCopia_Indipendente() throws Exception {

        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1);

        ElencoPrenotazioni copia = new ElencoPrenotazioni(elencoPrenotazioni1);
        assertEquals(1, copia.getNumeroPrenotazioni());

        copia.inserisciPrenotazione(prenotazione2);

        assertEquals(2, copia.getNumeroPrenotazioni());
        assertEquals(1, elencoPrenotazioni1.getNumeroPrenotazioni());
    }

    // ---------------------------------------------------------------- inserisciPrenotazione (singola)

    /**
     * Test of inserisciPrenotazione method, of class ElencoPrenotazioni.
     */
    @Test
    public void testInserisciPrenotazione_Valida() throws Exception {

        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1);

        assertTrue(elencoPrenotazioni1.getElencoPrenotazioni().contains(prenotazione1));
    }

    @Test
    public void testInserisciPrenotazione_Null() {

        assertThrows(IllegalArgumentException.class, () -> elencoPrenotazioni1.inserisciPrenotazione(null));

    }

    @Test
    public void testInserisciPrenotazione_Duplicata() throws Exception {

        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1);

        assertThrows(ElementoDuplicatoException.class, () -> elencoPrenotazioni1.inserisciPrenotazione(prenotazione1));

        assertEquals(1, elencoPrenotazioni1.getNumeroPrenotazioni());
    }

    @Test
    public void testInserisciPrenotazione_Sovrapposizione() throws Exception {

        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1);

        assertThrows(SovrapposizioneException.class, () -> elencoPrenotazioni1.inserisciPrenotazione(prenotazioneSovrapponente1));

        assertEquals(1, elencoPrenotazioni1.getNumeroPrenotazioni());
    }

    @Test
    public void testInserisciPrenotazione_FasceAdiacentiStessaAula() throws Exception {

        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1); // 10:00 - 11:00 in aula1

        Prenotazione adiacente = crea(aula1, docente2, LocalDate.of(2026, 12, 10),
                LocalTime.of(11, 0), LocalTime.of(12, 0));

        assertDoesNotThrow(() -> elencoPrenotazioni1.inserisciPrenotazione(adiacente));
        assertEquals(2, elencoPrenotazioni1.getNumeroPrenotazioni());
    }

    @Test
    public void testInserisciPrenotazione_StessaFasciaGiornoDiverso() throws Exception {

        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1);

        Prenotazione altroGiorno = crea(aula1, docente1, LocalDate.of(2026, 12, 11),
                LocalTime.of(10, 0), LocalTime.of(11, 0));

        assertDoesNotThrow(() -> elencoPrenotazioni1.inserisciPrenotazione(altroGiorno));
        assertEquals(2, elencoPrenotazioni1.getNumeroPrenotazioni());
    }

    @Test
    public void testInserisciPrenotazione_DocenteImpegnato() throws Exception {

        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1);

        assertThrows(ElementoInUsoException.class,
                () -> elencoPrenotazioni1.inserisciPrenotazione(prenotazioneDocenteImpegnato));

        assertEquals(1, elencoPrenotazioni1.getNumeroPrenotazioni());
    }

    @Test
    public void testInserisciPrenotazione_DocenteInFasceAdiacentiAuleDiverse() throws Exception {

        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1); // docente1, 10:00 - 11:00

        Prenotazione dopo = crea(aula2, docente1, LocalDate.of(2026, 12, 10),
                LocalTime.of(11, 0), LocalTime.of(12, 0));

        assertDoesNotThrow(() -> elencoPrenotazioni1.inserisciPrenotazione(dopo));
    }

    // ---------------------------------------------------------------- inserisciPrenotazione (serie)

    @Test
    public void testInserisciPrenotazione_Prenotazione_int_Valida() throws Exception {

        assertDoesNotThrow(() -> {
            elencoPrenotazioni1.inserisciPrenotazione(prenotazioneRicorrente, 3);
        });

        assertEquals(3, elencoPrenotazioni1.getElencoPrenotazioni().size());

    }

    @Test
    public void testInserisciPrenotazione_Prenotazione_int_DateESerie() throws Exception {

        elencoPrenotazioni1.inserisciPrenotazione(prenotazioneRicorrente, 3);

        List<Prenotazione> lista = elencoPrenotazioni1.cercaPerAula(aula1);
        assertEquals(3, lista.size());

        String serie = lista.get(0).getSerieID();
        for (int i = 0; i < 3; i++) {
            assertEquals(LocalDate.of(2026, 12, 10).plusDays(7L * i), lista.get(i).getData());
            assertEquals(LocalTime.of(14, 0), lista.get(i).getOraInizio());
            assertEquals(LocalTime.of(16, 0), lista.get(i).getOraFine());
            assertEquals(serie, lista.get(i).getSerieID(), "Tutte le occorrenze hanno lo stesso serieID");
        }
    }

    @Test
    public void testInserisciPrenotazione_Prenotazione_int_Null() {

        assertThrows(IllegalArgumentException.class, () -> elencoPrenotazioni1.inserisciPrenotazione(null, 3));

        assertTrue(elencoPrenotazioni1.getElencoPrenotazioni().isEmpty());
    }

    @Test
    public void testInserisciPrenotazione_Prenotazione_int_ZeroOrNegative() {

        assertThrows(IllegalArgumentException.class, () -> elencoPrenotazioni1.inserisciPrenotazione(prenotazioneRicorrente, 0));

        assertThrows(IllegalArgumentException.class, () -> elencoPrenotazioni1.inserisciPrenotazione(prenotazioneRicorrente, -1));

        assertTrue(elencoPrenotazioni1.getElencoPrenotazioni().isEmpty());
    }

    @Test
    public void testInserisciPrenotazione_Prenotazione_int_Duplicato() throws Exception {

        elencoPrenotazioni1.inserisciPrenotazione(prenotazioneDuplicata, 1);

        assertThrows(ElementoDuplicatoException.class, () -> elencoPrenotazioni1.inserisciPrenotazione(prenotazioneRicorrente, 3));

        assertEquals(1, elencoPrenotazioni1.getElencoPrenotazioni().size());
    }

    @Test
    public void testInserisciPrenotazione_Prenotazione_int_Sovrapposizione() throws Exception {

        elencoPrenotazioni1.inserisciPrenotazione(prenotazioneConflittuale, 1);

        assertThrows(
                SovrapposizioneException.class,
                () -> elencoPrenotazioni1.inserisciPrenotazione(prenotazioneRicorrente, 3)
        );

        assertEquals(1, elencoPrenotazioni1.getElencoPrenotazioni().size());
    }

    @Test
    public void testInserisciPrenotazione_Prenotazione_int_SovrapposizioneInOccorrenzaSuccessiva() throws Exception {

        // conflitto di aula alla terza settimana (24/12), con un altro docente
        Prenotazione terzaSettimana = crea(aula1, docente2, LocalDate.of(2026, 12, 24),
                LocalTime.of(15, 0), LocalTime.of(16, 0));
        elencoPrenotazioni1.inserisciPrenotazione(terzaSettimana);

        assertThrows(SovrapposizioneException.class,
                () -> elencoPrenotazioni1.inserisciPrenotazione(prenotazioneRicorrente, 3));

        assertEquals(1, elencoPrenotazioni1.getNumeroPrenotazioni(), "Serie tutto o niente");
    }

    @Test
    public void testInserisciPrenotazione_Prenotazione_int_DocenteImpegnatoInOccorrenzaSuccessiva() throws Exception {

        // il docente1 e' impegnato in un'altra aula alla terza settimana (24/12)
        Prenotazione terzaSettimana = crea(aula2, docente1, LocalDate.of(2026, 12, 24),
                LocalTime.of(15, 0), LocalTime.of(16, 0));
        elencoPrenotazioni1.inserisciPrenotazione(terzaSettimana);

        assertThrows(ElementoInUsoException.class,
                () -> elencoPrenotazioni1.inserisciPrenotazione(prenotazioneRicorrente, 3));

        assertEquals(1, elencoPrenotazioni1.getNumeroPrenotazioni(), "Serie tutto o niente");
    }

    // ---------------------------------------------------------------- modificaPrenotazione

    /**
     * Test of modificaPrenotazione method, of class ElencoPrenotazioni.
     */
    @Test
    public void testModificaPrenotazione_Valida() throws Exception {

        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1);

        elencoPrenotazioni1.modificaPrenotazione(
                prenotazione1,
                prenotazioneModificata.getData(),
                prenotazioneModificata.getOraInizio(),
                prenotazioneModificata.getOraFine(),
                prenotazioneModificata.getAula(),
                prenotazioneModificata.getDocente(),
                prenotazioneModificata.getTipoAttivita(),
                prenotazioneModificata.getDenominazioneAttivita()
        );

        assertEquals(1, elencoPrenotazioni1.getNumeroPrenotazioni());

        assertTrue(elencoPrenotazioni1.getElencoPrenotazioni().contains(prenotazioneModificata));

        assertFalse(elencoPrenotazioni1.getElencoPrenotazioni().contains(prenotazione1));
    }

    @Test
    public void testModificaPrenotazione_SoloAulaStessoDocenteNonDaFalsoConflitto() throws Exception {

        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1);

        // stessa data, stessi orari, stesso docente: cambia solo l'aula.
        // La vecchia prenotazione non deve bloccare la modifica.
        assertDoesNotThrow(() -> elencoPrenotazioni1.modificaPrenotazione(
                prenotazione1,
                prenotazione1.getData(),
                prenotazione1.getOraInizio(),
                prenotazione1.getOraFine(),
                aula2,
                docente1,
                prenotazione1.getTipoAttivita(),
                prenotazione1.getDenominazioneAttivita()
        ));

        assertEquals(1, elencoPrenotazioni1.getNumeroPrenotazioni());
        assertDoesNotThrow(() -> elencoPrenotazioni1.cercaPrenotazione(
                aula2, prenotazione1.getData(), prenotazione1.getOraInizio()));
        assertTrue(elencoPrenotazioni1.cercaPerAula(aula1).isEmpty());
    }

    @Test
    public void testModificaPrenotazione_Null() {

        assertThrows(IllegalArgumentException.class, () -> elencoPrenotazioni1.modificaPrenotazione(
                null,
                LocalDate.of(2026, 12, 11),
                LocalTime.of(9, 0),
                LocalTime.of(10, 0),
                aula2,
                docente2,
                "Lezione",
                "Reti di calcolatori"
        )
        );

        assertTrue(elencoPrenotazioni1.getElencoPrenotazioni().isEmpty());
    }

    @Test
    public void testModificaPrenotazione_Inesistente() {

        assertThrows(ElementoNonTrovatoException.class, () -> elencoPrenotazioni1.modificaPrenotazione(
                prenotazione1,
                LocalDate.of(2026, 12, 11),
                LocalTime.of(9, 0),
                LocalTime.of(10, 0),
                aula2,
                docente2,
                "Lezione",
                "Reti di calcolatori"
        )
        );

        assertTrue(elencoPrenotazioni1.getElencoPrenotazioni().isEmpty());
    }

    @Test
    public void testModificaPrenotazione_Sovrapposizione() throws Exception {

        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1);
        elencoPrenotazioni1.inserisciPrenotazione(prenotazione2);

        assertThrows(SovrapposizioneException.class, () -> elencoPrenotazioni1.modificaPrenotazione(
                prenotazione2,
                prenotazioneSovrapponente1.getData(),
                prenotazioneSovrapponente1.getOraInizio(),
                prenotazioneSovrapponente1.getOraFine(),
                prenotazioneSovrapponente1.getAula(),
                prenotazioneSovrapponente1.getDocente(),
                prenotazioneSovrapponente1.getTipoAttivita(),
                prenotazioneSovrapponente1.getDenominazioneAttivita()
        )
        );

        assertEquals(2, elencoPrenotazioni1.getNumeroPrenotazioni());

        assertTrue(elencoPrenotazioni1.getElencoPrenotazioni()
                .contains(prenotazione1));

        assertTrue(elencoPrenotazioni1.getElencoPrenotazioni()
                .contains(prenotazione2));

    }

    @Test
    public void testModificaPrenotazione_Duplicata() throws Exception {

        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1);
        elencoPrenotazioni1.inserisciPrenotazione(prenotazione2);

        assertThrows(ElementoDuplicatoException.class, () -> elencoPrenotazioni1.modificaPrenotazione(
                prenotazione2,
                prenotazione1.getData(),
                prenotazione1.getOraInizio(),
                prenotazione1.getOraFine(),
                prenotazione1.getAula(),
                prenotazione1.getDocente(),
                prenotazione1.getTipoAttivita(),
                prenotazione1.getDenominazioneAttivita()
        )
        );

        // Verifico che l'elenco originale sia rimasto invariato
        assertEquals(2, elencoPrenotazioni1.getNumeroPrenotazioni());

        assertTrue(elencoPrenotazioni1.getElencoPrenotazioni()
                .contains(prenotazione1));

        assertTrue(elencoPrenotazioni1.getElencoPrenotazioni()
                .contains(prenotazione2));
    }

    @Test
    public void testModificaPrenotazione_DocenteImpegnato() throws Exception {

        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1);   // docente1, aula1, 10:00 - 11:00
        elencoPrenotazioni1.inserisciPrenotazione(prenotazione2);   // docente2, aula2, 11:00 - 12:00

        // si assegna a docente1 la prenotazione2 spostandola alle 10:30 - 11:30:
        // docente1 sarebbe in due aule contemporaneamente
        assertThrows(ElementoInUsoException.class, () -> elencoPrenotazioni1.modificaPrenotazione(
                prenotazione2,
                prenotazione2.getData(),
                LocalTime.of(10, 30),
                LocalTime.of(11, 30),
                aula2,
                docente1,
                prenotazione2.getTipoAttivita(),
                prenotazione2.getDenominazioneAttivita()
        ));

        // elenco invariato
        assertEquals(2, elencoPrenotazioni1.getNumeroPrenotazioni());
        assertTrue(elencoPrenotazioni1.getElencoPrenotazioni().contains(prenotazione1));
        assertTrue(elencoPrenotazioni1.getElencoPrenotazioni().contains(prenotazione2));
    }

    @Test
    public void testModificaPrenotazione_OrariNonValidi() throws Exception {

        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1);

        // ora di fine precedente a quella di inizio
        assertThrows(IllegalArgumentException.class, () -> elencoPrenotazioni1.modificaPrenotazione(
                prenotazione1,
                prenotazione1.getData(),
                LocalTime.of(11, 0),
                LocalTime.of(10, 0),
                aula1,
                docente1,
                "Lezione",
                "Programmazione Java"
        ));

        assertEquals(1, elencoPrenotazioni1.getNumeroPrenotazioni());
        assertTrue(elencoPrenotazioni1.getElencoPrenotazioni().contains(prenotazione1));
    }

    // ---------------------------------------------------------------- rimuoviPrenotazione

    /**
     * Test of rimuoviPrenotazione method, of class ElencoPrenotazioni.
     */
    @Test
    public void testRimuoviPrenotazione_Valida() throws Exception {

        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1);

        elencoPrenotazioni1.rimuoviPrenotazione(prenotazione1, false);

        assertTrue(elencoPrenotazioni1.getElencoPrenotazioni().isEmpty());

        assertEquals(0, elencoPrenotazioni1.getNumeroPrenotazioni());

    }

    @Test
    public void testRimuoviPrenotazione_NonToccaLeAltre() throws Exception {

        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1);
        elencoPrenotazioni1.inserisciPrenotazione(prenotazione2);

        elencoPrenotazioni1.rimuoviPrenotazione(prenotazione1, false);

        assertEquals(1, elencoPrenotazioni1.getNumeroPrenotazioni());
        assertTrue(elencoPrenotazioni1.getElencoPrenotazioni().contains(prenotazione2));
    }

    @Test
    public void testRimuoviPrenotazione_SingolaOccorrenzaDiUnaSerie() throws Exception {

        elencoPrenotazioni1.inserisciPrenotazione(prenotazioneRicorrente, 3);

        Prenotazione seconda = elencoPrenotazioni1.cercaPrenotazione(
                aula1, LocalDate.of(2026, 12, 17), LocalTime.of(14, 0));

        elencoPrenotazioni1.rimuoviPrenotazione(seconda, false);

        assertEquals(2, elencoPrenotazioni1.getNumeroPrenotazioni());
        assertThrows(ElementoNonTrovatoException.class, () -> elencoPrenotazioni1.cercaPrenotazione(
                aula1, LocalDate.of(2026, 12, 17), LocalTime.of(14, 0)));
    }

    /**
     * Test of rimuoviPrenotazione method, of class ElencoPrenotazioni.
     */
    @Test
    public void testRimuoviPrenotazione_Ricorrente_Valida() throws Exception {

        elencoPrenotazioni1.inserisciPrenotazione(prenotazioneRicorrente, 3);

        elencoPrenotazioni1.rimuoviPrenotazione(prenotazioneRicorrente, true);

        assertTrue(elencoPrenotazioni1.getElencoPrenotazioni().isEmpty());

        assertEquals(0, elencoPrenotazioni1.getNumeroPrenotazioni());

    }

    @Test
    public void testRimuoviPrenotazione_Ricorrente_LasciaLeOccorrenzePassate() throws Exception {

        elencoPrenotazioni1.inserisciPrenotazione(prenotazioneRicorrente, 3);

        Prenotazione seconda = elencoPrenotazioni1.cercaPrenotazione(
                aula1, LocalDate.of(2026, 12, 17), LocalTime.of(14, 0));

        // cancella la seconda occorrenza e le successive
        elencoPrenotazioni1.rimuoviPrenotazione(seconda, true);

        assertEquals(1, elencoPrenotazioni1.getNumeroPrenotazioni());
        assertDoesNotThrow(() -> elencoPrenotazioni1.cercaPrenotazione(
                aula1, LocalDate.of(2026, 12, 10), LocalTime.of(14, 0)));
    }

    @Test
    public void testRimuoviPrenotazione_Ricorrente_NonToccaAltreSerie() throws Exception {

        Prenotazione altraSerie = crea(aula2, docente2, LocalDate.of(2026, 12, 10),
                LocalTime.of(8, 0), LocalTime.of(9, 0));

        elencoPrenotazioni1.inserisciPrenotazione(prenotazioneRicorrente, 3);
        elencoPrenotazioni1.inserisciPrenotazione(altraSerie, 2);

        Prenotazione prima = elencoPrenotazioni1.cercaPrenotazione(
                aula1, LocalDate.of(2026, 12, 10), LocalTime.of(14, 0));

        elencoPrenotazioni1.rimuoviPrenotazione(prima, true);

        assertEquals(2, elencoPrenotazioni1.getNumeroPrenotazioni());
        assertEquals(2, elencoPrenotazioni1.cercaPerAula(aula2).size());
    }

    @Test
    public void testRimuoviPrenotazione_Null() {

        assertThrows(IllegalArgumentException.class, () -> elencoPrenotazioni1.rimuoviPrenotazione(null, false));

        assertTrue(elencoPrenotazioni1.getElencoPrenotazioni().isEmpty());
    }

    @Test
    public void testRimuoviPrenotazione_Ricorrente_Null() {

        assertThrows(IllegalArgumentException.class, () -> elencoPrenotazioni1.rimuoviPrenotazione(null, true));

        assertTrue(elencoPrenotazioni1.getElencoPrenotazioni().isEmpty());
    }

    @Test
    public void testRimuoviPrenotazione_Inesistente() {

        assertThrows(ElementoNonTrovatoException.class, () -> elencoPrenotazioni1.rimuoviPrenotazione(prenotazione1, false));

        assertTrue(elencoPrenotazioni1.getElencoPrenotazioni().isEmpty());
    }

    @Test
    public void testRimuoviPrenotazione_Ricorrente_Inesistente() {

        assertThrows(ElementoNonTrovatoException.class, () -> elencoPrenotazioni1.rimuoviPrenotazione(prenotazioneRicorrente, true));

        assertTrue(elencoPrenotazioni1.getElencoPrenotazioni().isEmpty());
    }

    // ---------------------------------------------------------------- getNumeroPrenotazioni

    @Test
    public void testGetNumeroPrenotazioni() throws Exception {

        assertEquals(0, elencoPrenotazioni1.getNumeroPrenotazioni());

        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1);
        assertEquals(1, elencoPrenotazioni1.getNumeroPrenotazioni());

        elencoPrenotazioni1.inserisciPrenotazione(prenotazione2);
        assertEquals(2, elencoPrenotazioni1.getNumeroPrenotazioni());

        elencoPrenotazioni1.rimuoviPrenotazione(prenotazione1, false);
        assertEquals(1, elencoPrenotazioni1.getNumeroPrenotazioni());
    }

    // ---------------------------------------------------------------- cercaPrenotazione

    /**
     * Test of cercaPrenotazione method, of class ElencoPrenotazioni.
     */
    @Test
    public void testCercaPrenotazione_Valida() throws Exception {

        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1);

        Prenotazione pTrovata;

        pTrovata = assertDoesNotThrow(() -> (elencoPrenotazioni1.cercaPrenotazione(prenotazione1.getAula(), prenotazione1.getData(), prenotazione1.getOraInizio())));

        assertEquals(pTrovata, prenotazione1);

    }

    @Test
    public void testCercaPrenotazione_Null() throws Exception {

        assertThrows(IllegalArgumentException.class, ()
                -> elencoPrenotazioni1.cercaPrenotazione(null, prenotazione1.getData(), prenotazione1.getOraInizio())
        );

        assertThrows(IllegalArgumentException.class, ()
                -> elencoPrenotazioni1.cercaPrenotazione(prenotazione1.getAula(), null, prenotazione1.getOraInizio())
        );

        assertThrows(IllegalArgumentException.class, ()
                -> elencoPrenotazioni1.cercaPrenotazione(prenotazione1.getAula(), prenotazione1.getData(), null)
        );

    }

    @Test
    public void testCercaPrenotazione_ElementoNonTrovato() {

        assertThrows(ElementoNonTrovatoException.class, ()
                -> elencoPrenotazioni1.cercaPrenotazione(prenotazione1.getAula(), prenotazione1.getData(), prenotazione1.getOraInizio())
        );

    }

    @Test
    public void testCercaPrenotazione_CriteriNonCorrispondenti() throws Exception {

        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1);

        // altra aula
        assertThrows(ElementoNonTrovatoException.class, ()
                -> elencoPrenotazioni1.cercaPrenotazione(aula2, prenotazione1.getData(), prenotazione1.getOraInizio()));
        // altra data
        assertThrows(ElementoNonTrovatoException.class, ()
                -> elencoPrenotazioni1.cercaPrenotazione(aula1, prenotazione1.getData().plusDays(1), prenotazione1.getOraInizio()));
        // altro orario di inizio
        assertThrows(ElementoNonTrovatoException.class, ()
                -> elencoPrenotazioni1.cercaPrenotazione(aula1, prenotazione1.getData(), LocalTime.of(9, 0)));
    }

    // ---------------------------------------------------------------- cercaPerDocente

    /**
     * Test of cercaPerDocente method, of class ElencoPrenotazioni.
     */
    @Test
    public void testCercaPerDocente_Valida() throws Exception {

        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1);
        elencoPrenotazioni1.inserisciPrenotazione(prenotazione2);

        List<Prenotazione> elencoTrovato = assertDoesNotThrow(() -> elencoPrenotazioni1.cercaPerDocente(docente1));

        assertEquals(1, elencoTrovato.size());
        assertTrue(elencoTrovato.contains(prenotazione1));
        assertFalse(elencoTrovato.contains(prenotazione2));

    }

    @Test
    public void testCercaPerDocente_Null() throws Exception {

        assertThrows(IllegalArgumentException.class, () -> elencoPrenotazioni1.cercaPerDocente(null));

    }

    @Test
    public void testCercaPerDocente_Vuota() {

        List<Prenotazione> elencoTrovato = assertDoesNotThrow(() -> elencoPrenotazioni1.cercaPerDocente(docente1));

        assertTrue(elencoTrovato.isEmpty());

    }

    // ---------------------------------------------------------------- cercaPerAula

    /**
     * Test of cercaPerAula method, of class ElencoPrenotazioni.
     */
    @Test
    public void testCercaPerAula_Valida() throws Exception {

        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1);
        elencoPrenotazioni1.inserisciPrenotazione(prenotazione2);

        List<Prenotazione> elencoTrovato = assertDoesNotThrow(() -> elencoPrenotazioni1.cercaPerAula(aula1));

        assertEquals(1, elencoTrovato.size());
        assertTrue(elencoTrovato.contains(prenotazione1));
        assertFalse(elencoTrovato.contains(prenotazione2));

    }

    @Test
    public void testCercaPerAula_Null() throws Exception {

        assertThrows(IllegalArgumentException.class, () -> elencoPrenotazioni1.cercaPerAula(null));

    }

    @Test
    public void testCercaPerAula_Vuota() {

        List<Prenotazione> elencoTrovato = assertDoesNotThrow(() -> elencoPrenotazioni1.cercaPerAula(aula1));

        assertTrue(elencoTrovato.isEmpty());

    }

    // ---------------------------------------------------------------- cerca (filtri combinati)

    @Test
    public void testCerca_Valida() throws Exception {

        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1);

        List<Prenotazione> elencoTrovato = assertDoesNotThrow(() -> elencoPrenotazioni1.cerca(aula1, docente1));

        assertTrue(!elencoTrovato.isEmpty());

    }

    @Test
    public void testCerca_Null() throws Exception {

        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1);

        elencoPrenotazioni1.inserisciPrenotazione(prenotazione2);

        assertTrue(elencoPrenotazioni1.cerca(null, docente1).contains(prenotazione1) && !elencoPrenotazioni1.cerca(null, docente1).contains(prenotazione2));

        assertTrue(elencoPrenotazioni1.cerca(aula1, null).contains(prenotazione1) && !elencoPrenotazioni1.cerca(aula1, null).contains(prenotazione2));

    }

    @Test
    public void testCerca_SenzaFiltriRestituisceTutto() throws Exception {

        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1);
        elencoPrenotazioni1.inserisciPrenotazione(prenotazione2);

        assertEquals(2, elencoPrenotazioni1.cerca(null, null).size());
    }

    @Test
    public void testCerca_AulaEDocenteInAnd() throws Exception {

        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1);   // aula1 + docente1
        elencoPrenotazioni1.inserisciPrenotazione(prenotazione2);   // aula2 + docente2

        // aula1 appartiene solo alla prenotazione1, docente2 solo alla prenotazione2
        assertTrue(elencoPrenotazioni1.cerca(aula1, docente2).isEmpty());
        assertEquals(1, elencoPrenotazioni1.cerca(aula2, docente2).size());
    }

    @Test
    public void testCerca_Vuota() {

        List<Prenotazione> elencoTrovato = assertDoesNotThrow(() -> elencoPrenotazioni1.cerca(aula1, docente1));

        assertTrue(elencoTrovato.isEmpty());

    }

    // ---------------------------------------------------------------- verificaSovrapposizioneDocente

    @Test
    public void testVerificaSovrapposizioneDocente_Null() {

        assertThrows(IllegalArgumentException.class, () -> elencoPrenotazioni1.verificaSovrapposizioneDocente(null));
    }

    @Test
    public void testVerificaSovrapposizioneDocente_Conflitto() throws Exception {

        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1);

        assertThrows(ElementoInUsoException.class,
                () -> elencoPrenotazioni1.verificaSovrapposizioneDocente(prenotazioneDocenteImpegnato));
    }

    @Test
    public void testVerificaSovrapposizioneDocente_SenzaConflitto() throws Exception {

        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1);   // docente1, 10:00 - 11:00

        // fascia adiacente
        Prenotazione adiacente = crea(aula2, docente1, LocalDate.of(2026, 12, 10),
                LocalTime.of(11, 0), LocalTime.of(12, 0));
        // altro giorno
        Prenotazione altroGiorno = crea(aula2, docente1, LocalDate.of(2026, 12, 11),
                LocalTime.of(10, 0), LocalTime.of(11, 0));
        // altro docente nella stessa fascia
        Prenotazione altroDocente = crea(aula2, docente2, LocalDate.of(2026, 12, 10),
                LocalTime.of(10, 0), LocalTime.of(11, 0));

        assertDoesNotThrow(() -> elencoPrenotazioni1.verificaSovrapposizioneDocente(adiacente));
        assertDoesNotThrow(() -> elencoPrenotazioni1.verificaSovrapposizioneDocente(altroGiorno));
        assertDoesNotThrow(() -> elencoPrenotazioni1.verificaSovrapposizioneDocente(altroDocente));
    }

}