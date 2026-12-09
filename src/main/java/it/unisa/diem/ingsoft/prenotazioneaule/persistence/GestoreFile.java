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
 * @author Vincenzo
 */
public class GestoreFile {

    /**
     * @brief Costruttore della classe GestoreFile.
     * @return Un oggetto GestoreFile.
     */
    public GestoreFile() {
    }

    /**
     * @brief Costruisce una collection ElencoDocenti a partire da un file.
     * @param[in] nomefile Nome del file con cui popolare la collection.
     */
    public static ElencoDocenti leggiDocenti(String nomefile) {
        //todo
        return null;
    }

    /**
     * @brief Costruisce una collection ElencoAule a partire da un file.
     * @param[in] nomefile Nome del file con cui popolare la collection.
     */
    public static ElencoAule leggiAule(String nomefile) {
        //todo
        return null;
    }

    /**
     * @brief Costruisce una collection incapsulata ElencoPrenoazioni a partire
     * da un file.
     * @param[in] nomefile Nome del file con cui popolare la collection.
     */
    public static ElencoPrenotazioni leggiPrenotazioni(String nomefile) {
        //todo
        return null;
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
