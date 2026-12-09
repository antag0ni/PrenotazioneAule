/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.ingsoft.prenotazioneaule.persistence;

import it.unisa.diem.ingsoft.prenotazioneaule.model.Aula;
import it.unisa.diem.ingsoft.prenotazioneaule.model.Docente;
import it.unisa.diem.ingsoft.prenotazioneaule.model.ElencoAule;
import it.unisa.diem.ingsoft.prenotazioneaule.model.ElencoDocenti;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * @author guada
 */
public class GestoreFileTest {

    @Test
    public void testLeggiAuleDaFileObj() throws Exception {
        ElencoAule aule = new ElencoAule();
        aule.inserisciAula(new Aula("A1", "Prima aula", 30, "Alfa", 2));

        Path file = Files.createTempFile("aule-test-", ".obj");
        try {
            try (ObjectOutputStream output = new ObjectOutputStream(
                    new FileOutputStream(file.toFile()))) {
                output.writeObject(aule);
            }

            ElencoAule elencoLetto = GestoreFile.leggiAule(file.toString());

            assertNotNull(elencoLetto);
            assertEquals(1, elencoLetto.getNumeroAule());
            Aula aulaLetta = elencoLetto.cercaPerCodice("A1");
            assertNotNull(aulaLetta);
            assertEquals("Prima aula", aulaLetta.getNome());
            assertEquals(30, aulaLetta.getCapienza());
            assertEquals("Alfa", aulaLetta.getEdificio());
            assertEquals(2, aulaLetta.getPiano());
        } finally {
            Files.deleteIfExists(file);
        }
    }

    /**
     * @brief Verifica che leggiDocenti recuperi i dati da un archivio OBJ valido.
     */
    @Test
    public void testLeggiDocentiDaFileObj() throws Exception {
        ElencoDocenti docenti = new ElencoDocenti();
        docenti.inserisciDocente(new Docente("Mario", "Rossi", "mario.rossi@unisa.it"));

        Path file = Files.createTempFile("docenti-test-", ".obj");
        try {
            try (ObjectOutputStream output = new ObjectOutputStream(
                    new FileOutputStream(file.toFile()))) {
                output.writeObject(docenti);
            }

            ElencoDocenti elencoLetto = GestoreFile.leggiDocenti(file.toString());

            assertNotNull(elencoLetto);
            assertEquals(1, elencoLetto.getNumeroDocenti());
            Docente docenteLetto = elencoLetto.cercaPerEmail("mario.rossi@unisa.it");
            assertNotNull(docenteLetto);
            assertEquals("Mario", docenteLetto.getNome());
            assertEquals("Rossi", docenteLetto.getCognome());
        } finally {
            Files.deleteIfExists(file);
        }
    }
}