/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.ingsoft.prenotazioneaule.model;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

/**
 *
 * @author Gionatan
 */
public class AulaTest {
    
    private static final String CODICE = "FINV-07EPTE013";
    private static final String NOME = "Aula B";
    private static final int CAPIENZA = 144;
    private static final String EDIFICIO = "Edificio E2";
    private static final int PIANO = 0;
 
    private Aula aula;
 
    @BeforeEach
    public void setUp() {
        aula = new Aula(CODICE, NOME, CAPIENZA, EDIFICIO, PIANO);
    }
 
    // ---------- Costruttore ----------
 
    @Test
    public void costruttoreValido() {
        assertEquals(CODICE, aula.getCodice());
        assertEquals(NOME, aula.getNome());
        assertEquals(CAPIENZA, aula.getCapienza());
        assertEquals(EDIFICIO, aula.getEdificio());
        assertEquals(PIANO, aula.getPiano());
    }
    
    @Test
    public void costruttoreNormalizza() {
        Aula a = new Aula("  a1b ", "  Nome ", 10, "  Ed ", 0);
        assertEquals("A1B", a.getCodice());
        assertEquals("Nome", a.getNome());
        assertEquals("Ed", a.getEdificio());
    }
    
    @Test
    public void costruttoreAccettaPianoNegativo() {
        Aula a = new Aula("S1", "Seminterrato", 10, "Ed", -1);
        assertEquals(-1, a.getPiano());
    }
    
    @Test
    public void costruttoreCapienzaLimite() {
        assertEquals(1, new Aula("X", "N", 1, "E", 0).getCapienza());
        assertThrows(IllegalArgumentException.class, () -> new Aula("X", "N", 0, "E", 0));
        assertThrows(IllegalArgumentException.class, () -> new Aula("X", "N", -5, "E", 0));
    }
    
    @Test
    public void costruttoreCodiceNonValido() {
        assertThrows(IllegalArgumentException.class, () -> new Aula(null, "N", 10, "E", 0));
        assertThrows(IllegalArgumentException.class, () -> new Aula("", "N", 10, "E", 0));
        assertThrows(IllegalArgumentException.class, () -> new Aula("   ", "N", 10, "E", 0));
    }
    
    @Test
    public void costruttoreNomeNonValido() {
        assertThrows(IllegalArgumentException.class, () -> new Aula("C", null, 10, "E", 0));
        assertThrows(IllegalArgumentException.class, () -> new Aula("C", "", 10, "E", 0));
        assertThrows(IllegalArgumentException.class, () -> new Aula("C", "   ", 10, "E", 0));
    }
 
    @Test
    public void costruttoreEdificioNonValido() {
        assertThrows(IllegalArgumentException.class, () -> new Aula("C", "N", 10, null, 0));
        assertThrows(IllegalArgumentException.class, () -> new Aula("C", "N", 10, "", 0));
        assertThrows(IllegalArgumentException.class, () -> new Aula("C", "N", 10, "   ", 0));
    }
    
    // ---------- Setter ----------
 
    @Test
    public void setNomeValido() {
        aula.setNome("  Nuovo  ");
        assertEquals("Nuovo", aula.getNome());
    }
    
    @Test
    public void setEdificioValido() {
        aula.setEdificio("  Edificio P ");
        assertEquals("Edificio P", aula.getEdificio());
    }
    
    @Test
    public void setCapienzaValida() {
        aula.setCapienza(1);
        assertEquals(1, aula.getCapienza());
    }
    
    @Test
    public void setPianoAccettaQualsiasiValore() {
        aula.setPiano(-3);
        assertEquals(-3, aula.getPiano());
        aula.setPiano(0);
        assertEquals(0, aula.getPiano());
        aula.setPiano(10);
        assertEquals(10, aula.getPiano());
    }
    
     @Test
    public void setNomeNonValidoLasciaInvariato() {
        assertThrows(IllegalArgumentException.class, () -> aula.setNome(null));
        assertThrows(IllegalArgumentException.class, () -> aula.setNome(""));
        assertThrows(IllegalArgumentException.class, () -> aula.setNome("   "));
        assertEquals(NOME, aula.getNome());
    }
    
    @Test
    public void setEdificioNonValidoLasciaInvariato() {
        assertThrows(IllegalArgumentException.class, () -> aula.setEdificio(null));
        assertThrows(IllegalArgumentException.class, () -> aula.setEdificio(""));
        assertThrows(IllegalArgumentException.class, () -> aula.setEdificio("   "));
        assertEquals(EDIFICIO, aula.getEdificio());
    }
    
    @Test
    public void setCapienzaNonValidaLasciaInvariata() {
        assertThrows(IllegalArgumentException.class, () -> aula.setCapienza(0));
        assertThrows(IllegalArgumentException.class, () -> aula.setCapienza(-1));
        assertEquals(CAPIENZA, aula.getCapienza());
    }
    
    // ---------- normalizzaCodice ----------
 
    @Test
    public void normalizzaCodiceTrimEMaiuscolo() {
        assertEquals("AB1", Aula.normalizzaCodice("  ab1 "));
    }
    
    // ---------- equals / hashCode ----------
 
    @Test
    public void equalsRiflessiva() {
        assertEquals(aula, aula);
    }
 
    @Test
    public void equalsNullEAltroTipo() {
        assertNotEquals(null, aula);
        assertNotEquals(CODICE, aula);
    }
 
    @Test
    public void equalsStessoCodiceAltriCampiDiversi() {
        Aula altra = new Aula(CODICE, "Altro", 5, "Altro Ed", 9);
        assertEquals(aula, altra);
        assertEquals(altra, aula);
        assertEquals(aula.hashCode(), altra.hashCode());
    }
 
    @Test
    public void equalsCodiciDiversi() {
        Aula altra = new Aula("FINV-0000000", NOME, CAPIENZA, EDIFICIO, PIANO);
        assertNotEquals(aula, altra);
    }
 
    @Test
    public void equalsCodiciDiversiSoloPerMaiuscoleESpazi() {
        Aula altra = new Aula("  finv-07epte013 ", "X", 1, "Y", 0);
        assertEquals(aula, altra);
        assertEquals(aula.hashCode(), altra.hashCode());
    }
    
    // ---------- Serializzazione ----------
 
    @Test
    public void serializzazioneRoundTrip() throws Exception {
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        try (ObjectOutputStream oos = new ObjectOutputStream(bos)) {
            oos.writeObject(aula);
        }
        Aula letta;
        try (ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(bos.toByteArray()))) {
            letta = (Aula) ois.readObject();
        }
        assertEquals(aula, letta);
        assertEquals(aula.getNome(), letta.getNome());
        assertEquals(aula.getCapienza(), letta.getCapienza());
        assertEquals(aula.getEdificio(), letta.getEdificio());
        assertEquals(aula.getPiano(), letta.getPiano());
    }
    
}
