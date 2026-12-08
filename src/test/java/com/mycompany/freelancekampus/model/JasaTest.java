package com.mycompany.freelancekampus.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;


public class JasaTest {
    private final Penyedia penyedia = new Penyedia("Zahra", "z@mail.com", "Desain");

    @Test
    void testRingkasJasaNormal() {
        Jasa jasa = new Jasa("Logo", "Desain", 50000, penyedia);

        assertEquals("1. Logo | Desain | Rp50000 | oleh Zahra", jasa.getRingkas(1));
    }

    @Test
    void testHargaBatasNolMelemparException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Jasa("Logo", "Desain", 0, penyedia));
    }

    @Test
    void testHargaNegatifMelemparException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Jasa("Logo", "Desain", -1000, penyedia));
    }

    @Test
    void testJudulKosongMelemparException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Jasa("  ", "Desain", 50000, penyedia));
    }

    @Test
    void testGetJudul() {
        assertEquals("Logo", new Jasa("Logo", "Desain", 50000, penyedia).getJudul());
    }
}
