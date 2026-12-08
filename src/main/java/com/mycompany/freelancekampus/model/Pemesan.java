package com.mycompany.freelancekampus.model;

public class Pemesan extends Pengguna {

    public Pemesan(String nama, String email) {
        super(nama, email);
    }

    @Override
    public String getPeran() {
        return "Pemesan";
    }
}
