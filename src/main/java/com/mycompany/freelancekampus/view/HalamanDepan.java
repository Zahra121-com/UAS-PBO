package com.mycompany.freelancekampus.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;


public class HalamanDepan {
    private static final double LEBAR_TOMBOL = 260;
    private static final double JARAK_ANTAR_ELEMEN = 14;
    private static final double PADDING = 20;
    private static final int UKURAN_JUDUL = 38;
    private static final int UKURAN_SUB = 17;
    private static final int UKURAN_AJAKAN = 14;

    private final VBox root;

    
    public HalamanDepan(Runnable keHalamanPenyedia, Runnable keHalamanPemesan) {
        Label judul = new Label("FREELANCEKAMPUS");
        judul.setStyle(Tema.gayaTeks(Tema.TEKS_GELAP, UKURAN_JUDUL, true));

        Label sub = new Label("Marketplace jasa untuk mahasiswa");
        sub.setStyle(Tema.gayaTeks(Tema.TEKS_REDUP, UKURAN_SUB, false));

        Label ajakan = new Label("Mau masuk sebagai siapa?");
        ajakan.setStyle(Tema.gayaTeks(Tema.TEKS_GELAP, UKURAN_AJAKAN, false));

        Button btnPenyedia = Tema.tombol("Saya Penyedia Jasa", Tema.SAGE_UTAMA, Tema.TEKS_GELAP);
        Button btnPemesan = Tema.tombol("Saya Pemesan", Tema.SAGE_MUDA, Tema.TEKS_GELAP);
        btnPenyedia.setPrefWidth(LEBAR_TOMBOL);
        btnPemesan.setPrefWidth(LEBAR_TOMBOL);
        btnPenyedia.setOnAction(e -> keHalamanPenyedia.run());
        btnPemesan.setOnAction(e -> keHalamanPemesan.run());

        root = new VBox(JARAK_ANTAR_ELEMEN, judul, sub, new Label(""), ajakan, btnPenyedia, btnPemesan);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(PADDING));
        root.setStyle(Tema.FONT + Tema.LATAR_GRADIEN);
    }
    public VBox getRoot() {
        return root;
    }
}