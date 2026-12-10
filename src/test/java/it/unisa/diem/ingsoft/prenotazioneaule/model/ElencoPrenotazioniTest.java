/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package it.unisa.diem.ingsoft.prenotazioneaule.model;

import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoDuplicatoException;
import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoNonTrovatoException;
import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.SovrapposizioneException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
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
        
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @AfterEach
    public void tearDown() {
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
    public void testModificaPrenotazione_Null() {

        assertThrows(IllegalArgumentException.class,() -> elencoPrenotazioni1.modificaPrenotazione(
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

        assertThrows(ElementoNonTrovatoException.class,() -> elencoPrenotazioni1.modificaPrenotazione(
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

        assertThrows(SovrapposizioneException.class,() -> elencoPrenotazioni1.modificaPrenotazione(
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
        
    }
    
    @Test
    public void testModificaPrenotazione_Duplicata() throws Exception {

        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1);
        elencoPrenotazioni1.inserisciPrenotazione(prenotazione2);

        assertThrows(ElementoDuplicatoException.class,() -> elencoPrenotazioni1.modificaPrenotazione(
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

    /**
     * Test of rimuoviPrenotazione method, of class ElencoPrenotazioni.
     */
    @Test
    public void testRimuoviPrenotazione_Valida() throws Exception {

        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1);

        elencoPrenotazioni1.rimuoviPrenotazione(prenotazione1,false);

        assertTrue(elencoPrenotazioni1.getElencoPrenotazioni().isEmpty());

        assertEquals(0, elencoPrenotazioni1.getNumeroPrenotazioni());
        
    }
    
    /**
     * Test of rimuoviPrenotazione method, of class ElencoPrenotazioni.
     */
    @Test
    public void testRimuoviPrenotazione_Ricorrente_Valida() throws Exception {

        elencoPrenotazioni1.inserisciPrenotazione(prenotazioneRicorrente,3);

        elencoPrenotazioni1.rimuoviPrenotazione(prenotazioneRicorrente,true);

        assertTrue(elencoPrenotazioni1.getElencoPrenotazioni().isEmpty());

        assertEquals(0, elencoPrenotazioni1.getNumeroPrenotazioni());
        
    }
    
    @Test
    public void testRimuoviPrenotazione_Null() {

        assertThrows(IllegalArgumentException.class,() -> elencoPrenotazioni1.rimuoviPrenotazione(null,false));

        assertTrue(elencoPrenotazioni1.getElencoPrenotazioni().isEmpty());
    }
    
    @Test
    public void testRimuoviPrenotazione_Ricorrente_Null() {

        assertThrows(IllegalArgumentException.class,() -> elencoPrenotazioni1.rimuoviPrenotazione(null,true));

        assertTrue(elencoPrenotazioni1.getElencoPrenotazioni().isEmpty());
    }
    
    @Test
    public void testRimuoviPrenotazione_Inesistente() {

        assertThrows(ElementoNonTrovatoException.class,() -> elencoPrenotazioni1.rimuoviPrenotazione(prenotazione1,false));

        assertTrue(elencoPrenotazioni1.getElencoPrenotazioni().isEmpty());
    }
    
    @Test
    public void testRimuoviPrenotazione_Ricorrente_Inesistente() {

        assertThrows(ElementoNonTrovatoException.class,() -> elencoPrenotazioni1.rimuoviPrenotazione(prenotazioneRicorrente,true));

        assertTrue(elencoPrenotazioni1.getElencoPrenotazioni().isEmpty());
    }


    /**
     * Test of cercaPrenotazione method, of class ElencoPrenotazioni.
     */
    @Test
    public void testCercaPrenotazione_Valida() throws Exception {
        
        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1);
        
        Prenotazione pTrovata;
        
        pTrovata=assertDoesNotThrow( () ->(
                elencoPrenotazioni1.cercaPrenotazione(prenotazione1.getAula(), prenotazione1.getData(), prenotazione1.getOraInizio())
            )
        );
        
        assertEquals(pTrovata,prenotazione1);
        
    }
    
    @Test
    public void testCercaPrenotazione_Null() throws Exception {
        
        assertThrows(IllegalArgumentException.class, () ->
                elencoPrenotazioni1.cercaPrenotazione(null, prenotazione1.getData(), prenotazione1.getOraInizio())
        );

        assertThrows(IllegalArgumentException.class, () ->
            elencoPrenotazioni1.cercaPrenotazione(prenotazione1.getAula(), null, prenotazione1.getOraInizio())
        );

        assertThrows(IllegalArgumentException.class, () ->
            elencoPrenotazioni1.cercaPrenotazione(prenotazione1.getAula(), prenotazione1.getData(), null)
        );

    }
    
    @Test
    public void testCercaPrenotazione_ElementoNonTrovato(){
        
        assertThrows(ElementoNonTrovatoException.class, () ->
            elencoPrenotazioni1.cercaPrenotazione(prenotazione1.getAula(), prenotazione1.getData(), prenotazione1.getOraInizio())
        );
        
    }

    /**
     * Test of cercaPerDocente method, of class ElencoPrenotazioni.
     */
    @Test
    public void testCercaPerDocente_Valida()throws Exception{
        
        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1);
        
        List<Prenotazione> elencoTrovato = assertDoesNotThrow( () ->elencoPrenotazioni1.cercaPerDocente(docente1));
        
        assertTrue(!elencoTrovato.isEmpty());
        
    }
    
    @Test 
    public void testCercaPerDocente_Null()throws Exception{
        
        assertThrows(IllegalArgumentException.class, () -> elencoPrenotazioni1.cercaPerDocente(null));
        
    }
    
    @Test
    public void testCercaPerDocente_Vuota(){
        
        List<Prenotazione> elencoTrovato = assertDoesNotThrow( () ->elencoPrenotazioni1.cercaPerDocente(docente1));
        
        assertTrue(elencoTrovato.isEmpty());
        
    }
    
    /**
     * Test of cercaPerAula method, of class ElencoPrenotazioni.
     */
    @Test
    public void testCercaPerAula_Valida()throws Exception{
        
        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1);
        
        List<Prenotazione> elencoTrovato = assertDoesNotThrow( () ->elencoPrenotazioni1.cercaPerAula(aula1));
        
        assertTrue(!elencoTrovato.isEmpty());
        
    }
    
    @Test 
    public void testCercaPerAula_Null()throws Exception{
        
        assertThrows(IllegalArgumentException.class, () -> elencoPrenotazioni1.cercaPerAula(null));
        
    }
    
    @Test
    public void testCercaPerAula_Vuota(){
        
        List<Prenotazione> elencoTrovato = assertDoesNotThrow( () ->elencoPrenotazioni1.cercaPerAula(aula1));
        
        assertTrue(elencoTrovato.isEmpty());
        
    }
    
    @Test
    public void testCerca_Valida()throws Exception{
        
        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1);
        
        List<Prenotazione> elencoTrovato = assertDoesNotThrow( () ->elencoPrenotazioni1.cerca(aula1,docente1));
        
        assertTrue(!elencoTrovato.isEmpty());
        
    }
    
    @Test 
    public void testCerca_Null()throws Exception{
        
        elencoPrenotazioni1.inserisciPrenotazione(prenotazione1);
        
        elencoPrenotazioni1.inserisciPrenotazione(prenotazione2);
        
        assertTrue(elencoPrenotazioni1.cerca(null,docente1).contains(prenotazione1) && !elencoPrenotazioni1.cerca(null,docente1).contains(prenotazione2));
        
        assertTrue(elencoPrenotazioni1.cerca(aula1,null).contains(prenotazione1) && !elencoPrenotazioni1.cerca(aula1,null).contains(prenotazione2));
        
    }
    
    @Test
    public void testCerca_Vuota(){
        
        List<Prenotazione> elencoTrovato = assertDoesNotThrow( () ->elencoPrenotazioni1.cerca(aula1,docente1));
        
        assertTrue(elencoTrovato.isEmpty());
        
    }
    
}
