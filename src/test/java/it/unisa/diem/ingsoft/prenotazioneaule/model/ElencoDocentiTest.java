package it.unisa.diem.ingsoft.prenotazioneaule.model;

import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoDuplicatoException;
import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoNonTrovatoException;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ElencoDocentiTest {

    private ElencoDocenti elenco;
    private Docente d1;
    private Docente d2;

    @BeforeEach
    public void setUp() {
        elenco = new ElencoDocenti();
        d1 = new Docente("Mario", "Rossi", "mario.rossi@unisa.it");
        d2 = new Docente("Luigi", "Verdi", "luigi.verdi@unisa.it");
    }

    @Test
    public void testInserisciDocenteEGetNumeroDocenti() throws ElementoDuplicatoException {
        assertEquals(0, elenco.getNumeroDocenti());
        elenco.inserisciDocente(d1);
        assertEquals(1, elenco.getNumeroDocenti());
        elenco.inserisciDocente(d2);
        assertEquals(2, elenco.getNumeroDocenti());
    }

    @Test
    public void testInserisciDocenteNull() throws ElementoDuplicatoException {
        elenco.inserisciDocente(null);
        assertEquals(0, elenco.getNumeroDocenti());
    }

    @Test
    public void testInserisciDocenteDuplicato() throws ElementoDuplicatoException {
        elenco.inserisciDocente(d1);
        Docente dDuplicato = new Docente("Mario2", "Rossi2", "MARIO.ROSSI@UNISA.IT");
        assertThrows(ElementoDuplicatoException.class, () -> elenco.inserisciDocente(dDuplicato));
    }

    @Test
    public void testGetDocenti() throws ElementoDuplicatoException {
        elenco.inserisciDocente(d1);
        elenco.inserisciDocente(d2);
        
        List<Docente> lista = elenco.getDocenti();
        assertEquals(2, lista.size());
        assertTrue(lista.contains(d1));
        assertTrue(lista.contains(d2));
    }

    @Test
    public void testCercaPerEmailValida() throws ElementoDuplicatoException, ElementoNonTrovatoException {
        elenco.inserisciDocente(d1);
        Docente trovato = elenco.cercaPerEmail("  MARIO.ROSSI@UNISA.IT ");
        assertNotNull(trovato);
        assertEquals(d1, trovato);
    }

    @Test
    public void testCercaPerEmailNonTrovata() {
        assertThrows(ElementoNonTrovatoException.class, () -> elenco.cercaPerEmail("nonpresente@unisa.it"));
    }

    @Test
    public void testCercaPerEmailNull() {
        assertThrows(IllegalArgumentException.class, () -> elenco.cercaPerEmail(null));
    }

    @Test
    public void testCercaPerEmailVuota() {
        assertThrows(IllegalArgumentException.class, () -> elenco.cercaPerEmail("   "));
    }

    @Test
    public void testModificaDocenteValida() throws ElementoDuplicatoException, ElementoNonTrovatoException {
        elenco.inserisciDocente(d1);
        elenco.modificaDocente("mario.rossi@unisa.it", "Giovanni", "Bianchi");
        
        Docente modificato = elenco.cercaPerEmail("mario.rossi@unisa.it");
        assertEquals("Giovanni", modificato.getNome());
        assertEquals("Bianchi", modificato.getCognome());
    }

    @Test
    public void testModificaDocenteParametriNonValidi() throws ElementoDuplicatoException {
        elenco.inserisciDocente(d1);
        assertThrows(IllegalArgumentException.class, () -> elenco.modificaDocente("mario.rossi@unisa.it", "", "Bianchi"));
    }

    @Test
    public void testModificaDocenteNonEsistente() {
        assertThrows(ElementoNonTrovatoException.class, () -> elenco.modificaDocente("inesistente@unisa.it", "Giovanni", "Bianchi"));
    }

    @Test
    public void testRimuoviDocente() throws ElementoDuplicatoException, ElementoNonTrovatoException {
        elenco.inserisciDocente(d1);
        assertEquals(1, elenco.getNumeroDocenti());
        
        elenco.rimuoviDocente(d1);
        assertEquals(0, elenco.getNumeroDocenti());
    }

    @Test
    public void testRimuoviDocenteNull() {
        assertDoesNotThrow(() -> elenco.rimuoviDocente(null));
    }

    @Test
    public void testCercaPerCognome() throws ElementoDuplicatoException {
        Docente d3 = new Docente("Giuseppe", "De Rossi", "giuseppe.derossi@unisa.it");
        elenco.inserisciDocente(d1);
        elenco.inserisciDocente(d2);
        elenco.inserisciDocente(d3);

        List<Docente> risultati = elenco.cercaPerCognome("rossi");
        assertEquals(2, risultati.size());
        assertTrue(risultati.contains(d1));
        assertTrue(risultati.contains(d3));

        assertTrue(elenco.cercaPerCognome("").isEmpty());
        assertTrue(elenco.cercaPerCognome(null).isEmpty());
    }

    @Test
    public void testCercaPerNome() throws ElementoDuplicatoException {
        Docente d3 = new Docente("Mariangela", "Neri", "mariangela.neri@unisa.it");
        elenco.inserisciDocente(d1);
        elenco.inserisciDocente(d2);
        elenco.inserisciDocente(d3);

        List<Docente> risultati = elenco.cercaPerNome("MARI");
        assertEquals(2, risultati.size());
        assertTrue(risultati.contains(d1));
        assertTrue(risultati.contains(d3));

        assertTrue(elenco.cercaPerNome("   ").isEmpty());
    }

    @Test
    public void testToString() throws ElementoDuplicatoException {
        elenco.inserisciDocente(d1);
        String output = elenco.toString();
        assertTrue(output.contains(d1.toString()));
    }
}