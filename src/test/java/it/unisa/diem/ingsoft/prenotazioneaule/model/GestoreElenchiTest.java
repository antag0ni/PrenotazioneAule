package it.unisa.diem.ingsoft.prenotazioneaule.model;

import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoInUsoException;
import java.time.LocalDate;
import java.time.LocalTime;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class GestoreElenchiTest {
    private ElencoAule aule;
    private ElencoDocenti docenti;
    private ElencoPrenotazioni prenotazioni;
    private GestoreElenchi gestore;
    private Aula aula;
    private Aula altraAula;
    private Docente docente;
    private Docente altroDocente;

    @BeforeEach
    public void setUp() throws Exception {
        aule = new ElencoAule();
        docenti = new ElencoDocenti();
        prenotazioni = new ElencoPrenotazioni();
        gestore = new GestoreElenchi(aule, docenti, prenotazioni);

        aula = new Aula("A1", "Prima aula", 30, "Alfa", 0);
        altraAula = new Aula("A2", "Seconda aula", 30, "Alfa", 0);
        docente = new Docente("Mario", "Rossi", "mario@example.com");
        altroDocente = new Docente("Anna", "Verdi", "anna@example.com");
        aule.inserisciAula(aula);
        aule.inserisciAula(altraAula);
        docenti.inserisciDocente(docente);
        docenti.inserisciDocente(altroDocente);
    }

    @Test
    public void testCostruttoreCondivideGliElenchiRicevuti() {
        assertSame(aule, gestore.elencoAule);
        assertSame(docenti, gestore.elencoDocenti);
        assertSame(prenotazioni, gestore.elencoPrenotazioni);
    }

    @Test
    public void testVerificaEliminabileBloccaAulaConPrenotazionePassata() throws Exception {
        prenota(aula, docente, LocalDate.now().minusDays(1));

        assertThrows(ElementoInUsoException.class, () -> gestore.verificaEliminabile(aula));
    }

    @Test
    public void testVerificaEliminabileBloccaAulaConPrenotazioneFutura() throws Exception {
        prenota(aula, docente, LocalDate.now().plusDays(1));

        assertThrows(ElementoInUsoException.class, () -> gestore.verificaEliminabile(aula));
    }

    @Test
    public void testVerificaEliminabileConsenteAulaSenzaPrenotazioni() {
        assertDoesNotThrow(() -> gestore.verificaEliminabile(aula));
    }

    @Test
    public void testVerificaEliminabileIgnoraPrenotazioniDiUnAltraAula() throws Exception {
        prenota(altraAula, docente, LocalDate.now());

        assertDoesNotThrow(() -> gestore.verificaEliminabile(aula));
    }

    @Test
    public void testVerificaEliminabileBloccaDocenteConPrenotazionePassata() throws Exception {
        prenota(aula, docente, LocalDate.now().minusDays(1));

        assertThrows(ElementoInUsoException.class, () -> gestore.verificaEliminabile(docente));
    }

    @Test
    public void testVerificaEliminabileBloccaDocenteConPrenotazioneFutura() throws Exception {
        prenota(aula, docente, LocalDate.now().plusDays(1));

        assertThrows(ElementoInUsoException.class, () -> gestore.verificaEliminabile(docente));
    }

    @Test
    public void testVerificaEliminabileConsenteDocenteSenzaPrenotazioni() {
        assertDoesNotThrow(() -> gestore.verificaEliminabile(docente));
    }

    @Test
    public void testVerificaEliminabileIgnoraPrenotazioniDiUnAltroDocente() throws Exception {
        prenota(aula, altroDocente, LocalDate.now());

        assertDoesNotThrow(() -> gestore.verificaEliminabile(docente));
    }

    @Test
    public void testVerificaEliminabileRifiutaNull() {
        assertThrows(IllegalArgumentException.class, () -> gestore.verificaEliminabile(null));
    }

    @Test
    public void testVerificaEliminabileRifiutaTipoNonSupportato() {
        assertThrows(IllegalArgumentException.class, () -> gestore.verificaEliminabile("A1"));
    }

    private void prenota(Aula aula, Docente docente, LocalDate data) throws Exception {
        prenotazioni.inserisciPrenotazione(new Prenotazione(data,
                LocalTime.of(9, 0), LocalTime.of(10, 0), aula, docente,
                "Lezione", "Analisi", false));
    }
}

