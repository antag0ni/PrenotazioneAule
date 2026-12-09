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
import java.io.BufferedOutputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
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
     * @brief Scrive un elenco serializzabile in un file OBJ.
     * @details Se il file esiste, il suo contenuto viene sovrascritto.
     * @param elenco Elenco da scrivere.
     * @param nomefile Percorso del file di destinazione.
     * @throws IllegalArgumentException Se il percorso è nullo o vuoto.
     * @throws IOException Se l'apertura o la scrittura del file fallisce.
     */
    private static void scriviElenco(Serializable elenco, String nomefile) throws IOException {
        if (nomefile == null || nomefile.trim().isEmpty()) {
            throw new IllegalArgumentException("Il percorso del file è obbligatorio.");
        }

        try (BufferedOutputStream buffer = new BufferedOutputStream(new FileOutputStream(nomefile));
                ObjectOutputStream output = new ObjectOutputStream(buffer)) {
            output.writeObject(elenco);
        }
    }

    /**
     * @brief Salva l'elenco dei docenti in un file OBJ.
     * @param docenti Elenco dei docenti da salvare.
     * @param nomefile Percorso del file di destinazione.
     * @throws IOException Se la scrittura fallisce.
     */
    public static void salvaDocenti(ElencoDocenti docenti, String nomefile) throws IOException {
        if (docenti == null) {
            throw new IllegalArgumentException("L'elenco dei docenti è obbligatorio.");
        }
        scriviElenco(docenti, nomefile);
    }

    /**
     * @brief Salva l'elenco delle aule in un file OBJ.
     * @param aule Elenco delle aule da salvare.
     * @param nomefile Percorso del file di destinazione.
     * @throws IOException Se la scrittura fallisce.
     */
    public static void salvaAule(ElencoAule aule, String nomefile) throws IOException {
        if (aule == null) {
            throw new IllegalArgumentException("L'elenco delle aule è obbligatorio.");
        }
        scriviElenco(aule, nomefile);
    }

    /**
     * @brief Salva l'elenco delle prenotazioni in un file OBJ.
     * @param prenotazioni Elenco delle prenotazioni da salvare.
     * @param nomefile Percorso del file di destinazione.
     * @throws IOException Se la scrittura fallisce.
     */
    public static void salvaPrenotazioni(ElencoPrenotazioni prenotazioni, String nomefile)
            throws IOException {
        if (prenotazioni == null) {
            throw new IllegalArgumentException("L'elenco delle prenotazioni è obbligatorio.");
        }
        scriviElenco(prenotazioni, nomefile);
    }
}