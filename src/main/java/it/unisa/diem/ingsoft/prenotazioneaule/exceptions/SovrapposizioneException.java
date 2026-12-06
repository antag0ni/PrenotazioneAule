/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.ingsoft.prenotazioneaule.exceptions;

/**
 *
 * @author Vincenzo
 */
public class SovrapposizioneException extends Exception {

    /**
     * Creates a new instance of <code>SovrapposizioneException</code> without
     * detail message.
     */
    public SovrapposizioneException() {
    }

    /**
     * Constructs an instance of <code>SovrapposizioneException</code> with the
     * specified detail message.
     *
     * @param msg the detail message.
     */
    public SovrapposizioneException(String msg) {
        super(msg);
    }
}
