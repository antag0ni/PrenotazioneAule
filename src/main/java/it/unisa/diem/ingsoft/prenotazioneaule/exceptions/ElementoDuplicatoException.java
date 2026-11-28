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
public class ElementoDuplicatoException extends Exception {

    /**
     * Creates a new instance of <code>ElementoDuplicatoException</code> without
     * detail message.
     */
    public ElementoDuplicatoException() {
    }

    /**
     * Constructs an instance of <code>ElementoDuplicatoException</code> with
     * the specified detail message.
     *
     * @param msg the detail message.
     */
    public ElementoDuplicatoException(String msg) {
        super(msg);
    }
}
