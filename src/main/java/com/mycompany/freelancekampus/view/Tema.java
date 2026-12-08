package com.mycompany.freelancekampus.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class Tema {
    public static final String SAGE_UTAMA   = "#A8B5A0";
    public static final String SAGE_MUDA    = "#C7D3C1";
    public static final String CREAM        = "#F2F5EF";
    public static final String OFF_WHITE    = "#FAFAF7";
    public static final String SAGE_GELAP   = "#5E6E58";
    public static final String TEKS_GELAP   = "#1F2924";
    public static final String TEKS_REDUP   = "#526058";
    public static final String GARIS_HALUS  = "#D5DDD0";

    public static final String PUTIH         = OFF_WHITE;
    public static final String UNGU_MUDA     = CREAM;
    public static final String UNGU          = SAGE_UTAMA;
    public static final String KUNING        = SAGE_MUDA;
    public static final String HIJAU         = SAGE_GELAP;
    public static final String LATAR         = OFF_WHITE;
    public static final String LATAR_GRADIEN = "-fx-background-color: linear-gradient(to bottom right, "
            + SAGE_MUDA + ", " + CREAM + ", " + OFF_WHITE + ");";

    public static final double JARAK_VERTIKAL  = 12.0;
    public static final double PADDING_HALAMAN = 20.0;
    public static final String FONT            = "-fx-font-family: 'System', 'Segoe UI', sans-serif;";

    public static final String[] KATEGORI_JASA = {
        "Desain & Multimedia",
        "Pemrograman & IT",
        "Penulisan & Dokumen",
        "Data & Riset",
        "Akademik & Bimbingan",
        "Acara & Dokumentasi",
        "Jasa Harian Kampus"
    };

    public static String gayaTeks(String warnaHex, int ukuranPx, boolean tebal) {
        return FONT
                + "-fx-text-fill: " + warnaHex + ";"
                + "-fx-font-size: " + ukuranPx + "px;"
                + (tebal ? "-fx-font-weight: bold;" : "-fx-font-weight: normal;");
    }

    public static String gayaTombol(String bgHex, String fgHex) {
        return FONT
                + "-fx-background-color: " + bgHex + ";"
                + "-fx-text-fill: " + fgHex + ";"
                + "-fx-font-weight: bold;"
                + "-fx-background-radius: 8;"
                + "-fx-border-color: " + GARIS_HALUS + ";"
                + "-fx-border-radius: 8;"
                + "-fx-padding: 8 14 8 14;"
                + "-fx-cursor: hand;";
    }

    public static Button tombol(String teks, String bgHex, String fgHex) {
        Button btn = new Button(teks);
        btn.setStyle(gayaTombol(bgHex, fgHex));
        return btn;
    }

    public static void gayaField(TextField field) {
        field.setStyle(FONT
                + "-fx-background-color: " + CREAM + ";"
                + "-fx-text-fill: " + TEKS_GELAP + ";"
                + "-fx-prompt-text-fill: " + TEKS_REDUP + ";"
                + "-fx-background-radius: 6;"
                + "-fx-border-color: " + GARIS_HALUS + ";"
                + "-fx-border-radius: 6;"
                + "-fx-padding: 7 10 7 10;");
    }

    public static void gayaComboBox(ComboBox<String> comboBox) {
        comboBox.setStyle(FONT
                + "-fx-background-color: " + CREAM + ";"
                + "-fx-text-fill: " + TEKS_GELAP + ";"
                + "-fx-background-radius: 6;"
                + "-fx-border-color: " + GARIS_HALUS + ";"
                + "-fx-border-radius: 6;"
                + "-fx-padding: 4 8 4 8;");
    }

    public static void gayaList(ListView<String> listView) {
        listView.setStyle(FONT
                + "-fx-background-color: " + CREAM + ";"
                + "-fx-control-inner-background: " + CREAM + ";"
                + "-fx-text-fill: " + TEKS_GELAP + ";"
                + "-fx-background-radius: 8;"
                + "-fx-border-color: " + GARIS_HALUS + ";"
                + "-fx-border-radius: 8;");
    }

    public static HBox header(String judul) {
        HBox box = new HBox(12);
        box.setAlignment(Pos.CENTER_LEFT);
        box.setPadding(new Insets(14, 18, 14, 18));
        box.setStyle("-fx-background-color: " + SAGE_MUDA + ";"
                + "-fx-background-radius: 10;"
                + "-fx-border-color: " + GARIS_HALUS + ";"
                + "-fx-border-radius: 10;");

        Label lbl = new Label(judul);
        lbl.setStyle(gayaTeks(TEKS_GELAP, 18, true));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        box.getChildren().addAll(lbl, spacer);
        return box;
    }

    public static Label bagian(String teks) {
        Label lbl = new Label(teks);
        lbl.setStyle(gayaTeks(TEKS_GELAP, 14, true) + "-fx-padding: 6 0 2 0;");
        return lbl;
    }

    public static GridPane form(String[] labelField, TextField... fields) {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(8);
        grid.setPadding(new Insets(12));
        grid.setStyle("-fx-background-color: " + CREAM + ";"
                + "-fx-background-radius: 8;"
                + "-fx-border-color: " + GARIS_HALUS + ";"
                + "-fx-border-radius: 8;");

        int jumlah = Math.min(labelField.length, fields.length);
        for (int i = 0; i < jumlah; i++) {
            Label lbl = new Label(labelField[i]);
            lbl.setStyle(gayaTeks(TEKS_GELAP, 13, true));
            gayaField(fields[i]);
            GridPane.setHgrow(fields[i], Priority.ALWAYS);
            grid.add(lbl, 0, i);
            grid.add(fields[i], 1, i);
        }
        return grid;
    }

    public static void jalankan(Runnable aksi) {
        try {
            if (aksi != null) {
                aksi.run();
            }
        } catch (Exception ex) {
            alert(Alert.AlertType.ERROR, ex.getMessage() != null ? ex.getMessage() : "Terjadi kesalahan.");
        }
    }

    public static void alert(Alert.AlertType tipe, String pesan) {
        Alert alert = new Alert(tipe, pesan, ButtonType.OK);
        alert.setHeaderText(null);
        alert.showAndWait();
    }

    public static VBox bungkusKartu(Node... konten) {
        VBox box = new VBox(8, konten);
        box.setPadding(new Insets(12));
        box.setStyle("-fx-background-color: " + CREAM + ";"
                + "-fx-background-radius: 8;"
                + "-fx-border-color: " + GARIS_HALUS + ";"
                + "-fx-border-radius: 8;");
        return box;
    }
}
