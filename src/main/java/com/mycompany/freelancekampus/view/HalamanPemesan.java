package com.mycompany.freelancekampus.view;

import com.mycompany.freelancekampus.controller.FreelanceController;
import java.util.ArrayList;
import java.util.List;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;


public class HalamanPemesan extends HalamanDashboard {
    private static final double TINGGI_LIST = 130;
    private static final double LEBAR_BRIEF = 280;
    private static final double JARAK_BARIS = 10;
    private static final String SEMUA_KATEGORI = "Semua Kategori";

    private final TextField brief = new TextField();
    private final ComboBox<String> filterKategori = new ComboBox<>();

   
    public HalamanPemesan(FreelanceController controller, Runnable kembali, Runnable refreshSemua) {
        super(controller, refreshSemua, TINGGI_LIST);
        susun(kembali);
    }

    @Override
    public void refresh() {
        List<String> semuaJasa = controller.getRingkasJasa();
        String kategoriDipilih = filterKategori.getValue();

        if (kategoriDipilih == null || kategoriDipilih.isBlank() || SEMUA_KATEGORI.equals(kategoriDipilih)) {
            daftarJasa.getItems().setAll(semuaJasa);
        } else {
            String target = kategoriDipilih.toLowerCase();
            List<String> hasilFilter = new ArrayList<>();
            for (String item : semuaJasa) {
                if (item != null && item.toLowerCase().contains(target)) {
                    hasilFilter.add(item);
                }
            }
            daftarJasa.getItems().setAll(hasilFilter);
        }
        daftarPesanan.getItems().setAll(controller.getRingkasPesanan());
    }

    private ScrollPane susun(Runnable kembali) {
        Button btnProfil = tombolSimpanProfil(
                () -> controller.simpanProfilPemesan(nama.getText(), email.getText()),
                "Profil pemesan tersimpan.");
        Button btnPesan = Tema.tombol("Pesan Jasa Terpilih", Tema.SAGE_UTAMA, Tema.TEKS_GELAP);
        Button btnSelesai = Tema.tombol("Selesaikan Pesanan Terpilih", Tema.SAGE_MUDA, Tema.TEKS_GELAP);

        btnPesan.setOnAction(e -> pesanJasa());
        btnSelesai.setOnAction(e -> ubahStatusPesananTerpilih(controller::selesaikanPesanan));

        filterKategori.getItems().add(SEMUA_KATEGORI);
        filterKategori.getItems().addAll(Tema.KATEGORI_JASA);
        filterKategori.setValue(SEMUA_KATEGORI);
        Tema.gayaComboBox(filterKategori);
        filterKategori.setOnAction(e -> refresh());

        Label lblFilter = new Label("Kategori");
        lblFilter.setStyle(Tema.gayaTeks(Tema.TEKS_GELAP, 13, true));
        HBox barisFilter = new HBox(JARAK_BARIS, lblFilter, filterKategori);
        barisFilter.setAlignment(Pos.CENTER_LEFT);

        brief.setPrefWidth(LEBAR_BRIEF);
        Tema.gayaField(brief);
        Label lblBrief = new Label("Brief");
        lblBrief.setStyle(Tema.gayaTeks(Tema.TEKS_GELAP, 13, true));
        HBox barisBrief = new HBox(JARAK_BARIS, lblBrief, brief, btnPesan);
        barisBrief.setAlignment(Pos.CENTER_LEFT);

        return rakit(
                tombolKembali(kembali),
                Tema.header("Dashboard Pemesan"),
                Tema.bagian("Profil Kamu"),
                Tema.form(new String[]{"Nama", "Email"}, nama, email),
                btnProfil,
                Tema.bagian("Jasa yang Tersedia"),
                barisFilter,
                daftarJasa,
                barisBrief,
                Tema.bagian("Pesanan Kamu"), daftarPesanan, btnSelesai);
    }

    private void pesanJasa() {
        jalankanLaluRefresh(() -> {
            String terpilih = daftarJasa.getSelectionModel().getSelectedItem();
            int indeksAsli = terpilih != null ? controller.getRingkasJasa().indexOf(terpilih) : -1;
            int indeks = indeksAsli >= 0 ? indeksAsli : daftarJasa.getSelectionModel().getSelectedIndex();
            controller.buatPesanan(indeks, brief.getText());
            brief.clear();
        });
    }
}