package com.mycompany.freelancekampus.model;

public class Penyedia extends Pengguna {
    private String keahlian;

    public Penyedia(String nama, String email, String keahlian) {
        super(nama, email);
        this.keahlian = keahlian;
    }
    public void setKeahlian(String keahlian) { this.keahlian = keahlian; }

    @Override
    public String getPeran() {
        return "Penyedia Jasa";
    }
}
