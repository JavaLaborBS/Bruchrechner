package at.pyte.View.Controller;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;


public class BruchController {

    @FXML private TextField zaehler1;
    @FXML private TextField nenner1;
    @FXML private TextField zaehler2;
    @FXML private TextField nenner2;
    @FXML private ComboBox<String> rechenart;
    @FXML private ComboBox<String> ergebnisformat;
    @FXML private Label ergebnisZaehler;
    @FXML private Label ergebnisNenner;
    @FXML private TableView<?> verlaufTabelle;
    @FXML private TabPane tabs;

    // Wird beim Menü neu ausgewählt wollen wir alles zurücksetzen
    @FXML
    private void neu() {
        zaehler1.clear();
        nenner1.clear();
        zaehler2.clear();
        nenner2.clear();
        rechenart.setValue("+");
        ergebnisformat.setValue("Gekürzter Bruch");
        ergebnisZaehler.setText("");
        ergebnisNenner.setText("");
        verlaufTabelle.getItems().clear();
        // Der Beispieleintrag im FXML ist kein echter Verlaufseintrag.
        verlaufTabelle.setPlaceholder(new Label("Noch keine Rechnungen"));
        tabs.getSelectionModel().selectFirst();
        zaehler1.requestFocus();
    }

    @FXML
    private void beenden() {
        Platform.exit();
    }

    @FXML
    private void ueber() {
        Alert dialog = new Alert(Alert.AlertType.INFORMATION);
        dialog.initOwner(tabs.getScene().getWindow());
        dialog.setTitle("Über den Bruchrechner");
        dialog.setHeaderText("Bruchrechner");
        dialog.setContentText("Bruchrechner von Alexander Auer\n"
                + "Schulprojekt mit JavaFX und FXML.");
        dialog.showAndWait();
    }
}
