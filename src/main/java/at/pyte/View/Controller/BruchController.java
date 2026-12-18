package at.pyte.View.Controller;

import at.pyte.Domain.Models.Bruch;
import at.pyte.Domain.Models.Rechner;
import javafx.application.Platform;
import javafx.css.PseudoClass;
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
    private Label statusText;
    @FXML
    private TableView<?> verlaufTabelle;
    @FXML
    private TabPane tabs;

    // Buttons:

    @FXML
    private Button berechnen;

    @FXML
    private Button inBruch1Uebernehmen;

    @FXML
    private Button inBruch2Uebernehmen;

    @FXML
    private void initialize() {

        var nenner1Null = javafx.beans.binding.Bindings.createBooleanBinding(
                () -> nenner1.getText().trim().matches("[+-]?0+"),
                nenner1.textProperty());

        var nenner2Null = javafx.beans.binding.Bindings.createBooleanBinding(
                () -> nenner2.getText().trim().matches("[+-]?0+"),
                nenner2.textProperty());

        // disable berechnen button when not both zeahlers and nenners are set
        berechnen.disableProperty().bind(
                zaehler1.textProperty().isEmpty()
                        .or(nenner1.textProperty().isEmpty())
                        .or(zaehler2.textProperty().isEmpty())
                        .or(nenner2.textProperty().isEmpty())
                        .or(rechenart.valueProperty().isNull())
                        .or(nenner1Null)
                        .or(nenner2Null));

        // bruch 1/2 übernehmen nur klickbar machen, wenn wir ein ergebnis haben
        inBruch1Uebernehmen.disableProperty().bind(
                ergebnisZaehler.textProperty().isEmpty()
                        .and(ergebnisNenner.textProperty().isEmpty()));
        inBruch2Uebernehmen.disableProperty().bind(
                ergebnisZaehler.textProperty().isEmpty()
                        .and(ergebnisNenner.textProperty().isEmpty()));

        // Eine PseudoClass beschreibt einen Zustand eines GUI-Elements.
        // JavaFX kennt z. B. bereits ":hover" (Maus darüber) und ":disabled".
        // Hier verwenden wir einen eigenen Zustand namens ":fehler".
        // Das ist KEINE neue Java-Klasse und setzt selbst noch keine Farbe.
        // Die Darstellung steht in bruchrechner.css:
        // .text-field:fehler { -fx-border-color: red; }
        // Diese CSS-Regel gilt nur für TextFields, deren Zustand "fehler" aktiv ist.
        //
        // getPseudoClass liefert das Zustandsobjekt für den Namen "fehler".
        // Wir können dasselbe Objekt für beide Felder verwenden:
        // Ob der Zustand aktiv ist, speichert jedes Feld für sich.
        var fehler = PseudoClass.getPseudoClass("fehler");

        // nenner1Null ist ein BooleanBinding: true bedeutet "Nenner ist 0".
        // Es wird abhängig vom Text des ersten Nennerfelds neu berechnet.
        // addListener registriert eine Reaktion auf Änderungen dieses Wahrheitswerts.
        // Die Parameter der Lambda-Funktion bedeuten:
        // observable = das beobachtete Binding (hier nicht weiter benötigt)
        // vorher = der alte Wahrheitswert (hier nicht weiter benötigt)
        // jetzt = der neue Wahrheitswert (true oder false)
        //
        // pseudoClassStateChanged(fehler, true) aktiviert ":fehler" am Feld.
        // Mit false wird der Zustand wieder entfernt.
        // JavaFX wendet daraufhin die passende CSS-Darstellung an:
        // Nenner wird 0 -> roter Rahmen; Nenner wird z. B. 2 -> Rahmen weg.
        nenner1Null.addListener((observable, vorher, jetzt) -> nenner1.pseudoClassStateChanged(fehler, jetzt));

        // Dasselbe für das zweite Nennerfeld, unabhängig vom ersten Feld.
        nenner2Null.addListener((observable, vorher, jetzt) -> nenner2.pseudoClassStateChanged(fehler, jetzt));

        // Listener reagieren auf zukünftige Änderungen, führen den Code aber
        // beim Registrieren nicht automatisch aus. Deshalb setzen wir zusätzlich
        // einmal den aktuellen Zustand beider Felder beim Laden der Oberfläche.
        // get() liefert den derzeitigen Wahrheitswert des jeweiligen Bindings.
        nenner1.pseudoClassStateChanged(fehler, nenner1Null.get());
        nenner2.pseudoClassStateChanged(fehler, nenner2Null.get());

        // Setze Statustext wenn ein Nenner 0 ist
        statusText.textProperty().bind(
                javafx.beans.binding.Bindings
                        .when(nenner1Null.or(nenner2Null))
                        .then("0 im Nenner nicht möglich")
                        .otherwise("Bereit"));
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
        Bruch bruch1;
        Bruch bruch2;

        try {
            bruch1 = new Bruch(Long.parseLong(zaehler1.getText()), Long.parseLong(nenner1.getText()));
            bruch2 = new Bruch(Long.parseLong(zaehler2.getText()), Long.parseLong(nenner2.getText()));
        } catch (IllegalArgumentException e) {
            return;
        }

        result = rechner.berechnen(bruch1, bruch2, selected);

        ergebnisZaehler.setText(Long.toString(result.zaehler()));
        ergebnisNenner.setText(Long.toString(result.nenner()));

    }

    @FXML
    private void eingabenLoeschen() {
        zaehler1.clear();
        nenner1.clear();
        zaehler2.clear();
        nenner2.clear();
    }

    @FXML
    private void bruch1uebernehmen() {
        if (ergebnisNenner == null)
            return;
        if (ergebnisZaehler == null)
            return;

        zaehler1.setText(ergebnisZaehler.getText());
        nenner1.setText(ergebnisNenner.getText());
    }

    @FXML
    private void bruch2uebernehmen() {
        if (ergebnisNenner == null)
            return;
        if (ergebnisZaehler == null)
            return;

        zaehler2.setText(ergebnisZaehler.getText());
        nenner2.setText(ergebnisNenner.getText());
    }
}
