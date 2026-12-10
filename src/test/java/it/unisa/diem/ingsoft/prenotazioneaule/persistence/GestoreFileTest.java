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
import it.unisa.diem.ingsoft.prenotazioneaule.model.ElencoPrenotazioni;
import it.unisa.diem.ingsoft.prenotazioneaule.model.Prenotazione;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalTime;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import java.io.IOException;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertFalse;

/**
 * @author Christian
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
     * @brief Verifica che leggiDocenti recuperi i dati da un archivio OBJ
     * valido.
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

    /**
     * @brief Verifica che leggiPrenotazioni recuperi una prenotazione con aula
     * e docente.
     */
    @Test
    public void testLeggiPrenotazioniDaFileObj() throws Exception {
        Aula aula = new Aula("A1", "Prima aula", 30, "Alfa", 2);
        Docente docente = new Docente("Mario", "Rossi", "mario.rossi@unisa.it");
        LocalDate data = LocalDate.of(2026, 12, 10);
        LocalTime inizio = LocalTime.of(9, 0);
        LocalTime fine = LocalTime.of(10, 0);

        ElencoPrenotazioni prenotazioni = new ElencoPrenotazioni();
        prenotazioni.inserisciPrenotazione(new Prenotazione(
                data, inizio, fine, aula, docente, "Lezione", "Analisi", false));

        Path file = Files.createTempFile("prenotazioni-test-", ".obj");
        try {
            try (ObjectOutputStream output = new ObjectOutputStream(
                    new FileOutputStream(file.toFile()))) {
                output.writeObject(prenotazioni);
            }

            ElencoPrenotazioni elencoLetto = GestoreFile.leggiPrenotazioni(file.toString());

            assertNotNull(elencoLetto);
            assertEquals(1, elencoLetto.getNumeroPrenotazioni());
            Prenotazione letta = elencoLetto.getElencoPrenotazioni().get(0);
            assertEquals(data, letta.getData());
            assertEquals(inizio, letta.getOraInizio());
            assertEquals(fine, letta.getOraFine());
            assertEquals("Analisi", letta.getDenominazioneAttivita());
            assertEquals("A1", letta.getAula().getCodice());
            assertEquals("mario.rossi@unisa.it", letta.getDocente().getEmail());
        } finally {
            Files.deleteIfExists(file);
        }
    }

    /**
     * @brief Verifica che salvaAule scriva un elenco leggibile in un nuovo file
     * OBJ.
     */
    @Test
    public void testSalvaAuleInFileObj() throws Exception {
        ElencoAule aule = new ElencoAule();
        aule.inserisciAula(new Aula("A1", "Prima aula", 30, "Alfa", 2));

        Path cartella = Files.createTempDirectory("salva-aule-test-");
        Path file = cartella.resolve("aule.obj");
        try {
            GestoreFile.salvaAule(aule, file.toString());

            ElencoAule elencoSalvato;
            try (FileInputStream stream = new FileInputStream(file.toFile());
                    ObjectInputStream input = new ObjectInputStream(stream)) {
                elencoSalvato = (ElencoAule) input.readObject();
            }

            assertNotNull(elencoSalvato);
            assertEquals(1, elencoSalvato.getNumeroAule());
            Aula aulaSalvata = elencoSalvato.cercaPerCodice("A1");
            assertNotNull(aulaSalvata);
            assertEquals("Prima aula", aulaSalvata.getNome());
            assertEquals(30, aulaSalvata.getCapienza());
            assertEquals("Alfa", aulaSalvata.getEdificio());
            assertEquals(2, aulaSalvata.getPiano());
        } finally {
            Files.deleteIfExists(file);
            Files.deleteIfExists(cartella);
        }
    }

    /**
     * @brief Verifica che salvaDocenti scriva un elenco leggibile in un nuovo
     * file OBJ.
     */
    @Test
    public void testSalvaDocentiInFileObj() throws Exception {
        ElencoDocenti docenti = new ElencoDocenti();
        docenti.inserisciDocente(new Docente("Mario", "Rossi", "mario.rossi@unisa.it"));

        Path cartella = Files.createTempDirectory("salva-docenti-test-");
        Path file = cartella.resolve("docenti.obj");
        try {
            GestoreFile.salvaDocenti(docenti, file.toString());

            ElencoDocenti elencoSalvato;
            try (FileInputStream stream = new FileInputStream(file.toFile());
                    ObjectInputStream input = new ObjectInputStream(stream)) {
                elencoSalvato = (ElencoDocenti) input.readObject();
            }

            assertNotNull(elencoSalvato);
            assertEquals(1, elencoSalvato.getNumeroDocenti());
            Docente docenteSalvato = elencoSalvato.cercaPerEmail("mario.rossi@unisa.it");
            assertNotNull(docenteSalvato);
            assertEquals("Mario", docenteSalvato.getNome());
            assertEquals("Rossi", docenteSalvato.getCognome());
        } finally {
            Files.deleteIfExists(file);
            Files.deleteIfExists(cartella);
        }
    }

    /**
     * @brief Verifica che salvaPrenotazioni scriva una prenotazione con aula e
     * docente.
     */
    @Test
    public void testSalvaPrenotazioniInFileObj() throws Exception {
        Aula aula = new Aula("A1", "Prima aula", 30, "Alfa", 2);
        Docente docente = new Docente("Mario", "Rossi", "mario.rossi@unisa.it");
        LocalDate data = LocalDate.of(2026, 12, 10);
        LocalTime inizio = LocalTime.of(9, 0);
        LocalTime fine = LocalTime.of(10, 0);

        ElencoPrenotazioni prenotazioni = new ElencoPrenotazioni();
        prenotazioni.inserisciPrenotazione(new Prenotazione(
                data, inizio, fine, aula, docente, "Lezione", "Analisi", false));

        Path cartella = Files.createTempDirectory("salva-prenotazioni-test-");
        Path file = cartella.resolve("prenotazioni.obj");
        try {
            GestoreFile.salvaPrenotazioni(prenotazioni, file.toString());

            ElencoPrenotazioni elencoSalvato;
            try (FileInputStream stream = new FileInputStream(file.toFile());
                    ObjectInputStream input = new ObjectInputStream(stream)) {
                elencoSalvato = (ElencoPrenotazioni) input.readObject();
            }

            assertNotNull(elencoSalvato);
            assertEquals(1, elencoSalvato.getNumeroPrenotazioni());
            Prenotazione salvata = elencoSalvato.getElencoPrenotazioni().get(0);
            assertEquals(data, salvata.getData());
            assertEquals(inizio, salvata.getOraInizio());
            assertEquals(fine, salvata.getOraFine());
            assertEquals("Lezione", salvata.getTipoAttivita());
            assertEquals("Analisi", salvata.getDenominazioneAttivita());
            assertEquals("A1", salvata.getAula().getCodice());
            assertEquals("mario.rossi@unisa.it", salvata.getDocente().getEmail());
        } finally {
            Files.deleteIfExists(file);
            Files.deleteIfExists(cartella);
        }
    }

    /**
     * @brief Verifica che il secondo salvataggio sostituisca il contenuto
     * precedente.
     */
    @Test
    public void testSecondoSalvataggioSovrascriveFileObj() throws Exception {
        ElencoDocenti docenti = new ElencoDocenti();
        docenti.inserisciDocente(new Docente("Mario", "Rossi", "mario.rossi@unisa.it"));

        Path cartella = Files.createTempDirectory("sovrascrittura-test-");
        Path file = cartella.resolve("docenti.obj");
        try {
            GestoreFile.salvaDocenti(docenti, file.toString());
            GestoreFile.salvaDocenti(new ElencoDocenti(), file.toString());

            try (FileInputStream stream = new FileInputStream(file.toFile());
                    ObjectInputStream input = new ObjectInputStream(stream)) {
                ElencoDocenti elencoSalvato = (ElencoDocenti) input.readObject();
                assertEquals(0, elencoSalvato.getNumeroDocenti());
            }
        } finally {
            Files.deleteIfExists(file);
            Files.deleteIfExists(cartella);
        }
    }

    /**
     * @brief Verifica che le letture segnalino un file mancante.
     */
    @Test
    public void testLettureRifiutanoFileMancante() throws IOException {
        Path cartella = Files.createTempDirectory("file-mancante-test-");
        String nomefile = cartella.resolve("mancante.obj").toString();
        try {
            assertThrows(IOException.class, () -> GestoreFile.leggiAule(nomefile));
            assertThrows(IOException.class, () -> GestoreFile.leggiDocenti(nomefile));
            assertThrows(IOException.class, () -> GestoreFile.leggiPrenotazioni(nomefile));
        } finally {
            Files.deleteIfExists(cartella);
        }
    }

    /**
     * @brief Verifica che le letture rifiutino un file con un'intestazione OBJ
     * invalida.
     */
    @Test
    public void testLettureRifiutanoFileCorrotto() throws IOException {
        Path file = Files.createTempFile("file-corrotto-test-", ".obj");
        try {
            Files.write(file, new byte[]{0, 0, 0, 0});
            String nomefile = file.toString();

            assertThrows(IOException.class, () -> GestoreFile.leggiAule(nomefile));
            assertThrows(IOException.class, () -> GestoreFile.leggiDocenti(nomefile));
            assertThrows(IOException.class, () -> GestoreFile.leggiPrenotazioni(nomefile));
        } finally {
            Files.deleteIfExists(file);
        }
    }

    /**
     * @brief Verifica che le letture rifiutino un oggetto di tipo inatteso.
     */
    @Test
    public void testLettureRifiutanoTipoErrato() throws IOException {
        Path file = Files.createTempFile("tipo-errato-test-", ".obj");
        try {
            try (ObjectOutputStream output = new ObjectOutputStream(
                    new FileOutputStream(file.toFile()))) {
                output.writeObject("Questo oggetto è una stringa");
            }

            String nomefile = file.toString();
            assertThrows(IOException.class, () -> GestoreFile.leggiAule(nomefile));
            assertThrows(IOException.class, () -> GestoreFile.leggiDocenti(nomefile));
            assertThrows(IOException.class, () -> GestoreFile.leggiPrenotazioni(nomefile));
        } finally {
            Files.deleteIfExists(file);
        }
    }

    /**
     * @brief Verifica che i salvataggi rifiutino un elenco nullo prima di
     * creare il file.
     */
    @Test
    public void testSalvataggiRifiutanoElenchiNulli() throws IOException {
        Path cartella = Files.createTempDirectory("elenco-nullo-test-");
        Path file = cartella.resolve("archivio.obj");
        try {
            String nomefile = file.toString();
            assertThrows(IllegalArgumentException.class,
                    () -> GestoreFile.salvaAule(null, nomefile));
            assertThrows(IllegalArgumentException.class,
                    () -> GestoreFile.salvaDocenti(null, nomefile));
            assertThrows(IllegalArgumentException.class,
                    () -> GestoreFile.salvaPrenotazioni(null, nomefile));
            assertFalse(Files.exists(file));
        } finally {
            Files.deleteIfExists(file);
            Files.deleteIfExists(cartella);
        }
    }

    /**
     * @brief Verifica che il salvataggio rifiuti un percorso nullo o vuoto.
     */
    @Test
    public void testSalvataggioRifiutaPercorsoNulloOVuoto() {
        ElencoAule aule = new ElencoAule();

        assertThrows(IllegalArgumentException.class,
                () -> GestoreFile.salvaAule(aule, null));
        assertThrows(IllegalArgumentException.class,
                () -> GestoreFile.salvaAule(aule, ""));
        assertThrows(IllegalArgumentException.class,
                () -> GestoreFile.salvaAule(aule, "   "));
    }

    /**
     * @brief Verifica che il salvataggio segnali una destinazione che è una
     * cartella.
     */
    @Test
    public void testSalvataggioRifiutaUnaCartellaComeFile() throws IOException {
        Path cartella = Files.createTempDirectory("destinazione-test-");
        try {
            assertThrows(IOException.class,
                    () -> GestoreFile.salvaAule(new ElencoAule(), cartella.toString()));
        } finally {
            Files.deleteIfExists(cartella);
        }
    }
}
