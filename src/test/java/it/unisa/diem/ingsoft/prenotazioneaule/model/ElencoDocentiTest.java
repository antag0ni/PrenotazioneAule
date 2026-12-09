package it.unisa.diem.ingsoft.prenotazioneaule.model;
/**
 * @author Vincenzo
 */
import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoDuplicatoException;
import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoNonTrovatoException;
import java.util.List;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class ElencoDocentiTest {

    private ElencoDocenti elenco;
    private Docente d1;
    private Docente d2;

    @Before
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

    @Test(expected = ElementoDuplicatoException.class)
    public void testInserisciDocenteDuplicato() throws ElementoDuplicatoException {
        elenco.inserisciDocente(d1);
        // Tenta di inserire un docente con la stessa email (anche se con nome/cognome diversi o case diverso)
        Docente dDuplicato = new Docente("Mario2", "Rossi2", "MARIO.ROSSI@UNISA.IT");
        elenco.inserisciDocente(dDuplicato);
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
        // La ricerca deve funzionare indipendentemente dal case e con spazi bianchi attorno
        Docente trovato = elenco.cercaPerEmail("  MARIO.ROSSI@UNISA.IT ");
        assertNotNull(trovato);
        assertEquals(d1, trovato);
    }

    @Test(expected = ElementoNonTrovatoException.class)
    public void testCercaPerEmailNonTrovata() throws ElementoNonTrovatoException {
        elenco.cercaPerEmail("nonpresente@unisa.it");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCercaPerEmailNull() throws ElementoNonTrovatoException {
        elenco.cercaPerEmail(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCercaPerEmailVuota() throws ElementoNonTrovatoException {
        elenco.cercaPerEmail("   ");
    }

    @Test
    public void testModificaDocenteValida() throws ElementoDuplicatoException, ElementoNonTrovatoException {
        elenco.inserisciDocente(d1);
        elenco.modificaDocente("mario.rossi@unisa.it", "Giovanni", "Bianchi");
        
        Docente modificato = elenco.cercaPerEmail("mario.rossi@unisa.it");
        assertEquals("Giovanni", modificato.getNome());
        assertEquals("Bianchi", modificato.getCognome());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testModificaDocenteParametriNonValidi() throws ElementoDuplicatoException, ElementoNonTrovatoException {
        elenco.inserisciDocente(d1);
        // Nome vuoto deve sollevare IllegalArgumentException
        elenco.modificaDocente("mario.rossi@unisa.it", "", "Bianchi");
    }

    @Test(expected = ElementoNonTrovatoException.class)
    public void testModificaDocenteNonEsistente() throws ElementoNonTrovatoException {
        elenco.modificaDocente("inesistente@unisa.it", "Giovanni", "Bianchi");
    }

    @Test
    public void testRimuoviDocente() throws ElementoDuplicatoException, ElementoNonTrovatoException {
        elenco.inserisciDocente(d1);
        assertEquals(1, elenco.getNumeroDocenti());
        
        elenco.rimuoviDocente(d1);
        assertEquals(0, elenco.getNumeroDocenti());
    }

    @Test
    public void testRimuoviDocenteNull() throws ElementoNonTrovatoException {
        elenco.rimuoviDocente(null); // Non deve lanciare eccezioni
    }

    @Test
    public void testCercaPerCognome() throws ElementoDuplicatoException {
        Docente d3 = new Docente("Giuseppe", "De Rossi", "giuseppe.derossi@unisa.it");
        elenco.inserisciDocente(d1); // Rossi
        elenco.inserisciDocente(d2); // Verdi
        elenco.inserisciDocente(d3); // De Rossi

        List<Docente> risultati = elenco.cercaPerCognome("rossi");
        assertEquals(2, risultati.size()); // Deve trovare sia Rossi che De Rossi (case-insensitive substring match)
        assertTrue(risultati.contains(d1));
        assertTrue(risultati.contains(d3));

        List<Docente> vuota = elenco.cercaPerCognome("");
        assertTrue(vuota.isEmpty());
        
        List<Docente> nullList = elenco.cercaPerCognome(null);
        assertTrue(nullList.isEmpty());
    }

    @Test
    public void testCercaPerNome() throws ElementoDuplicatoException {
        Docente d3 = new Docente("Mariangela", "Neri", "mariangela.neri@unisa.it");
        elenco.inserisciDocente(d1); // Mario
        elenco.inserisciDocente(d2); // Luigi
        elenco.inserisciDocente(d3); // Mariangela

        List<Docente> risultati = elenco.cercaPerNome("MARI");
        assertEquals(2, risultati.size()); // Trova Mario e Mariangela
        assertTrue(risultati.contains(d1));
        assertTrue(risultati.contains(d3));

        List<Docente> vuota = elenco.cercaPerNome("   ");
        assertTrue(vuota.isEmpty());
    }

    @Test
    public void testToString() throws ElementoDuplicatoException {
        elenco.inserisciDocente(d1);
        String output = elenco.toString();
        assertTrue(output.contains(d1.toString()));
    }
}