package com.mycompany.freelancekampus.model;


public class Pengguna {
    private String nama;
    private String email;

   
    public Pengguna(String nama, String email) {
        this.nama = nama;
        this.email = email;
    }

  
    public String getNama() { 
        return nama; 
    }
    public void setNama(String nama) { 
        this.nama = nama; 
    }
    public void setEmail(String email) { 
        this.email = email;
    }
    public boolean isProfilTerisi() {
        return nama != null && !nama.isEmpty();
    }
    public String getPeran() {
        return "Pengguna";
    }
}
