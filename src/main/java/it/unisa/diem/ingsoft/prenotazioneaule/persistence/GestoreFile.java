/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.ingsoft.prenotazioneaule.persistence;

import it.unisa.diem.ingsoft.prenotazioneaule.exceptions.ElementoDuplicatoException;
import it.unisa.diem.ingsoft.prenotazioneaule.model.Aula;
import it.unisa.diem.ingsoft.prenotazioneaule.model.Docente;
import it.unisa.diem.ingsoft.prenotazioneaule.model.ElencoAule;
import it.unisa.diem.ingsoft.prenotazioneaule.model.ElencoDocenti;
import it.unisa.diem.ingsoft.prenotazioneaule.model.ElencoPrenotazioni;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

/**
 *
 * @author Christian
 */
public class GestoreFile {

    /**
     * @brief Costruttore della classe GestoreFile.
     * @return Un oggetto GestoreFile.
     */
    public GestoreFile() {
    }

    /**
     * @brief Legge l'elenco dei docenti da un file OBJ.
     * @param nomefile Percorso del file da leggere.
     * @return L'elenco dei docenti contenuto nel file.
     * @throws IOException Se il file manca, è illeggibile o contiene un tipo
     * inatteso.
     */
    public static ElencoDocenti leggiDocenti(String nomefile) throws IOException {
        try (BufferedInputStream buffer = new BufferedInputStream(new FileInputStream(nomefile));
                ObjectInputStream input = new ObjectInputStream(buffer)) {
            Object oggetto = input.readObject();

            if (!(oggetto instanceof ElencoDocenti)) {
                throw new IOException("Il file non contiene un elenco di docenti: " + nomefile);
            }

            return (ElencoDocenti) oggetto;
        } catch (ClassNotFoundException ex) {
            throw new IOException("Impossibile ricostruire l'elenco di docenti da " + nomefile, ex);
        }
    }

    /**
     * @brief Legge l'elenco delle aule da un file OBJ.
     * @param nomefile Percorso del file da leggere.
     * @return L'elenco delle aule contenuto nel file.
     * @throws IOException Se il file manca, è illeggibile o contiene un tipo
     * inatteso.
     */
    public static ElencoAule leggiAule(String nomefile) throws IOException {
        try (BufferedInputStream buffer = new BufferedInputStream(new FileInputStream(nomefile));
                ObjectInputStream input = new ObjectInputStream(buffer)) {
            Object oggetto = input.readObject();

            if (!(oggetto instanceof ElencoAule)) {
                throw new IOException("Il file non contiene un elenco di aule: " + nomefile);
            }

            return (ElencoAule) oggetto;
        } catch (ClassNotFoundException ex) {
            throw new IOException("Impossibile ricostruire l'elenco di aule da " + nomefile, ex);
        }
    }

    /**
     * @brief Legge l'elenco delle prenotazioni da un file OBJ.
     * @param nomefile Percorso del file da leggere.
     * @return L'elenco delle prenotazioni contenuto nel file.
     * @throws IOException Se il file manca, è illeggibile o contiene un tipo
     * inatteso.
     */
    public static ElencoPrenotazioni leggiPrenotazioni(String nomefile) throws IOException {
        try (BufferedInputStream buffer = new BufferedInputStream(new FileInputStream(nomefile));
                ObjectInputStream input = new ObjectInputStream(buffer)) {
            Object oggetto = input.readObject();

            if (!(oggetto instanceof ElencoPrenotazioni)) {
                throw new IOException("Il file non contiene un elenco di prenotazioni: " + nomefile);
            }

            return (ElencoPrenotazioni) oggetto;
        } catch (ClassNotFoundException ex) {
            throw new IOException("Impossibile ricostruire l'elenco di prenotazioni da " + nomefile, ex);
        }
    }

    /**
     * @brief Salva su file una collection ELencoDocenti.
     * @param docenti Una collection ElencoDocenti.
     * @param nomefile Il nome del file su cui salvare la collezione.
     */
    public static void salvaDocenti(ElencoDocenti docenti, String nomefile) {
        //todo
    }

    /**
     * @brief Salva su file una collection ELencoAule.
     * @param aule Una collection ElencoAule.
     * @param nomefile Il nome del file su cui salvare la collezione.
     */
    public static void salvaAule(ElencoAule aule, String nomefile) {
        //todo
    }

    /**
     * @brief Salva su file una collection ELencoPrenotazioni.
     * @param prenotazioni Una collection ElencoPrenotazioni.
     * @param nomefile Il nome del file su cui salvare la collezione.
     */
    public static void salvaPrenotazioni(ElencoPrenotazioni prenotazioni, String nomefile) {
        //todo
    }
}
