package it.unisa.diem.ingsoft.prenotazioneaule.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class ElencoAuleTest {

    @Test
    void cercaPerNomeIgnoraMaiuscole() throws Exception {
        ElencoAule elenco = new ElencoAule();
        Aula aula = new Aula(
                "A101", "Laboratorio Informatica", 30, "Edificio A", 1);
        elenco.inserisciAula(aula);

        List<Aula> risultati = elenco.cercaPerNome("LABORATORIO");

        assertEquals(1, risultati.size());
        assertEquals(aula, risultati.get(0));
    }
}