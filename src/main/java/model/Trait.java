package model;

public enum Trait {
    human("Ist dein Charakter ein Mensch?"),
    fictional("Ist dein Charakter fiktiv?"),
    male("Ist dein Charakter männlich?"),
    alive("Lebt dein Charakter noch?"),
    athlete("Ist dein Charakter ein Sportler?"),
    musician("Ist dein Charakter ein Musiker?"),
    actor("Ist dein Charakter ein Schauspieler?"),
    scientist("Ist dein Charakter ein Wissenschaftler?"),
    politician("Ist dein Charakter ein Politiker?"),
    european("Kommt dein Charakter aus Europa?"),
    american("Kommt dein Charakter aus Amerika?"),
    superpower("Hat dein Charakter Superkräfte?"),
    villain("Ist dein Charakter ein Bösewicht?"),
    young("Ist dein Charakter unter 40?"),
    asian("Kommt dein Charakter aus Asien?"),
    royal("Gehört dein Charakter zum Königshaus oder Adel?"),
    writer("Ist dein Charakter ein Schriftsteller?"),
    animated("Ist dein Charakter eine Zeichentrick-/Animationsfigur?");

    private final String question;

    Trait(String question) {
        this.question = question;
    }

    public String getQuestion() {
        return question;
    }
}
