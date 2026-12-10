package it.unisa.diem.ingsoft.prenotazioneaule.model;

import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoDuplicatoException;
import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoNonTrovatoException;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * @author Gionatan
 */
class ElencoAuleTest {

    private ElencoAule elenco;
    private Aula a1;
    private Aula a2;
    private Aula a3;
 
    @BeforeEach
    public void setUp() throws Exception {
        elenco = new ElencoAule();
        a1 = new Aula("FINV-07EPTE013", "Aula B", 144, "Edificio E2", 0);
        a2 = new Aula("FINV-07EP01001", "Aula H", 200, "Edificio E2", 1);
        a3 = new Aula("FSTEC-06P01011", "Laboratorio EasyPC", 15, "Edificio E", 1);
        elenco.inserisciAula(a1);
        elenco.inserisciAula(a2);
        elenco.inserisciAula(a3);
    }
    
    // ---------- Costruttore ----------
 
    @Test
    public void costruttoreCreaElencoVuoto() {
        ElencoAule vuoto = new ElencoAule();
        assertEquals(0, vuoto.getNumeroAule());
        assertTrue(vuoto.getAule().isEmpty());
    }
    
    // ---------- inserisciAula ----------
 
    @Test
    public void inserisciAulaValida() throws Exception {
        Aula nuova = new Aula("NEW-01", "Nuova", 20, "Edificio P", 3);
        elenco.inserisciAula(nuova);
        assertEquals(4, elenco.getNumeroAule());
        assertSame(nuova, elenco.cercaPerCodice("NEW-01"));
    }
 
    @Test
    public void inserisciAulaNullLanciaEccezione() {
        assertThrows(IllegalArgumentException.class, () -> elenco.inserisciAula(null));
        assertEquals(3, elenco.getNumeroAule());
    }
 
    @Test
    public void inserisciAulaDuplicataLanciaEccezione() {
        Aula duplicata = new Aula("FINV-07EPTE013", "Altro", 10, "Altro", 5);
        assertThrows(ElementoDuplicatoException.class, () -> elenco.inserisciAula(duplicata));
        assertEquals(3, elenco.getNumeroAule());
        assertSame(a1, elenco.cercaPerCodice("FINV-07EPTE013"));
    }
 
    @Test
    public void inserisciAulaDuplicataConCodiceScrittoDiversamente() {
        Aula duplicata = new Aula("  finv-07epte013 ", "Altro", 10, "Altro", 5);
        assertThrows(ElementoDuplicatoException.class, () -> elenco.inserisciAula(duplicata));
        assertEquals(3, elenco.getNumeroAule());
    }
    
    // ---------- modificaAula ----------
 
    @Test
    public void modificaAulaValida() throws Exception {
        elenco.modificaAula("FINV-07EPTE013", "  Aula Nuova ", " Edificio X ", 4, 200);
        Aula m = elenco.cercaPerCodice("FINV-07EPTE013");
        assertEquals("FINV-07EPTE013", m.getCodice());
        assertEquals("Aula Nuova", m.getNome());
        assertEquals("Edificio X", m.getEdificio());
        assertEquals(4, m.getPiano());
        assertEquals(200, m.getCapienza());
        assertEquals(3, elenco.getNumeroAule());
    }
 
    @Test
    public void modificaAulaConCodiceNonNormalizzato() throws Exception {
        elenco.modificaAula("  finv-07epte013 ", "Nuovo", "Ed", 1, 10);
        assertEquals("Nuovo", a1.getNome());
    }
 
    @Test
    public void modificaAulaInesistente() {
        assertThrows(ElementoNonTrovatoException.class,
                () -> elenco.modificaAula("COD", "Nome", "Ed", 0, 10));
    }
 
    @Test
    public void modificaAulaCodiceNullOVuoto() {
        assertThrows(ElementoNonTrovatoException.class,
                () -> elenco.modificaAula(null, "Nome", "Ed", 0, 10));
        assertThrows(ElementoNonTrovatoException.class,
                () -> elenco.modificaAula("   ", "Nome", "Ed", 0, 10));
    }
 
    @Test
    public void modificaAulaNomeNonValidoLasciaAulaIntatta() {
        assertThrows(IllegalArgumentException.class,
                () -> elenco.modificaAula("FINV-07EPTE013", null, "Ed", 9, 10));
        assertThrows(IllegalArgumentException.class,
                () -> elenco.modificaAula("FINV-07EPTE013", "   ", "Ed", 9, 10));
        assertAulaB(a1);
    }
 
    @Test
    public void modificaAulaEdificioNonValidoLasciaAulaIntatta() {
        assertThrows(IllegalArgumentException.class,
                () -> elenco.modificaAula("FINV-07EPTE013", "Nome", null, 9, 10));
        assertThrows(IllegalArgumentException.class,
                () -> elenco.modificaAula("FINV-07EPTE013", "Nome", "", 9, 10));
        assertAulaB(a1);
    }
 
    @Test
    public void modificaAulaCapienzaNonValidaLasciaAulaIntatta() {
        assertThrows(IllegalArgumentException.class,
                () -> elenco.modificaAula("FINV-07EPTE013", "Nome", "Ed", 9, 0));
        assertThrows(IllegalArgumentException.class,
                () -> elenco.modificaAula("FINV-07EPTE013", "Nome", "Ed", 9, -5));
        assertAulaB(a1);
    }
 
    @Test
    public void modificaAulaInesistenteHaPrioritaSuValoriNonValidi() {
        assertThrows(ElementoNonTrovatoException.class,
                () -> elenco.modificaAula("XXX", null, null, 0, -1));
    }
 
    private void assertAulaB(Aula a) {
        assertEquals("Aula B", a.getNome());
        assertEquals("Edificio E2", a.getEdificio());
        assertEquals(0, a.getPiano());
        assertEquals(144, a.getCapienza());
    }
    
     // ---------- rimuoviAula ----------
 
    @Test
    public void rimuoviAulaRestituisceAulaERiduceConteggio() throws Exception {
        Aula rimossa = elenco.rimuoviAula("FINV-07EPTE013");
        assertSame(a1, rimossa);
        assertEquals(2, elenco.getNumeroAule());
        assertNull(elenco.cercaPerCodice("FINV-07EPTE013"));
    }
 
    @Test
    public void rimuoviAulaConCodiceNonNormalizzato() throws Exception {
        Aula rimossa = elenco.rimuoviAula("  finv-07ep01001 ");
        assertSame(a2, rimossa);
        assertEquals(2, elenco.getNumeroAule());
    }
 
    @Test
    public void rimuoviAulaInesistente() {
        assertThrows(ElementoNonTrovatoException.class, () -> elenco.rimuoviAula("COD"));
        assertEquals(3, elenco.getNumeroAule());
    }
 
    @Test
    public void rimuoviAulaCodiceNullOVuoto() {
        assertThrows(ElementoNonTrovatoException.class, () -> elenco.rimuoviAula(null));
        assertThrows(ElementoNonTrovatoException.class, () -> elenco.rimuoviAula("  "));
    }
 
    @Test
    public void rimuoviAulaDueVolteLanciaEccezione() throws Exception {
        elenco.rimuoviAula("FINV-07EP01001");
        assertThrows(ElementoNonTrovatoException.class, () -> elenco.rimuoviAula("FINV-07EP01001"));
    }
 
    @Test
    public void dopoRimozioneSiPuoReinserireLoStessoCodice() throws Exception {
        elenco.rimuoviAula("FINV-07EP01001");
        Aula reinserita = new Aula("FINV-07EP01001", "Ripristinata", 10, "Ed", 0);
        elenco.inserisciAula(reinserita);
        assertEquals(3, elenco.getNumeroAule());
        assertEquals("FINV-07EP01001", reinserita.getCodice());
    }
    
    // ---------- getAule / getNumeroAule ----------
 
    @Test
    public void getAuleContieneTutteLeAule() {
        List<Aula> lista = elenco.getAule();
        assertEquals(3, lista.size());
        assertTrue(lista.contains(a1));
        assertTrue(lista.contains(a2));
        assertTrue(lista.contains(a3));
        assertEquals(3, elenco.getNumeroAule());
    }
 
    @Test
    public void getAuleRestituisceCopia() {
        List<Aula> lista = elenco.getAule();
        lista.clear();
        lista.add(new Aula("ALTRA", "Altra", 5, "Ed", 0));
        assertEquals(3, elenco.getNumeroAule());
        assertEquals(3, elenco.getAule().size());
        assertNull(elenco.cercaPerCodice("ALTRA"));
    }
    
    // ---------- cercaPerCodice ----------
 
    @Test
    public void cercaPerCodiceEsistente() {
        assertSame(a1, elenco.cercaPerCodice("FINV-07EPTE013"));
    }
 
    @Test
    public void cercaPerCodiceCaseInsensitiveETrim() {
        assertSame(a1, elenco.cercaPerCodice("  finv-07epte013 "));
    }
 
    @Test
    public void cercaPerCodiceNonValidoORestituisceNull() {
        assertNull(elenco.cercaPerCodice(null));
        assertNull(elenco.cercaPerCodice(""));
        assertNull(elenco.cercaPerCodice("   "));
        assertNull(elenco.cercaPerCodice("XXX"));
    }
 
    // ---------- cercaPerNome ----------
 
    @Test
    public void cercaPerNomeNullOVuotoRestituisceListaVuota() {
        assertTrue(elenco.cercaPerNome(null).isEmpty());
        assertTrue(elenco.cercaPerNome("").isEmpty());
        assertTrue(elenco.cercaPerNome("   ").isEmpty());
    }
 
    @Test
    public void cercaPerNomeSottostringaCaseInsensitive() {
        List<Aula> r = elenco.cercaPerNome("  AULA ");
        assertEquals(2, r.size());
        assertTrue(r.contains(a1));
        assertTrue(r.contains(a2));
    }
 
    @Test
    public void cercaPerNomeSingoloRisultato() {
        List<Aula> r = elenco.cercaPerNome("laboratorio");
        assertEquals(1, r.size());
        assertSame(a3, r.get(0));
    }
 
    @Test
    public void cercaPerNomeNessunRisultato() {
        assertTrue(elenco.cercaPerNome("inesistente").isEmpty());
    }
 
    // ---------- cercaPerCapienzaMinima ----------
 
    @Test
    public void cercaPerCapienzaMinimaNonValida() {
        assertThrows(IllegalArgumentException.class, () -> elenco.cercaPerCapienzaMinima(0));
        assertThrows(IllegalArgumentException.class, () -> elenco.cercaPerCapienzaMinima(-1));
    }
 
    @Test
    public void cercaPerCapienzaMinimaIncludeValoreUguale() {
        List<Aula> r = elenco.cercaPerCapienzaMinima(144);
        assertEquals(2, r.size());
        assertTrue(r.contains(a1));
        assertTrue(r.contains(a2));
    }
 
    @Test
    public void cercaPerCapienzaMinimaEscludeValoriInferiori() {
        List<Aula> r = elenco.cercaPerCapienzaMinima(145);
        assertEquals(1, r.size());
        assertSame(a2, r.get(0));
    }
 
    @Test
    public void cercaPerCapienzaMinimaTutte() {
        assertEquals(3, elenco.cercaPerCapienzaMinima(1).size());
    }
 
    @Test
    public void cercaPerCapienzaMinimaNessunRisultato() {
        assertTrue(elenco.cercaPerCapienzaMinima(1000).isEmpty());
    }
    
    // ---------- cerca ----------
 
    @Test
    public void cercaSenzaCriteriRestituisceTutte() {
        assertEquals(3, elenco.cerca(null, null, null).size());
    }
 
    @Test
    public void cercaStringheVuoteOSpaziIgnorate() {
        assertEquals(3, elenco.cerca("", "   ", null).size());
    }
 
    @Test
    public void cercaSoloPerCodice() {
        List<Aula> r = elenco.cerca("FSTEC-06P01011", null, null);
        assertEquals(1, r.size());
        assertSame(a3, r.get(0));
    }
 
    @Test
    public void cercaSoloPerCodiceInesistente() {
        assertTrue(elenco.cerca("COD", null, null).isEmpty());
    }
 
    @Test
    public void cercaSoloPerNome() {
        List<Aula> r = elenco.cerca(null, "aula", null);
        assertEquals(2, r.size());
        assertTrue(r.contains(a1));
        assertTrue(r.contains(a2));
    }
 
    @Test
    public void cercaSoloPerCapienza() {
        List<Aula> r = elenco.cerca(null, null, 100);
        assertEquals(2, r.size());
        assertTrue(r.contains(a1));
        assertTrue(r.contains(a2));
    }
 
    @Test
    public void cercaCodiceENomeInAnd() {
        List<Aula> r = elenco.cerca("FINV-07EPTE013", "aula", null);
        assertEquals(1, r.size());
        assertSame(a1, r.get(0));
    }
 
    @Test
    public void cercaNomeECapienzaInAnd() {
        List<Aula> r = elenco.cerca(null, "aula", 200);
        assertEquals(1, r.size());
        assertSame(a2, r.get(0));
    }
 
    @Test
    public void cercaTuttiICriteri() {
        List<Aula> r = elenco.cerca("FINV-07EPTE013", "aula b", 144);
        assertEquals(1, r.size());
        assertSame(a1, r.get(0));
    }
 
    @Test
    public void cercaCriteriIncompatibiliRestituisceListaVuota() {
        assertTrue(elenco.cerca("FINV-07EPTE013", "laboratorio", null).isEmpty());
        assertTrue(elenco.cerca("FINV-07EP01001", null, 300).isEmpty());
        assertTrue(elenco.cerca(null, "laboratorio", 100).isEmpty());
    }
 
    @Test
    public void cercaCapienzaNonValidaLanciaEccezione() {
        assertThrows(IllegalArgumentException.class, () -> elenco.cerca(null, null, 0));
        assertThrows(IllegalArgumentException.class, () -> elenco.cerca(null, null, -3));
    }
 
    @Test
    public void cercaCapienzaNonValidaLanciaEccezioneAncheSeAltriCriteriDannoVuoto() {
        assertThrows(IllegalArgumentException.class, () -> elenco.cerca("COD", null, 0));
    }
 
    @Test
    public void cercaNonModificaLElenco() {
        List<Aula> r = elenco.cerca(null, null, null);
        r.clear();
        assertEquals(3, elenco.getNumeroAule());
    }
    
    // ---------- Serializzazione ----------
 
    @Test
    public void serializzazioneRoundTrip() throws Exception {
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        try (ObjectOutputStream oos = new ObjectOutputStream(bos)) {
            oos.writeObject(elenco);
        }
        ElencoAule letto;
        try (ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(bos.toByteArray()))) {
            letto = (ElencoAule) ois.readObject();
        }
        assertEquals(3, letto.getNumeroAule());
        assertEquals(a1, letto.cercaPerCodice("FINV-07EPTE013"));
        assertEquals("Aula H", letto.cercaPerCodice("FINV-07EP01001").getNome());
    }
}