package com.mycompany.freelancekampus.view;

import com.mycompany.freelancekampus.controller.FreelanceController;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;


public class HalamanPenyedia extends HalamanDashboard {
    private static final double TINGGI_LIST = 110;
    private static final double JARAK_BARIS = 10;
    private static final int UKURAN_LABEL = 13;

    private final TextField keahlian = new TextField();
    private final TextField judul = new TextField();
    private final ComboBox<String> pilihKategori = new ComboBox<>();
    private final TextField harga = new TextField();

    public HalamanPenyedia(FreelanceController controller, Runnable kembali, Runnable refreshSemua) {
        super(controller, refreshSemua, TINGGI_LIST);
        susun(kembali);
    }

    private ScrollPane susun(Runnable kembali) {
        Button btnProfil = tombolSimpanProfil(
                () -> controller.simpanProfilPenyedia(nama.getText(), email.getText(), keahlian.getText()),
                "Profil penyedia tersimpan.");
        Button btnTambah = Tema.tombol("Tambah Jasa", Tema.SAGE_UTAMA, Tema.TEKS_GELAP);
        Button btnProses = Tema.tombol("Proses Pesanan Terpilih", Tema.SAGE_MUDA, Tema.TEKS_GELAP);

        btnTambah.setOnAction(e -> tambahJasa());
        btnProses.setOnAction(e -> ubahStatusPesananTerpilih(controller::prosesPesanan));

        return rakit(
                tombolKembali(kembali),
                Tema.header("Dashboard Penyedia Jasa"),
                Tema.bagian("Profil Kamu"),
                Tema.form(new String[]{"Nama", "Email", "Keahlian"}, nama, email, keahlian),
                btnProfil,
                Tema.bagian("Tambah Jasa Baru"),
                Tema.form(new String[]{"Judul", "Harga (Rp)"}, judul, harga),
                buatBarisKategori(),
                btnTambah,
                Tema.bagian("Jasa yang Kamu Tawarkan"), daftarJasa,
                Tema.bagian("Pesanan Masuk"), daftarPesanan, btnProses);
    }

    private HBox buatBarisKategori() {
        pilihKategori.getItems().addAll(Tema.KATEGORI_JASA);
        pilihKategori.setValue(Tema.KATEGORI_JASA[0]);
        Tema.gayaComboBox(pilihKategori);

        Label lblKategori = new Label("Kategori");
        lblKategori.setStyle(Tema.gayaTeks(Tema.TEKS_GELAP, UKURAN_LABEL, true));

        HBox baris = new HBox(JARAK_BARIS, lblKategori, pilihKategori);
        baris.setAlignment(Pos.CENTER_LEFT);
        return baris;
    }

    private void tambahJasa() {
        jalankanLaluRefresh(() -> {
            controller.tambahJasa(judul.getText(), pilihKategori.getValue(), harga.getText());
            judul.clear();
            pilihKategori.setValue(Tema.KATEGORI_JASA[0]);
            harga.clear();
        });
    }
}