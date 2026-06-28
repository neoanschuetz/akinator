package model;

public enum Answer {
    YES("Ja", 1.0),
    PROBABLY("Wahrscheinlich", 0.8),
    UNKNOWN("Unbekannt", 0.5),
    PROBABLY_NOT("Wahrscheinlich nicht", 0.2),
    NO("Nein", 0.0);

    private final String displayName;
    private final double weight;

    Answer(String displayName, double weight) {
        this.displayName = displayName;
        this.weight = weight;
    }

    public String getDisplayName() {
        return displayName;
    }

    public double getWeight() {
        return weight;
    }

    public static Answer fromInput(String input) {
        for (Answer answer : values()) {
            if (answer.displayName.equalsIgnoreCase(input)) {
                return answer;
            }
        }
        return null;
    }
}
