package com.mycompany.freelancekampus.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class PenggunaTest {

    @Test
    void testProfilKosongBelumTerisi() {
        assertFalse(new Pemesan("", "").isProfilTerisi());
    }

    @Test
    void testProfilDenganNamaTerisi() {
        assertTrue(new Pemesan("Budi", "").isProfilTerisi());
    }

    @Test
    void testPolimorfismePeran() {
        Pengguna penyedia = new Penyedia("Zahra", "z@mail.com", "Desain");
        Pengguna pemesan = new Pemesan("Budi", "b@mail.com");

        assertEquals("Penyedia Jasa", penyedia.getPeran());
        assertEquals("Pemesan", pemesan.getPeran());
    }

    @Test
    void testSetNamaMengubahProfil() {
        Pemesan pemesan = new Pemesan("", "");

        pemesan.setNama("Budi");

        assertEquals("Budi", pemesan.getNama());
        assertTrue(pemesan.isProfilTerisi());
    }
}
