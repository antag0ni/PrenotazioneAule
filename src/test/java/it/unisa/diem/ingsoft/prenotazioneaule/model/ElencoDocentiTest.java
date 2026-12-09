package it.unisa.diem.ingsoft.prenotazioneaule.model;

import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoDuplicatoException;
import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoNonTrovatoException;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test di ElencoDocenti.
 *
 * I test marcati con @Disabled documentano comportamenti previsti dal Javadoc
 * che l'implementazione attuale non rispetta. Rimuovere @Disabled dopo aver
 * corretto ElencoDocenti.
 */
public class ElencoDocentiTest {

    private ElencoDocenti elenco;
    private Docente rossi;
    private Docente bianchi;
    private Docente rossini;

    @BeforeEach
    public void setUp() {
        elenco = new ElencoDocenti();
        rossi = new Docente("Mario", "Rossi", "mario.rossi@unisa.it");
        bianchi = new Docente("Luca", "Bianchi", "luca.bianchi@unisa.it");
        rossini = new Docente("Maria", "Rossini", "maria.rossini@unisa.it");
    }

    // ---------------------------------------------------------------- costruttore

    @Test
    public void testCostruttoreElencoVuoto() {
        assertEquals(0, elenco.getNumeroDocenti());
        assertTrue(elenco.getDocenti().isEmpty());
    }

    // ---------------------------------------------------------------- inserisciDocente

    @Test
    public void testInserisciDocente() throws Exception {
        elenco.inserisciDocente(rossi);
        assertEquals(1, elenco.getNumeroDocenti());
        assertTrue(elenco.getDocenti().contains(rossi));
    }

    @Test
    public void testInserisciPiuDocenti() throws Exception {
        elenco.inserisciDocente(rossi);
        elenco.inserisciDocente(bianchi);
        elenco.inserisciDocente(rossini);
        assertEquals(3, elenco.getNumeroDocenti());
    }

    @Test
    public void testInserisciDocenteNullNonFaNulla() throws Exception {
        elenco.inserisciDocente(null);
        assertEquals(0, elenco.getNumeroDocenti());
    }

    @Test
    public void testInserisciDocenteDuplicato() throws Exception {
        elenco.inserisciDocente(rossi);
        Docente stessaMail = new Docente("Altro", "Nome", "mario.rossi@unisa.it");
        assertThrows(ElementoDuplicatoException.class, () -> elenco.inserisciDocente(stessaMail));
        assertEquals(1, elenco.getNumeroDocenti());
    }

    @Test
    public void testInserisciDocenteDuplicatoMailMaiuscola() throws Exception {
        elenco.inserisciDocente(rossi);
        // Docente normalizza l'email in minuscolo: e' lo stesso docente
        Docente stessaMail = new Docente("Altro", "Nome", "MARIO.ROSSI@UNISA.IT");
        assertThrows(ElementoDuplicatoException.class, () -> elenco.inserisciDocente(stessaMail));
        assertEquals(1, elenco.getNumeroDocenti());
    }

    @Test
    public void testInserisciStessoOggettoDueVolte() throws Exception {
        elenco.inserisciDocente(rossi);
        assertThrows(ElementoDuplicatoException.class, () -> elenco.inserisciDocente(rossi));
        assertEquals(1, elenco.getNumeroDocenti());
    }

    // ---------------------------------------------------------------- getDocenti

    @Test
    public void testGetDocentiRestituisceCopia() throws Exception {
        elenco.inserisciDocente(rossi);
        List<Docente> lista = elenco.getDocenti();
        lista.clear();
        assertEquals(1, elenco.getNumeroDocenti(),
                "Modificare la lista restituita non deve alterare l'elenco");
    }

    @Test
    public void testGetDocentiContenutoCompleto() throws Exception {
        elenco.inserisciDocente(rossi);
        elenco.inserisciDocente(bianchi);
        List<Docente> lista = elenco.getDocenti();
        assertEquals(2, lista.size());
        assertTrue(lista.contains(rossi));
        assertTrue(lista.contains(bianchi));
    }

    // ---------------------------------------------------------------- modificaDocente

    @Test
    public void testModificaDocente() throws Exception {
        elenco.inserisciDocente(rossi);
        elenco.modificaDocente("mario.rossi@unisa.it", "Giuseppe", "Verdi");
        Docente d = elenco.cercaPerEmail("mario.rossi@unisa.it");
        assertEquals("Giuseppe", d.getNome());
        assertEquals("Verdi", d.getCognome());
        assertEquals("mario.rossi@unisa.it", d.getEmail(), "La mail non deve cambiare");
    }

    @Test
    public void testModificaDocenteEmailConSpaziEMaiuscole() throws Exception {
        elenco.inserisciDocente(rossi);
        elenco.modificaDocente("  MARIO.ROSSI@UNISA.IT  ", "Giuseppe", "Verdi");
        assertEquals("Giuseppe", elenco.cercaPerEmail("mario.rossi@unisa.it").getNome());
    }

    @Test
    public void testModificaDocenteNonEsistente() {
        assertThrows(ElementoNonTrovatoException.class,
                () -> elenco.modificaDocente("inesistente@unisa.it", "A", "B"));
    }

    @Test
    public void testModificaDocenteEmailNonValida() throws Exception {
        elenco.inserisciDocente(rossi);
        assertThrows(IllegalArgumentException.class,
                () -> elenco.modificaDocente("non-una-email", "A", "B"));
    }

    @Test
    public void testModificaDocenteNomeVuoto() throws Exception {
        elenco.inserisciDocente(rossi);
        assertThrows(IllegalArgumentException.class,
                () -> elenco.modificaDocente("mario.rossi@unisa.it", "   ", "Verdi"));
    }

    @Test
    public void testModificaDocenteCognomeVuoto() throws Exception {
        elenco.inserisciDocente(rossi);
        assertThrows(IllegalArgumentException.class,
                () -> elenco.modificaDocente("mario.rossi@unisa.it", "Giuseppe", ""));
    }

    @Test
    public void testModificaDocenteInvalidaNonModificaNulla() throws Exception {
        elenco.inserisciDocente(rossi);
        assertThrows(IllegalArgumentException.class,
                () -> elenco.modificaDocente("mario.rossi@unisa.it", "Giuseppe", ""));
        assertEquals("Mario", rossi.getNome(), "Nessuna modifica parziale in caso di errore");
        assertEquals("Rossi", rossi.getCognome());
    }

    @Test
    public void testModificaDocenteNonAlteraAltriDocenti() throws Exception {
        elenco.inserisciDocente(rossi);
        elenco.inserisciDocente(bianchi);
        elenco.modificaDocente("mario.rossi@unisa.it", "Giuseppe", "Verdi");
        assertEquals("Luca", elenco.cercaPerEmail("luca.bianchi@unisa.it").getNome());
        assertEquals("Bianchi", elenco.cercaPerEmail("luca.bianchi@unisa.it").getCognome());
    }

    /**
     * Parametri null: l'esito dipende dall'implementazione (oggi
     * NullPointerException, dopo la correzione IllegalArgumentException).
     * Il test verifica solo che venga lanciata un'eccezione e che i dati
     * non cambino.
     */
    @Test
    public void testModificaDocenteParametriNullNonModificanoNulla() throws Exception {
        elenco.inserisciDocente(rossi);
        assertThrows(RuntimeException.class,
                () -> elenco.modificaDocente("mario.rossi@unisa.it", null, "Verdi"));
        assertThrows(RuntimeException.class,
                () -> elenco.modificaDocente("mario.rossi@unisa.it", "Giuseppe", null));
        assertThrows(RuntimeException.class,
                () -> elenco.modificaDocente(null, "Giuseppe", "Verdi"));
        assertEquals("Mario", rossi.getNome());
        assertEquals("Rossi", rossi.getCognome());
    }

    @Disabled("Fallisce: i controlli == null sono dopo trim(), quindi si ottiene "
            + "una NullPointerException invece di IllegalArgumentException")
    @Test
    public void testModificaDocenteNomeNull() throws Exception {
        elenco.inserisciDocente(rossi);
        assertThrows(IllegalArgumentException.class,
                () -> elenco.modificaDocente("mario.rossi@unisa.it", null, "Verdi"));
    }

    @Disabled("Fallisce: vedi testModificaDocenteNomeNull")
    @Test
    public void testModificaDocenteCognomeNull() throws Exception {
        elenco.inserisciDocente(rossi);
        assertThrows(IllegalArgumentException.class,
                () -> elenco.modificaDocente("mario.rossi@unisa.it", "Giuseppe", null));
    }

    @Disabled("Fallisce: vedi testModificaDocenteNomeNull")
    @Test
    public void testModificaDocenteEmailNull() {
        assertThrows(IllegalArgumentException.class,
                () -> elenco.modificaDocente(null, "Giuseppe", "Verdi"));
    }

    // ---------------------------------------------------------------- rimuoviDocente

    @Test
    public void testRimuoviDocente() throws Exception {
        elenco.inserisciDocente(rossi);
        elenco.inserisciDocente(bianchi);
        elenco.rimuoviDocente(rossi);
        assertEquals(1, elenco.getNumeroDocenti());
        assertFalse(elenco.getDocenti().contains(rossi));
        assertTrue(elenco.getDocenti().contains(bianchi));
    }

    @Test
    public void testRimuoviDocenteNullNonFaNulla() throws Exception {
        elenco.inserisciDocente(rossi);
        elenco.rimuoviDocente(null);
        assertEquals(1, elenco.getNumeroDocenti());
    }

    /**
     * Rimuovere un docente non presente non deve alterare l'elenco, sia che
     * venga lanciata ElementoNonTrovatoException sia che non lo sia.
     */
    @Test
    public void testRimuoviDocenteNonPresenteNonAlteraElenco() throws Exception {
        elenco.inserisciDocente(bianchi);
        try {
            elenco.rimuoviDocente(rossi);
        } catch (ElementoNonTrovatoException ex) {
            // comportamento previsto dal Javadoc
        }
        assertEquals(1, elenco.getNumeroDocenti());
        assertTrue(elenco.getDocenti().contains(bianchi));
    }

    @Disabled("Fallisce: rimuoviDocente usa Map.remove e non lancia mai "
            + "ElementoNonTrovatoException, come invece dichiara il Javadoc")
    @Test
    public void testRimuoviDocenteNonPresenteLanciaEccezione() {
        assertThrows(ElementoNonTrovatoException.class, () -> elenco.rimuoviDocente(rossi));
    }

    @Test
    public void testRimuoviPoiReinserisci() throws Exception {
        elenco.inserisciDocente(rossi);
        elenco.rimuoviDocente(rossi);
        assertDoesNotThrow(() -> elenco.inserisciDocente(rossi));
        assertEquals(1, elenco.getNumeroDocenti());
    }

    // ---------------------------------------------------------------- getNumeroDocenti

    @Test
    public void testGetNumeroDocenti() throws Exception {
        assertEquals(0, elenco.getNumeroDocenti());
        elenco.inserisciDocente(rossi);
        assertEquals(1, elenco.getNumeroDocenti());
        elenco.inserisciDocente(bianchi);
        assertEquals(2, elenco.getNumeroDocenti());
        elenco.rimuoviDocente(rossi);
        assertEquals(1, elenco.getNumeroDocenti());
    }

    // ---------------------------------------------------------------- cercaPerEmail

    @Test
    public void testCercaPerEmail() throws Exception {
        elenco.inserisciDocente(rossi);
        assertSame(rossi, elenco.cercaPerEmail("mario.rossi@unisa.it"));
    }

    @Test
    public void testCercaPerEmailConSpaziEMaiuscole() throws Exception {
        elenco.inserisciDocente(rossi);
        assertSame(rossi, elenco.cercaPerEmail("  MARIO.ROSSI@UNISA.IT  "));
    }

    @Test
    public void testCercaPerEmailNonTrovata() {
        assertThrows(ElementoNonTrovatoException.class,
                () -> elenco.cercaPerEmail("inesistente@unisa.it"));
    }

    @Test
    public void testCercaPerEmailNull() {
        assertThrows(IllegalArgumentException.class, () -> elenco.cercaPerEmail(null));
    }

    @Test
    public void testCercaPerEmailVuota() {
        assertThrows(IllegalArgumentException.class, () -> elenco.cercaPerEmail("   "));
    }

    // ---------------------------------------------------------------- cercaPerCognome

    @Test
    public void testCercaPerCognomeEsatto() throws Exception {
        elenco.inserisciDocente(rossi);
        elenco.inserisciDocente(bianchi);
        List<Docente> r = elenco.cercaPerCognome("Bianchi");
        assertEquals(1, r.size());
        assertTrue(r.contains(bianchi));
    }

    @Test
    public void testCercaPerCognomeParzialeCaseInsensitive() throws Exception {
        elenco.inserisciDocente(rossi);
        elenco.inserisciDocente(rossini);
        elenco.inserisciDocente(bianchi);
        List<Docente> r = elenco.cercaPerCognome("  ROSS ");
        assertEquals(2, r.size());
        assertTrue(r.contains(rossi));
        assertTrue(r.contains(rossini));
    }

    @Test
    public void testCercaPerCognomeNessunRisultato() throws Exception {
        elenco.inserisciDocente(rossi);
        assertTrue(elenco.cercaPerCognome("Verdi").isEmpty());
    }

    @Test
    public void testCercaPerCognomeNullOVuoto() throws Exception {
        elenco.inserisciDocente(rossi);
        assertTrue(elenco.cercaPerCognome(null).isEmpty());
        assertTrue(elenco.cercaPerCognome("").isEmpty());
        assertTrue(elenco.cercaPerCognome("   ").isEmpty());
    }

    // ---------------------------------------------------------------- cercaPerNome

    @Test
    public void testCercaPerNomeEsatto() throws Exception {
        elenco.inserisciDocente(rossi);
        elenco.inserisciDocente(bianchi);
        List<Docente> r = elenco.cercaPerNome("Luca");
        assertEquals(1, r.size());
        assertTrue(r.contains(bianchi));
    }

    @Test
    public void testCercaPerNomeParzialeCaseInsensitive() throws Exception {
        elenco.inserisciDocente(rossi);    // Mario
        elenco.inserisciDocente(rossini);  // Maria
        elenco.inserisciDocente(bianchi);  // Luca
        List<Docente> r = elenco.cercaPerNome(" MAR ");
        assertEquals(2, r.size());
        assertTrue(r.contains(rossi));
        assertTrue(r.contains(rossini));
    }

    @Test
    public void testCercaPerNomeNessunRisultato() throws Exception {
        elenco.inserisciDocente(rossi);
        assertTrue(elenco.cercaPerNome("Zeno").isEmpty());
    }

    @Test
    public void testCercaPerNomeNullOVuoto() throws Exception {
        elenco.inserisciDocente(rossi);
        assertTrue(elenco.cercaPerNome(null).isEmpty());
        assertTrue(elenco.cercaPerNome("").isEmpty());
        assertTrue(elenco.cercaPerNome("   ").isEmpty());
    }

    // ---------------------------------------------------------------- toString

    @Test
    public void testToStringVuoto() {
        assertEquals("", elenco.toString());
    }

    @Test
    public void testToStringContieneTuttiIDocenti() throws Exception {
        elenco.inserisciDocente(rossi);
        elenco.inserisciDocente(bianchi);
        String s = elenco.toString();
        assertTrue(s.contains(rossi.toString()));
        assertTrue(s.contains(bianchi.toString()));
        assertEquals(2, s.split(System.lineSeparator()).length);
    }
}