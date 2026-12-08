package com.mycompany.freelancekampus.controller;

import com.mycompany.freelancekampus.model.Jasa;
import com.mycompany.freelancekampus.model.Pemesan;
import com.mycompany.freelancekampus.model.Pesanan;
import com.mycompany.freelancekampus.model.Penyedia;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;


public class FreelanceController {
    private static final String PESAN_NAMA_KOSONG = "Nama tidak boleh kosong.";
    private static final String PESAN_PROFIL_BELUM_DISIMPAN = "Simpan profil dulu.";
    private static final String PESAN_PESANAN_BELUM_DIPILIH = "Pilih pesanan di daftar dulu.";
    private static final String PESAN_JASA_BELUM_DIPILIH = "Pilih jasa di daftar dulu.";
    private static final String PESAN_PILIHAN_TIDAK_ADA = "Pilihan tidak ditemukan. Muat ulang daftar lalu pilih lagi.";


    public static final long HARGA_MAKSIMUM = 1_000_000_000_000L;

    private final Penyedia penyedia = new Penyedia("", "", "");
    private final Pemesan pemesan = new Pemesan("", "");
    private final List<Jasa> daftarJasa = new ArrayList<>();
    private final List<Pesanan> daftarPesanan = new ArrayList<>();

    
    public FreelanceController() {
    }

   
    public void simpanProfilPenyedia(String nama, String email, String keahlian) {
        penyedia.setNama(wajibIsiNama(nama));
        penyedia.setEmail(email.trim());
        penyedia.setKeahlian(keahlian.trim());
    }

  
    public void simpanProfilPemesan(String nama, String email) {
        pemesan.setNama(wajibIsiNama(nama));
        pemesan.setEmail(email.trim());
    }

   
    public void tambahJasa(String judul, String kategori, String hargaTeks) {
        if (!penyedia.isProfilTerisi()) {
            throw new IllegalStateException(PESAN_PROFIL_BELUM_DISIMPAN);
        }
        daftarJasa.add(new Jasa(judul.trim(), kategori.trim(), parseHarga(hargaTeks), penyedia));
    }

   
    public void buatPesanan(int indeksJasa, String brief) {
        if (!pemesan.isProfilTerisi()) {
            throw new IllegalStateException(PESAN_PROFIL_BELUM_DISIMPAN);
        }
        if (indeksJasa < 0) {
            throw new IllegalArgumentException(PESAN_JASA_BELUM_DIPILIH);
        }
        if (indeksJasa >= daftarJasa.size()) {
            throw new IllegalArgumentException(PESAN_PILIHAN_TIDAK_ADA);
        }
        daftarPesanan.add(new Pesanan(daftarJasa.get(indeksJasa), pemesan, brief.trim()));
    }

   
    public void prosesPesanan(int indeksPesanan) {
        if (!ambilPesanan(indeksPesanan).prosesPenyedia()) {
            throw new IllegalStateException("Pesanan tidak bisa diproses pada status ini.");
        }
    }

 
    public void selesaikanPesanan(int indeksPesanan) {
        Pesanan pesanan = ambilPesanan(indeksPesanan);
        if (!pesanan.selesaikan()) {
            throw new IllegalStateException("Belum bisa diselesaikan. Status: " + pesanan.getStatus());
        }
    }

    public List<String> getRingkasJasa() {
        List<String> hasil = new ArrayList<>();
        for (int i = 0; i < daftarJasa.size(); i++) {
            hasil.add(daftarJasa.get(i).getRingkas(i + 1));
        }
        return hasil;
    }

    public List<String> getRingkasPesanan() {
        List<String> hasil = new ArrayList<>();
        for (int i = 0; i < daftarPesanan.size(); i++) {
            hasil.add(daftarPesanan.get(i).getRingkas(i + 1));
        }
        return hasil;
    }

 
    public List<Jasa> getDaftarJasa() { return new ArrayList<>(daftarJasa); }

   
    public List<Pesanan> getDaftarPesanan() { return new ArrayList<>(daftarPesanan); }

    private String wajibIsiNama(String teks) {
        String bersih = teks.trim();
        if (bersih.isEmpty()) {
            throw new IllegalArgumentException(PESAN_NAMA_KOSONG);
        }
        return bersih;
    }

    private long parseHarga(String hargaTeks) {
        String bersih = hargaTeks.trim();
        if (!bersih.matches("-?\\d+")) {
            throw new IllegalArgumentException("Harga harus berupa angka, contoh: 50000.");
        }
        BigInteger harga = new BigInteger(bersih);
        if (harga.signum() <= 0) {
            throw new IllegalArgumentException("Harga harus lebih dari 0.");
        }
        if (harga.compareTo(BigInteger.valueOf(HARGA_MAKSIMUM)) > 0) {
            throw new IllegalArgumentException("Harga terlalu besar. Maksimal Rp" + HARGA_MAKSIMUM + ".");
        }
        return harga.longValue();
    }

    private Pesanan ambilPesanan(int indeks) {
        if (indeks < 0) {
            throw new IllegalArgumentException(PESAN_PESANAN_BELUM_DIPILIH);
        }
        if (indeks >= daftarPesanan.size()) {
            throw new IllegalArgumentException(PESAN_PILIHAN_TIDAK_ADA);
        }
        return daftarPesanan.get(indeks);
    }
}
