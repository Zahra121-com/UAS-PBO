package com.mycompany.freelancekampus.controller;

import static org.junit.jupiter.api.Assertions.*;

import com.mycompany.freelancekampus.model.Pesanan;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class FreelanceControllerTest {
    private FreelanceController controller;

    @BeforeEach
    void siapkan() {
        controller = new FreelanceController();
    }

    
    private void siapkanJasaDanPesanan() {
        controller.simpanProfilPenyedia("Zahra", "z@mail.com", "Desain");
        controller.simpanProfilPemesan("Budi", "b@mail.com");
        controller.tambahJasa("Logo", "Desain", "50000");
        controller.buatPesanan(0, "Logo warna biru");
    }

   
    @Test
    void testTambahJasaNormal() {
        controller.simpanProfilPenyedia("Zahra", "z@mail.com", "Desain");

        controller.tambahJasa("Logo", "Desain", "50000");

        assertEquals(1, controller.getDaftarJasa().size());
        assertEquals("1. Logo | Desain | Rp50000 | oleh Zahra", controller.getRingkasJasa().get(0));
    }

    @Test
    void testTambahJasaTanpaProfilMelemparException() {
        assertThrows(IllegalStateException.class,
                () -> controller.tambahJasa("Logo", "Desain", "50000"));
    }


    @Test
    void testHargaBukanAngkaMelemparException() {
        controller.simpanProfilPenyedia("Zahra", "", "");

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> controller.tambahJasa("Logo", "Desain", "lima puluh ribu"));
        assertEquals("Harga harus berupa angka, contoh: 50000.", ex.getMessage());
    }

   
    @Test
    void testHargaNolMelemparException() {
        controller.simpanProfilPenyedia("Zahra", "", "");

        assertThrows(IllegalArgumentException.class,
                () -> controller.tambahJasa("Logo", "Desain", "0"));
    }

    
    @Test
    void testKolomKosongMelemparException() {
        controller.simpanProfilPenyedia("Zahra", "", "");

        assertThrows(IllegalArgumentException.class,
                () -> controller.tambahJasa("", "Desain", "50000"));
    }

   
    @Test
    void testHargaKosongMelemparException() {
        controller.simpanProfilPenyedia("Zahra", "", "");

        assertThrows(IllegalArgumentException.class,
                () -> controller.tambahJasa("Logo", "Desain", "  "));
    }

   
    @Test
    void testKategoriKosongMelemparException() {
        controller.simpanProfilPenyedia("Zahra", "", "");

        assertThrows(IllegalArgumentException.class,
                () -> controller.tambahJasa("Logo", "  ", "50000"));
    }

   
    @Test
    void testProfilNamaKosongMelemparException() {
        assertThrows(IllegalArgumentException.class,
                () -> controller.simpanProfilPemesan("   ", "b@mail.com"));
    }

  
    @Test
    void testBuatPesananTanpaMemilihJasaMelemparException() {
        controller.simpanProfilPemesan("Budi", "");

        assertThrows(IllegalArgumentException.class, () -> controller.buatPesanan(-1, "Brief"));
    }

   
    @Test
    void testBuatPesananTanpaProfilMelemparException() {
        assertThrows(IllegalStateException.class, () -> controller.buatPesanan(0, "Brief"));
    }

    /** Alur lengkap lewat controller: proses dua kali lalu selesaikan. */
    @Test
    void testAlurPesananSampaiSelesai() {
        siapkanJasaDanPesanan();

        controller.prosesPesanan(0);
        controller.prosesPesanan(0);
        controller.selesaikanPesanan(0);

        assertEquals(Pesanan.STATUS_SELESAI, controller.getDaftarPesanan().get(0).getStatus());
    }

   
    @Test
    void testSelesaikanPesananSebelumDikerjakanMelemparException() {
        siapkanJasaDanPesanan();

        IllegalStateException ex = assertThrows(IllegalStateException.class,
                () -> controller.selesaikanPesanan(0));
        assertEquals("Belum bisa diselesaikan. Status: Diajukan", ex.getMessage());
    }

  
    @Test
    void testProsesPesananBelumDipilihMelemparException() {
        assertThrows(IllegalArgumentException.class, () -> controller.prosesPesanan(-1));
    }

  
    @Test
    void testBuatPesananIndeksJasaDiLuarDaftarMelemparException() {
        controller.simpanProfilPemesan("Budi", "");

        assertThrows(IllegalArgumentException.class, () -> controller.buatPesanan(0, "Brief"));
    }

   
    @Test
    void testProsesPesananIndeksDiLuarDaftarMelemparException() {
        siapkanJasaDanPesanan();

        assertThrows(IllegalArgumentException.class, () -> controller.prosesPesanan(5));
    }

    @Test
    void testSelesaikanPesananIndeksDiLuarDaftarMelemparException() {
        assertThrows(IllegalArgumentException.class, () -> controller.selesaikanPesanan(0));
    }
    
    @Test
    void testHargaDiAtasBatasIntegerDiterima() {
        controller.simpanProfilPenyedia("Zahra", "", "");

        controller.tambahJasa("Logo", "Desain", "99999999999");

        assertEquals("1. Logo | Desain | Rp99999999999 | oleh Zahra", controller.getRingkasJasa().get(0));
    }

    @Test
    void testHargaMelebihiMaksimumPesanTerlaluBesar() {
        controller.simpanProfilPenyedia("Zahra", "", "");

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> controller.tambahJasa("Logo", "Desain", "1000000000001"));
        assertTrue(ex.getMessage().startsWith("Harga terlalu besar"));
    }

    @Test
    void testHargaMelebihiRentangLongPesanTerlaluBesar() {
        controller.simpanProfilPenyedia("Zahra", "", "");

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> controller.tambahJasa("Logo", "Desain", "99999999999999999999999999"));
        assertTrue(ex.getMessage().startsWith("Harga terlalu besar"));
    }

    @Test
    void testHargaNegatifPesanLebihDariNol() {
        controller.simpanProfilPenyedia("Zahra", "", "");

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> controller.tambahJasa("Logo", "Desain", "-500"));
        assertEquals("Harga harus lebih dari 0.", ex.getMessage());
    }

    @Test
    void testGetDaftarJasaMengembalikanSalinan() {
        controller.simpanProfilPenyedia("Zahra", "", "");
        controller.tambahJasa("Logo", "Desain", "50000");

        controller.getDaftarJasa().clear();

        assertEquals(1, controller.getDaftarJasa().size());
    }
}
