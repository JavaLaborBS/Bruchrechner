package at.pyte;

import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                Main.class.getResource("/bruchrechner.fxml"));

        try {
            stage.setScene(new Scene(loader.load()));
        } catch (IOException e) {
            System.out.println("FXML konnte nicht geladen werden!");
            e.printStackTrace();
            return;
        }

        stage.setTitle("Bruchrechner");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}