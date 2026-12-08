package com.mycompany.freelancekampus;

import com.mycompany.freelancekampus.controller.FreelanceController;
import com.mycompany.freelancekampus.view.HalamanDepan;
import com.mycompany.freelancekampus.view.HalamanPemesan;
import com.mycompany.freelancekampus.view.HalamanPenyedia;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class App extends Application {
    private static final double LEBAR_JENDELA = 700;
    private static final double TINGGI_JENDELA = 700;

    private final FreelanceController controller = new FreelanceController();

    private Scene scene;
    private HalamanDepan halamanDepan;
    private HalamanPenyedia halamanPenyedia;
    private HalamanPemesan halamanPemesan;

    
    @Override
    public void start(Stage stage) {
        halamanPenyedia = new HalamanPenyedia(controller, this::keHalamanDepan, this::refreshSemua);
        halamanPemesan = new HalamanPemesan(controller, this::keHalamanDepan, this::refreshSemua);
        halamanDepan = new HalamanDepan(this::keHalamanPenyedia, this::keHalamanPemesan);

        scene = new Scene(halamanDepan.getRoot(), LEBAR_JENDELA, TINGGI_JENDELA);
        stage.setTitle("FreelanceKampus - Zahra Chintya Bela (2517052012)");
        stage.setScene(scene);
        stage.show();
    }

    private void keHalamanDepan() {
        scene.setRoot(halamanDepan.getRoot());
    }

    private void keHalamanPenyedia() {
        scene.setRoot(halamanPenyedia.getRoot());
    }

    private void keHalamanPemesan() {
        scene.setRoot(halamanPemesan.getRoot());
    }

    private void refreshSemua() {
        halamanPenyedia.refresh();
        halamanPemesan.refresh();
    }

   
    public static void main(String[] args) {
        launch(args);
    }
}
