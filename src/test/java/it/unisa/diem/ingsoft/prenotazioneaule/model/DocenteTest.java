package it.unisa.diem.ingsoft.prenotazioneaule.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DocenteTest {

    @Test
    public void testCostruttoreValido() {
        Docente d = new Docente("  Mario ", " Rossi ", "MARIO.ROSSI@UNISA.IT ");
        assertEquals("Mario", d.getNome());
        assertEquals("Rossi", d.getCognome());
        assertEquals("mario.rossi@unisa.it", d.getEmail());
    }

    @Test
    public void testCostruttoreNomeNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Docente(null, "Rossi", "mario.rossi@unisa.it");
        });
    }

    @Test
    public void testCostruttoreCognomeVuoto() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Docente("Mario", "   ", "mario.rossi@unisa.it");
        });
    }

    @Test
    public void testCostruttoreEmailNonValida() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Docente("Mario", "Rossi", "mario.rossiunisa.it");
        });
    }

    @Test
    public void testSetNomeValido() {
        Docente d = new Docente("Mario", "Rossi", "mario.rossi@unisa.it");
        d.setNome(" Luigi ");
        assertEquals("Luigi", d.getNome());
    }

    @Test
    public void testSetNomeNonValido() {
        Docente d = new Docente("Mario", "Rossi", "mario.rossi@unisa.it");
        assertThrows(IllegalArgumentException.class, () -> d.setNome(""));
    }

    @Test
    public void testSetCognomeValido() {
        Docente d = new Docente("Mario", "Rossi", "mario.rossi@unisa.it");
        d.setCognome(" Bianchi ");
        assertEquals("Bianchi", d.getCognome());
    }

    @Test
    public void testSetCognomeNonValido() {
        Docente d = new Docente("Mario", "Rossi", "mario.rossi@unisa.it");
        assertThrows(IllegalArgumentException.class, () -> d.setCognome(null));
    }

    @Test
    public void testControllaEmail() {
        assertTrue(Docente.controllaEmail("test.user@domain.com"));
        assertTrue(Docente.controllaEmail("user123@sub.domain.it"));
        assertFalse(Docente.controllaEmail("email_senza_chiocciola.it"));
        assertFalse(Docente.controllaEmail("email@senzadominio"));
        assertFalse(Docente.controllaEmail(null));
        assertFalse(Docente.controllaEmail("   "));
    }

    @Test
    public void testEqualsEHashCode() {
        Docente d1 = new Docente("Mario", "Rossi", "mario.rossi@unisa.it");
        Docente d2 = new Docente("Luigi", "Verdi", "MARIO.ROSSI@UNISA.IT");
        Docente d3 = new Docente("Mario", "Rossi", "altramail@unisa.it");

        assertEquals(d1, d2);
        assertNotEquals(d1, d3);
        assertEquals(d1.hashCode(), d2.hashCode());
    }

    @Test
    public void testToString() {
        Docente d = new Docente("Mario", "Rossi", "mario.rossi@unisa.it");
        String expected = "Docente: Mario Rossi Email docente: mario.rossi@unisa.it";
        assertEquals(expected, d.toString());
    }
}