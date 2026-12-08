package com.mycompany.freelancekampus.model;


public class Pesanan {
    public static final String STATUS_DIAJUKAN = "Diajukan";
    public static final String STATUS_DITERIMA = "Diterima";
    public static final String STATUS_DIKERJAKAN = "Dikerjakan";
    public static final String STATUS_SELESAI = "Selesai";

    private final Jasa jasa;
    private final Pemesan pemesan;
    private final String brief;
    private String status;

  
    public Pesanan(Jasa jasa, Pemesan pemesan, String brief) {
        if (brief == null || brief.trim().isEmpty()) {
            throw new IllegalArgumentException("Brief kebutuhan wajib diisi.");
        }
        this.jasa = jasa;
        this.pemesan = pemesan;
        this.brief = brief;
        this.status = STATUS_DIAJUKAN;
    }

    public String getStatus() { 
        return status; 
    }

  
    public boolean prosesPenyedia() {
        if (status.equals(STATUS_DIAJUKAN)) {
            status = STATUS_DITERIMA;
            return true;
        }
        if (status.equals(STATUS_DITERIMA)) {
            status = STATUS_DIKERJAKAN;
            return true;
        }
        return false;
    }

   
    public boolean selesaikan() {
        if (status.equals(STATUS_DIKERJAKAN)) {
            status = STATUS_SELESAI;
            return true;
        }
        return false;
    }

    public String getRingkas(int nomor) {
        return nomor + ". " + jasa.getJudul() + " | pemesan: " + pemesan.getNama()
                + " | brief: " + brief + " | status: " + status;
    }
}
