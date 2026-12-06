/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.ingsoft.prenotazioneaule.exceptions;

/**
 *
 * @author Gionatan
 */
public class ElementoInUsoException extends Exception {

    /**
     * Creates a new instance of <code>ElementoInUsoException</code> without
     * detail message.
     */
    public ElementoInUsoException() {
    }

    /**
     * Constructs an instance of <code>ElementoInUsoException</code> with the
     * specified detail message.
     *
     * @param msg the detail message.
     */
    public ElementoInUsoException(String msg) {
        super(msg);
    }
}
