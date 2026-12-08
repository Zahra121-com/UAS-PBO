package com.mycompany.freelancekampus.view;

import com.mycompany.freelancekampus.controller.FreelanceController;
import java.util.function.IntConsumer;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;


public abstract class HalamanDashboard {
    protected final FreelanceController controller;
    protected final ListView<String> daftarJasa = new ListView<>();
    protected final ListView<String> daftarPesanan = new ListView<>();
    protected final TextField nama = new TextField();
    protected final TextField email = new TextField();

    private final Runnable refreshSemua;
    private VBox root;
    private ScrollPane scrollRoot;

    protected HalamanDashboard(FreelanceController controller, Runnable refreshSemua, double tinggiList) {
        this.controller = controller;
        this.refreshSemua = refreshSemua;
        Tema.gayaList(daftarJasa);
        Tema.gayaList(daftarPesanan);
        daftarJasa.setPrefHeight(tinggiList);
        daftarPesanan.setPrefHeight(tinggiList);
    }
    public ScrollPane getRoot() {
        return scrollRoot;
    }
    public void refresh() {
        daftarJasa.getItems().setAll(controller.getRingkasJasa());
        daftarPesanan.getItems().setAll(controller.getRingkasPesanan());
    }

    protected ScrollPane rakit(Node... isi) {
        root = new VBox(Tema.JARAK_VERTIKAL, isi);
        root.setPadding(new Insets(Tema.PADDING_HALAMAN));
        root.setStyle(Tema.FONT + "-fx-background-color: " + Tema.OFF_WHITE + ";");

        scrollRoot = new ScrollPane(root);
        scrollRoot.setFitToWidth(true);
        scrollRoot.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollRoot.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollRoot.setStyle("-fx-background: " + Tema.OFF_WHITE + "; -fx-background-color: " + Tema.OFF_WHITE + ";");
        return scrollRoot;
    }

    protected Button tombolKembali(Runnable kembali) {
        Button tombol = Tema.tombol("< Kembali", Tema.SAGE_MUDA, Tema.TEKS_GELAP);
        tombol.setOnAction(e -> kembali.run());
        return tombol;
    }

    protected Button tombolSimpanProfil(Runnable simpan, String pesanSukses) {
        Button tombol = Tema.tombol("Simpan Profil", Tema.SAGE_UTAMA, Tema.TEKS_GELAP);
        tombol.setOnAction(e -> Tema.jalankan(() -> {
            simpan.run();
            Tema.alert(Alert.AlertType.INFORMATION, pesanSukses);
        }));
        return tombol;
    }

    protected void jalankanLaluRefresh(Runnable aksi) {
        Tema.jalankan(() -> {
            aksi.run();
            refreshSemua.run();
        });
    }

    protected void ubahStatusPesananTerpilih(IntConsumer aksi) {
        int dipilih = daftarPesanan.getSelectionModel().getSelectedIndex();
        Tema.jalankan(() -> aksi.accept(dipilih));
        refreshSemua.run();
        if (dipilih >= 0 && dipilih < daftarPesanan.getItems().size()) {
            daftarPesanan.getSelectionModel().select(dipilih);
        }
    }
}