# Lab 05: Designplanung, Bruchrechner

| | |
|---|---|
| Name | Auer Alexander |
| Klasse | 2aAPC |
| Datum | 17.12.2026 |
| Entwürfe | DarkMode.png und WhiteMode.png |

## 1. Entwurf

### Dunkles Design
![Bruchrechner im dunklen Design mit Normalzustand, Fehler und Verlauf](docs/DarkMode.png)

### Helles Design
![Bruchrechner im hellen Design mit Normalzustand, Fehler und Verlauf](docs/WhiteMode.png)

Die Bilder zeigen die geplante Oberfläche, noch ohne Funktion.

## 2. Begründung des Entwurfs

| Bestandteil | Ort | Begründung |
|---|---|---|
| Reiter | Oben | Zwischen Rechner und Verlauf wechseln, ohne ein neues Fenster zu öffnen. |
| Zwei Brüche | Links | Zähler und Nenner stehen wie auf dem Papier übereinander. |
| Rechenart | Zwischen den Brüchen | Das Auswahlfeld bietet Addition, Subtraktion, Multiplikation und Division. |
| Gleichheitszeichen | Vor dem Ergebnis | Startet die Rechnung bewusst per Klick oder Enter. |
| Ergebnis mit Auswahlfeld | Rechts | Zeigt wahlweise den gekürzten Bruch, die gemischte Zahl oder die Dezimalzahl. |
| Eingaben löschen | Unter den Eingaben | Setzt die Felder für eine neue Rechnung zurück. |
| Ergebnis übernehmen | Unter dem Ergebnis | Übernimmt das Ergebnis in den ersten oder zweiten Bruch zum Weiterrechnen. |
| Fehlermeldung | Im Ergebnisbereich | Ein Nenner mit 0 wird nicht akzeptiert. Der Text erklärt den Fehler; im dunklen Entwurf wird das Feld zusätzlich rot markiert. |
| Verlauf | Eigener Reiter | Datum und Rechnung bleiben nachlesbar. Einträge lassen sich laden oder einzeln löschen, der Papierkorb leert den Verlauf. |
| Helles und dunkles Design | Gesamte Oberfläche | Gleicher Aufbau in beiden Varianten, passend zur bevorzugten Darstellung. |

## 3. Wahl der Benutzeroberfläche

Geplant ist eine **Desktop-App mit JavaFX**.

| Variante | Vorteile | Nachteile |
|---|---|---|
| Desktop-App (JavaFX) | Offline nutzbar, gute Tastaturbedienung | Installation und passende Java-Laufzeit nötig |
| Web-App im Browser | Keine Installation, auf vielen Geräten nutzbar | Tastenkürzel können mit dem Browser kollidieren |
| Konsole oder Terminal-UI | Schnell und schlank | Brüche und Verlauf sind weniger anschaulich |

Ich wähle JavaFX, weil sich Brüche damit übersichtlich darstellen lassen und die App gut zum bestehenden Java-Projekt passt.

## 4. Zielgruppe und Anwendungsbereiche

Der Rechner richtet sich an erfahrene Anwender, die häufig mit Brüchen arbeiten, etwa Schüler, Lehrkräfte oder Personen in technischen Berufen. Er hilft beim Kontrollieren von Aufgaben und beim schnellen Weiterrechnen. Tastenkürzel sparen dabei Zeit.

## 5. Tastenkürzel

Alle Tastenkürzel und ihre Funktionen stehen in [KEYBINDS.md](KEYBINDS.md).

## 6. Bezug zu den Gestaltungsregeln

| Regel | Umsetzung in meinem Entwurf |
|---|---|
| Konsistenz (Shneiderman) | Beide Designs haben dieselbe Anordnung und dieselben Beschriftungen. |
| Universelle Bedienbarkeit (Shneiderman) | Sichtbare Schaltflächen helfen beim Einstieg, Tastenkürzel beschleunigen die Bedienung. |
| Informatives Feedback (Shneiderman) | Nach der Rechnung erscheint rechts das Ergebnis oder eine verständliche Fehlermeldung. |
| Klarer Abschluss (Shneiderman) | Das Gleichheitszeichen startet die Rechnung, der Ergebnisbereich zeigt ihren Abschluss. |
| Fehlervermeidung (Shneiderman) | Ein Nenner von 0 liefert kein Ergebnis. Im dunklen Fehlerzustand sind die Übernahme-Buttons deaktiviert. |
| Nutzerkontrolle (Shneiderman) | Der Nutzer startet Rechnungen selbst und kann Eingaben löschen oder rückgängig machen. |
| Wiedererkennen statt Erinnern (Nielsen) | Der Verlauf zeigt frühere Rechnungen vollständig an. |

## 7. Quellen und Hilfsmittel

- Eigene Layoutentwürfe: `DarkMode.png` und `WhiteMode.png`.
- Aufgabenblatt `AUFGABE1.md` und vorhandene Tastenkürzel in `KEYBINDS.md`.
- OpenAI ChatGPT: Unterstützung beim Formulieren und Strukturieren dieser Dokumentation.
