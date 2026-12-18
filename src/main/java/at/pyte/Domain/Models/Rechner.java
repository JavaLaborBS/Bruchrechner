package at.pyte.Domain.Models;

import java.util.Map;
import java.util.function.BinaryOperator;

public class Rechner {
    private final Map<String, BinaryOperator<Bruch>> operationen = Map.of(
            "+", Bruch::plus,
            "−", Bruch::minus,
            "×", Bruch::mal,
            "÷", Bruch::durch);

    public Bruch berechnen(Bruch a, Bruch b, String operator) {
        BinaryOperator<Bruch> operation = operationen.get(operator);

        if (operation == null) {
            throw new IllegalArgumentException("Unbekannte Rechenart");
        }

        return operation.apply(a, b);
    }
}
