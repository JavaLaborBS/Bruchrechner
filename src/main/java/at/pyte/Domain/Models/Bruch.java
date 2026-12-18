package at.pyte.Domain.Models;

public record Bruch(long zaehler, long nenner) {

    public Bruch {
        if (nenner == 0) {
            throw new IllegalArgumentException("Der Nenner darf nicht 0 sein.");
        }
        long teiler = ggt(Math.abs(zaehler), Math.abs(nenner)); // Math.abs macht Wert positiv -> Betrag vom Wert
        if (nenner < 0) {
            teiler = -teiler;
        }
        // kürzen
        zaehler /= teiler;
        nenner /= teiler;
    }

    private static long ggt(long a, long b) {
        return b == 0 ? a : ggt(b, a % b);
    }

    private static long kgv(long a, long b) {
        return (a * b) / ggt(a, b);
    }

    public Bruch plus(Bruch other) {
        long kgv = kgv(this.nenner, other.nenner);
        long newZaehler = (kgv / this.nenner) * this.zaehler + (kgv / other.nenner) * other.zaehler;
        return new Bruch(newZaehler, kgv);
    }

    public Bruch minus(Bruch other) {
        long kgv = kgv(this.nenner, other.nenner);
        long newZaehler = (kgv / this.nenner) * this.zaehler - (kgv / other.nenner) * other.zaehler;
        return new Bruch(newZaehler, kgv);
    }

    public Bruch mal(Bruch other) {
        return new Bruch(this.zaehler * other.zaehler, this.nenner * other.nenner);
    }

        public Bruch durch(Bruch other) {
        return new Bruch(this.zaehler * other.nenner, this.nenner * other.zaehler);
    }
}
