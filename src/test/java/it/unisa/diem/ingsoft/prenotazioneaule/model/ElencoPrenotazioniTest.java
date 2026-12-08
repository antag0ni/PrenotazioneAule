/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package it.unisa.diem.ingsoft.prenotazioneaule.model;

import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoDuplicatoException;
import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.SovrapposizioneException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author andre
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
    private Prenotazione prenotazioneNull;
    private Prenotazione prenotazioneRicorrente;
    private Prenotazione prenotazioneDuplicata;
    private Prenotazione prenotazioneConflittuale;
    
    public ElencoPrenotazioniTest() {
    }
    
    @BeforeEach
    public void setUp() {

        elencoPrenotazioni1 = new ElencoPrenotazioni();

        // Creazione aule
        aula1 = new Aula("A101","Aula Informatica",30,"Edificio A",1);
        aula2 = new Aula("B202","Aula Magna",100,"Edificio B",2);

        // Creazione docenti
        docente1 = new Docente("Mario","Rossi","mario.rossi@universita.it");
        docente2 = new Docente("Laura","Bianchi","laura.bianchi@universita.it");
        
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

        // Prenotazione che si sovrappone a prenotazione1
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
        
        Prenotazione prenotazioneConflittuale = new Prenotazione(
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
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of getElencoPrenotazioni method, of class ElencoPrenotazioni.
     */
    @Test
    public void testGetElencoPrenotazioni() {
        System.out.println("getElencoPrenotazioni");
        ElencoPrenotazioni instance = new ElencoPrenotazioni();
        ArrayList<Prenotazione> expResult = null;
        ArrayList<Prenotazione> result = instance.getElencoPrenotazioni();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of inserisciPrenotazione method, of class ElencoPrenotazioni.
     */
    @Test
    public void testInserisciPrenotazione_Valida() throws Exception{
        
        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1);
        
        assertTrue(elencoPrenotazioni1.getElencoPrenotazioni().contains(prenotazione1));
    }
    
    /**
     * Test of inserisciPrenotazione method, of class ElencoPrenotazioni.
     */
    @Test
    public void testInserisciPrenotazione_Null(){
        
        assertThrows(IllegalArgumentException.class,() -> elencoPrenotazioni1.inserisciPrenotazione(null));
       
    }
    
    /**
     * Test of inserisciPrenotazione method, of class ElencoPrenotazioni.
     */
    @Test
    public void testInserisciPrenotazione_Duplicata() throws Exception{
        
        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1);
        
        assertThrows(ElementoDuplicatoException.class,() -> elencoPrenotazioni1.inserisciPrenotazione(prenotazione1));
       
    }
    
    /**
     * Test of inserisciPrenotazione method, of class ElencoPrenotazioni.
     */
    @Test
    public void testInserisciPrenotazione_Sovrapposizione() throws Exception{
        
        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1);
        
        assertThrows(SovrapposizioneException.class,() -> elencoPrenotazioni1.inserisciPrenotazione(prenotazioneSovrapponente1));
       
    }

    /**
     * Test of inserisciPrenotazione method, of class ElencoPrenotazioni.
     */
    @Test
    public void testInserisciPrenotazione_Prenotazione_int_Valida() throws Exception {
        
        assertDoesNotThrow(() -> {
            elencoPrenotazioni1.inserisciPrenotazione(prenotazioneRicorrente, 3);
        });

        assertEquals(3, elencoPrenotazioni1.getElencoPrenotazioni().size());
        
    }
    
    
    @Test
    void inserisciPrenotazione_Prenotazione_int_Null() {

        assertThrows(IllegalArgumentException.class,() -> elencoPrenotazioni1.inserisciPrenotazione(null, 3));

        assertTrue(elencoPrenotazioni1.getElencoPrenotazioni().isEmpty());
    }
    
    
    @Test
    void inserisciPrenotazione_Prenotazione_int_ZeroOrNegative() {

        assertThrows(IllegalArgumentException.class,() -> elencoPrenotazioni1.inserisciPrenotazione(prenotazioneRicorrente, 0));

        assertThrows(IllegalArgumentException.class,() -> elencoPrenotazioni1.inserisciPrenotazione(prenotazioneRicorrente, -1));

        assertTrue(elencoPrenotazioni1.getElencoPrenotazioni().isEmpty());
    }

    
    @Test
    void inserisciPrenotazione_Prenotazione_int_Duplicato() throws Exception{

        elencoPrenotazioni1.inserisciPrenotazione(prenotazioneDuplicata, 1);

        assertThrows(ElementoDuplicatoException.class,() -> elencoPrenotazioni1.inserisciPrenotazione(prenotazioneRicorrente, 3));

        assertEquals(1, elencoPrenotazioni1.getElencoPrenotazioni().size());
    }

    
    @Test
    void inserisciPrenotazione_Prenotazione_int_Sovrapposizione() throws Exception{

        elencoPrenotazioni1.inserisciPrenotazione(prenotazioneConflittuale, 1);

        assertThrows(
            SovrapposizioneException.class,
            () -> elencoPrenotazioni1.inserisciPrenotazione(prenotazioneRicorrente, 3)
        );

        assertEquals(1, elencoPrenotazioni1.getElencoPrenotazioni().size());
    }

    /**
     * Test of modificaPrenotazione method, of class ElencoPrenotazioni.
     */
    @Test
    public void testModificaPrenotazione() throws Exception {
        System.out.println("modificaPrenotazione");
        Prenotazione prenotazione = null;
        LocalDate nuovaData = null;
        LocalTime nuovaOraInizio = null;
        LocalTime nuovaOraFine = null;
        Aula nuovaAula = null;
        Docente nuovoDocente = null;
        String nuovoTipoAttivita = "";
        String descrizioneAttivita = "";
        ElencoPrenotazioni instance = new ElencoPrenotazioni();
        instance.modificaPrenotazione(prenotazione, nuovaData, nuovaOraInizio, nuovaOraFine, nuovaAula, nuovoDocente, nuovoTipoAttivita, descrizioneAttivita);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of rimuoviPrenotazione method, of class ElencoPrenotazioni.
     */
    @Test
    public void testRimuoviPrenotazione() throws Exception {
        System.out.println("rimuoviPrenotazione");
        Prenotazione prenotazione = null;
        ElencoPrenotazioni instance = new ElencoPrenotazioni();
        instance.rimuoviPrenotazione(prenotazione);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getNumeroPrenotazioni method, of class ElencoPrenotazioni.
     */
    @Test
    public void testGetNumeroPrenotazioni() {
        System.out.println("getNumeroPrenotazioni");
        ElencoPrenotazioni instance = new ElencoPrenotazioni();
        int expResult = 0;
        int result = instance.getNumeroPrenotazioni();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of cercaPrenotazione method, of class ElencoPrenotazioni.
     */
    @Test
    public void testCercaPrenotazione() throws Exception {
        System.out.println("cercaPrenotazione");
        Aula aula = null;
        LocalDate data = null;
        LocalTime oraInizio = null;
        ElencoPrenotazioni instance = new ElencoPrenotazioni();
        Prenotazione expResult = null;
        Prenotazione result = instance.cercaPrenotazione(aula, data, oraInizio);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of cercaPerDocente method, of class ElencoPrenotazioni.
     */
    @Test
    public void testCercaPerDocente() throws Exception {
        System.out.println("cercaPerDocente");
        Docente docente = null;
        ElencoPrenotazioni instance = new ElencoPrenotazioni();
        List<Prenotazione> expResult = null;
        List<Prenotazione> result = instance.cercaPerDocente(docente);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of cercaPerAula method, of class ElencoPrenotazioni.
     */
    @Test
    public void testCercaPerAula() throws Exception {
        System.out.println("cercaPerAula");
        Aula aula = null;
        ElencoPrenotazioni instance = new ElencoPrenotazioni();
        List<Prenotazione> expResult = null;
        List<Prenotazione> result = instance.cercaPerAula(aula);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of toString method, of class ElencoPrenotazioni.
     */
    @Test
    public void testToString() {
        System.out.println("toString");
        ElencoPrenotazioni instance = new ElencoPrenotazioni();
        String expResult = "";
        String result = instance.toString();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
