package com.mycompany.freelancekampus.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class PesananTest {
    private final Penyedia penyedia = new Penyedia("Zahra", "z@mail.com", "Desain");
    private final Pemesan pemesan = new Pemesan("Budi", "b@mail.com");
    private final Jasa jasa = new Jasa("Logo", "Desain", 50000, penyedia);

    @Test
    void testStatusAwalDiajukan() {
        Pesanan pesanan = new Pesanan(jasa, pemesan, "Logo warna biru");

        assertEquals(Pesanan.STATUS_DIAJUKAN, pesanan.getStatus());
    }

    @Test
    void testAlurStatusLengkapSampaiSelesai() {
        Pesanan pesanan = new Pesanan(jasa, pemesan, "Logo warna biru");

        assertTrue(pesanan.prosesPenyedia());
        assertEquals(Pesanan.STATUS_DITERIMA, pesanan.getStatus());
        assertTrue(pesanan.prosesPenyedia());
        assertEquals(Pesanan.STATUS_DIKERJAKAN, pesanan.getStatus());
        assertTrue(pesanan.selesaikan());
        assertEquals(Pesanan.STATUS_SELESAI, pesanan.getStatus());
    }

    @Test
    void testSelesaikanSebelumDikerjakanGagal() {
        Pesanan pesanan = new Pesanan(jasa, pemesan, "Logo warna biru");

        assertFalse(pesanan.selesaikan());
        assertEquals(Pesanan.STATUS_DIAJUKAN, pesanan.getStatus());
    }

    @Test
    void testProsesPenyediaSetelahDikerjakanGagal() {
        Pesanan pesanan = new Pesanan(jasa, pemesan, "Logo warna biru");
        pesanan.prosesPenyedia();
        pesanan.prosesPenyedia();

        assertFalse(pesanan.prosesPenyedia());
        assertEquals(Pesanan.STATUS_DIKERJAKAN, pesanan.getStatus());
    }

    @Test
    void testBriefKosongMelemparException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Pesanan(jasa, pemesan, "   "));
    }
}
