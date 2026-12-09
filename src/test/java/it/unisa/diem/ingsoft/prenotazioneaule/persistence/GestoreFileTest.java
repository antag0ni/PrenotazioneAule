/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.ingsoft.prenotazioneaule.persistence;

import it.unisa.diem.ingsoft.prenotazioneaule.model.Aula;
import it.unisa.diem.ingsoft.prenotazioneaule.model.ElencoAule;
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
}
