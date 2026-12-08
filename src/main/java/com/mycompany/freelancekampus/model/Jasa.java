package com.mycompany.freelancekampus.model;

public class Jasa {
    private final String judul;
    private final String kategori;
    private final double harga;
    private final Penyedia penyedia;

  
    public Jasa(String judul, String kategori, double harga, Penyedia penyedia) {
        if (judul == null || judul.trim().isEmpty()
                || kategori == null || kategori.trim().isEmpty()) {
            throw new IllegalArgumentException("Judul dan kategori wajib diisi.");
        }
        if (harga <= 0) {
            throw new IllegalArgumentException("Harga harus lebih dari 0.");
        }
        this.judul = judul;
        this.kategori = kategori;
        this.harga = harga;
        this.penyedia = penyedia;
    }

    public String getJudul() { 
        return judul; 
    }
    public String getRingkas(int nomor) {
        return nomor + ". " + judul + " | " + kategori
                + " | Rp" + (long) harga + " | oleh " + penyedia.getNama();
    }
}
