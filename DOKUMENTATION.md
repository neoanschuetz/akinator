# Akinator – Projektdokumentation

Ein textbasierter Akinator-Klon in Java. Das Programm rät eine vom Spieler
gedachte Person/Figur, indem es Ja-/Nein-Fragen stellt und nach jeder Antwort
seine Wahrscheinlichkeiten neu berechnet.

---

## 1. Überblick

Der Spieler denkt an einen Charakter. Das Programm stellt nacheinander Fragen
(„Ist dein Charakter ein Mensch?“, „Hat dein Charakter Superkräfte?“ …). Zu
jeder Frage kann der Spieler mit fünf Abstufungen antworten:

| Antwort             | Gewicht |
|---------------------|---------|
| Ja                  | 1.0     |
| Wahrscheinlich      | 0.8     |
| Unbekannt           | 0.5     |
| Wahrscheinlich nicht| 0.2     |
| Nein                | 0.0     |

Nach jeder Antwort aktualisiert das Programm für **jeden** Charakter in der
Datenbank eine Wahrscheinlichkeit. Sobald ein Charakter eine Wahrscheinlichkeit
über der Schwelle (`GUESS_THRESHOLD`, Standard 0.8) erreicht, wird geraten.
Liegt das Programm falsch, fragt es nach dem richtigen Namen und **lernt** den
Charakter dazu (Speicherung in der Datenbank).

Die Charakterdaten liegen in einer PostgreSQL-Datenbank. Ohne DB-Verbindung
fällt das Programm automatisch auf eine fest eingebaute Charakterliste zurück,
läuft also auch offline.

### Technik-Stack
- **Java 17**
- **Gradle** (Build, `application`-Plugin)
- **PostgreSQL** + **jOOQ** (SQL-Zugriff)
- **dotenv-java** (Konfiguration über `.env`)

### Starten
```bash
./start.sh          # baut und startet (installDist)
# oder
./gradlew run
```
Konfiguration über `.env`:
```
DB_URL=jdbc:postgresql://localhost:5432/akinator
DB_USER=...
DB_PASSWORD=...
GUESS_THRESHOLD=0.8
MAX_QUESTIONS=999
```

---

## 2. Die Idee dahinter

Eigentliches Ziel des Projekts war **nicht** ein Spiel, sondern das Ausprobieren
eines mathematischen Algorithmus: **Wie rät man mit möglichst wenig Fragen
richtig?** Das zerfällt in zwei Teilprobleme:

1. **Bewerten:** Wie wahrscheinlich ist jeder Charakter, gegeben die bisherigen
   Antworten? → *Bayessche Aktualisierung*.
2. **Fragen wählen:** Welche Frage trennt das Feld am stärksten? → *Frage mit
   maximalem Informationsgewinn* (hier über die Varianz approximiert).

### 2.1 Datenmodell: Charakter = Vektor aus Merkmalen

Jeder Charakter wird durch 18 Merkmale (`Trait`) beschrieben, jedes mit einem
Wert zwischen 0.0 und 1.0. Der Wert ist kein „Ja/Nein“, sondern ein
**Wahrscheinlichkeits- bzw. Sicherheitswert**. Beispiel Spider-Man:

```
human=0.8  fictional=1.0  male=1.0  superpower=1.0  american=1.0  young=1.0 ...
```

`human=0.8` heißt: „eher Mensch, aber nicht ganz eindeutig“. Diese weichen Werte
sind wichtig – dadurch verträgt der Algorithmus auch unsichere Antworten.

### 2.2 Bayessche Aktualisierung

Start: alle `n` Charaktere gleich wahrscheinlich → Prior `1/n`.

Für jede Antwort wird pro Charakter eine **Likelihood** berechnet: Wie gut passt
der Merkmalswert des Charakters zur Antwort des Spielers?

```
likelihood = 1 − 0.9 · |Merkmalswert − Antwortgewicht|
```

- Passt der Charakter perfekt (`|Differenz| = 0`) → likelihood = 1.0.
- Passt er gar nicht (`|Differenz| = 1`) → likelihood = 0.1.

Der Faktor 0.9 (statt 1.0) sorgt dafür, dass ein Charakter nie ganz auf 0
fällt – ein einzelner Widerspruch (z. B. eine falsch erinnerte Antwort)
eliminiert ihn nicht sofort.

Danach Bayes (vereinfacht, ohne Normierungskonstante):

```
P_neu(Charakter) = P_alt(Charakter) · likelihood
```

Anschließend werden alle Werte **normiert**, damit die Summe wieder 1 ergibt:

```
P(Charakter) = P_neu(Charakter) / Σ P_neu
```

### 2.3 Fragenauswahl über Varianz

Eine gute Frage ist eine, bei der sich die (noch wahrscheinlichen) Charaktere
**uneinig** sind: die Hälfte hat das Merkmal, die andere nicht. Eine Frage, die
alle gleich beantworten, bringt keine Information.

„Uneinigkeit“ wird hier als **gewichtete Varianz** der Merkmalswerte gemessen
(gewichtet mit der aktuellen Wahrscheinlichkeit jedes Charakters):

```
Var = Σ p_i · x_i²  −  ( Σ p_i · x_i )²
```

(`x_i` = Merkmalswert von Charakter i, `p_i` = aktuelle Wahrscheinlichkeit)

- Alle haben Merkmal = 1.0 → Varianz 0 → nutzlose Frage.
- Hälfte 1.0, Hälfte 0.0 → maximale Varianz → beste Frage.

Es wird immer die noch nicht gestellte Frage mit der höchsten Varianz gewählt.
So halbiert sich das Feld idealerweise mit jeder Frage (ähnlich einer binären
Suche).

---

## 3. Code-Review – die wichtigsten Stellen

### 3.1 Wahrscheinlichkeits-Update (`ProbabilityEngine`)

Herzstück der Bayes-Logik:

```java
public static void updateProbabilities(Map<Character, Double> probabilities, Trait trait, double answerWeight) {
    double totalProbability = 0.0;

    for (Map.Entry<Character, Double> entry : probabilities.entrySet()) {
        double prior      = entry.getValue();
        double traitValue = entry.getKey().getCharacterInfo(trait);
        double likelihood = 1.0 - 0.9 * Math.abs(traitValue - answerWeight);
        double updated    = prior * likelihood;
        entry.setValue(updated);
        totalProbability += updated;
    }

    if (totalProbability > 0) {                       // Normierung auf Summe = 1
        for (Map.Entry<Character, Double> entry : probabilities.entrySet()) {
            entry.setValue(entry.getValue() / totalProbability);
        }
    }
}
```

- `getCharacterInfo(trait)` liefert bei fehlendem Merkmal den Neutralwert 0.5
  (siehe `Character`), das Programm stürzt also nie an Lücken in den Daten ab.
- Die Prüfung `totalProbability > 0` verhindert Division durch 0, falls alle
  Charaktere komplett widersprochen würden.

### 3.2 Fragenauswahl (`QuestionSelector`)

```java
private static double calculateInformationGain(Map<Character, Double> probabilities, Trait trait) {
    double weightedSum = 0, weightedSumSq = 0, totalWeight = 0;

    for (Map.Entry<Character, Double> entry : probabilities.entrySet()) {
        double traitValue = entry.getKey().getCharacterInfo(trait);
        double prob       = entry.getValue();
        weightedSum   += traitValue * prob;
        weightedSumSq += traitValue * traitValue * prob;
        totalWeight   += prob;
    }
    if (totalWeight == 0) return 0;

    double mean = weightedSum / totalWeight;
    return (weightedSumSq / totalWeight) - (mean * mean);   // = gewichtete Varianz
}
```

`selectBestQuestion` ruft das für jedes noch nicht gestellte Merkmal auf und
nimmt das Maximum. Bereits gestellte Fragen werden über das `askedTraits`-Set
ausgeschlossen.

### 3.3 Spielschleife (`GameEngine.runQuestionLoop`)

```java
while (questionCount < env.getInteger("MAX_QUESTIONS", 999)) {
    Map.Entry<Character, Double> currentBest = ProbabilityEngine.getBestGuess(probabilities);
    if (currentBest != null && currentBest.getValue() >= env.getDouble("GUESS_THRESHOLD", 0.6)) {
        break;                                  // sicher genug → raten
    }

    Trait nextQuestion = QuestionSelector.selectBestQuestion(probabilities, sessionAnswers.keySet());
    if (nextQuestion == null) break;            // keine Fragen mehr übrig

    System.out.println("Frage " + (questionCount + 1) + ": " + nextQuestion.getQuestion() + " " + ...);
    Answer answer = Answer.fromInput(scanner.nextLine().trim());
    while (answer == null) { /* ungültige Eingabe → erneut fragen */ }

    ProbabilityEngine.updateProbabilities(probabilities, nextQuestion, answer.getWeight());
    sessionAnswers.put(nextQuestion, answer.getWeight());
    questionCount++;
}
```

Zwei Abbruchbedingungen: Sicherheit über Schwelle erreicht **oder** keine Fragen
mehr offen. Die gegebenen Antworten werden in `sessionAnswers` gemerkt – die
braucht der Lernteil.

### 3.4 Lernen (`CharacterLearner`)

Bei falschem Raten:

```java
if (CharacterEngine.characterExists(name, db)) {
    mergeTraits(name, sessionAnswers, db);     // bekannt → Werte mitteln
} else {
    insertCharacter(name, sessionAnswers, db); // neu → einfügen
}
```

- **Neu:** Alle 18 Merkmale werden gespeichert; für nicht gefragte Merkmale der
  Neutralwert 0.5.
- **Bekannt:** Für jedes gefragte Merkmal wird der gespeicherte Wert mit der
  neuen Antwort gemittelt: `(alt + neu) / 2`. So nähert sich der Wert über
  mehrere Spiele dem „wahren“ Wert an, statt bei einer einzelnen Antwort
  umzukippen.

### 3.5 Datenzugriff & Fallback (`CharacterEngine`)

```java
} catch (SQLException e) {
    System.out.println("(Keine DB-Verbindung, nutze lokale Daten)");
    return getCharacterInfoFromLocalData();     // ~100 fest codierte Charaktere
}
```

Robuster Fallback: Ohne Datenbank nutzt das Programm die in `getCharacterInfoFromLocalData()`
eingebaute Liste. Gut für Demo/Vorführung ohne DB-Setup. Die Datenbank wird beim
Start automatisch aus `sql/001_schema.sql`, `003_traits.sql`, `002_seed.sql`
initialisiert (`DatabaseInitializer`).

### Architektur (Paketüberblick)

```
Main
 └─ GameEngine            Spielablauf, Ein-/Ausgabe
     ├─ CharacterEngine   lädt Charaktere (DB oder lokal)
     ├─ QuestionSelector  wählt beste Frage (Varianz)
     ├─ ProbabilityEngine Bayes-Update + beste Vermutung
     └─ CharacterLearner  speichert/lernt neue Charaktere
model:  Character, Trait, Answer
util:   DBContext (jOOQ/JDBC), Env (.env), DatabaseInitializer
```

---

## 4. Mögliche Verbesserungen

- **Echte Entropie statt Varianz.** Die Fragenauswahl nutzt die Varianz als
  Näherung für den Informationsgewinn. Korrekt wäre der erwartete
  Informationsgewinn über die Shannon-Entropie der Wahrscheinlichkeitsverteilung
  (erwartete Entropie-Reduktion). In der Praxis liefert die Varianz hier fast
  dieselbe Reihenfolge, ist aber theoretisch weniger sauber.

- **Merkmalskorrelationen.** Bayes behandelt alle Merkmale als unabhängig
  („naiv“). Tatsächlich hängen z. B. `athlete` und `superpower` zusammen.
  Doppelt zählende, korrelierte Fragen verzerren die Wahrscheinlichkeit leicht.

- **Frühes Raten / Wenig-Daten-Fall.** Bei sehr wenigen Charakteren oder
  eindeutigen Antworten könnte schon vor Erreichen der Schwelle geraten werden,
  um Fragen zu sparen.

- **Lernen verfeinern.** Das Mitteln `(alt+neu)/2` gewichtet die jüngste Antwort
  stark. Ein gleitender Mittelwert mit Zählerstand (`(alt·n + neu)/(n+1)`) wäre
  stabiler. Auch sollte beim Lernen das Merkmal `human`/`fictional` o. Ä. nicht
  mit 0.5 vorbelegt werden, wenn es nie gefragt wurde.

- **Performance.** Aktuell werden bei jeder Frage alle Charaktere durchlaufen
  ($O(\text{Charaktere} \cdot \text{Merkmale})$ pro Runde). Für ~100 Charaktere
  irrelevant, bei 10.000+ würde sich Vorfiltern / Indizierung lohnen.

- **Eingabe-UX.** Antworten müssen exakt als Text getippt werden
  („Wahrscheinlich nicht“). Nummerierte Auswahl (1–5) wäre robuster.

- **GUI / Web-Frontend.** Aktuell reine Konsole. Eine Web- oder
  Desktop-Oberfläche würde das Spiel zugänglicher machen.
