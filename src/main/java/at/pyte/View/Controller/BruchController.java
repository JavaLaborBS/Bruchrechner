package at.pyte.View.Controller;

import at.pyte.Domain.Models.Bruch;
import at.pyte.Domain.Models.Rechner;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class BruchController {

    private final Rechner rechner = new Rechner();

    @FXML
    private TextField zaehler1;
    @FXML
    private TextField nenner1;
    @FXML
    private TextField zaehler2;
    @FXML
    private TextField nenner2;
    @FXML
    private ComboBox<String> rechenart;
    @FXML
    private ComboBox<String> ergebnisformat;
    @FXML
    private Label ergebnisZaehler;
    @FXML
    private Label ergebnisNenner;
    @FXML
    private TableView<?> verlaufTabelle;
    @FXML
    private TabPane tabs;

    // Buttons:

    @FXML
    private Button berechnen;

    @FXML
    private void initialize() {

        // disable berechnen button when not both zeahlers and nenners are set
        berechnen.disableProperty().bind(
                zaehler1.textProperty().isEmpty()
                        .or(nenner1.textProperty().isEmpty())
                        .or(zaehler2.textProperty().isEmpty())
                        .or(nenner2.textProperty().isEmpty())
                        .or(rechenart.valueProperty().isNull()));
    }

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

    @FXML
    private void berechnen() {
        String selected = rechenart.getValue();
        if (selected == null)
            return;

        Bruch result;

        Bruch bruch1 = new Bruch(Long.parseLong(zaehler1.getText()), Long.parseLong(nenner1.getText()));
        Bruch bruch2 = new Bruch(Long.parseLong(zaehler2.getText()), Long.parseLong(nenner2.getText()));

        result = rechner.berechnen(bruch1, bruch2, selected);

        ergebnisZaehler.setText(Long.toString(result.zaehler()));
        ergebnisNenner.setText(Long.toString(result.nenner()));

    }
}
