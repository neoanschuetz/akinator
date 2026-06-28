package engine;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.StringJoiner;

import model.Answer;
import model.Character;
import model.Trait;

import util.DBContext;
import util.Env;

public class GameEngine {
    private final Env env;
    private final CharacterEngine characterEngine;
    private final Map<Trait, Double> sessionAnswers = new LinkedHashMap<>();

    public GameEngine() {
        env = new Env();
        characterEngine = new CharacterEngine(env);
    }

    public void startGame() {
        System.out.println("-----Spiel wird gestartet-----");
        System.out.println();
        System.out.println("Denke an einen Charakter!");
        System.out.println();

        List<Character> characters = characterEngine.getCharacterInfoFromDB();

        Map<Character, Double> probabilities = initializeProbabilities(characters);
        String possibleAnswersString = buildAnswerOptionsString();

        Scanner scanner = new Scanner(System.in);
        runQuestionLoop(probabilities, possibleAnswersString, scanner);
        handleGuess(probabilities, scanner);
        scanner.close();
    }

    private Map<Character, Double> initializeProbabilities(List<Character> characters) {
        Map<Character, Double> probabilities = new HashMap<>();
        double defaultProbability = 1.0 / characters.size();
        for (Character character : characters) {
            probabilities.put(character, defaultProbability);
        }
        return probabilities;
    }

    private String buildAnswerOptionsString() {
        StringJoiner answerOptions = new StringJoiner("/", "(", ")");
        for (Answer answer : Answer.values()) {
            answerOptions.add(answer.getDisplayName());
        }
        return answerOptions.toString();
    }

    private void runQuestionLoop(Map<Character, Double> probabilities, String possibleAnswersString, Scanner scanner) {
        int questionCount = 0;

        while (questionCount < env.getInteger("MAX_QUESTIONS", 999)) {
            Map.Entry<Character, Double> currentBest = ProbabilityEngine.getBestGuess(probabilities);
            if (currentBest != null && currentBest.getValue() >= env.getDouble("GUESS_THRESHOLD", 0.6)) {
                break;
            }

            Trait nextQuestion = QuestionSelector.selectBestQuestion(probabilities, sessionAnswers.keySet());
            if (nextQuestion == null) {
                break;
            }

            System.out.println("Frage " + (questionCount + 1) + ": " + nextQuestion.getQuestion() + " " + possibleAnswersString);

            Answer answer = Answer.fromInput(scanner.nextLine().trim());
            while (answer == null) {
                System.out.println("Ungültige Eingabe! Bitte antworte mit: " + possibleAnswersString);
                answer = Answer.fromInput(scanner.nextLine().trim());
            }

            ProbabilityEngine.updateProbabilities(probabilities, nextQuestion, answer.getWeight());
            sessionAnswers.put(nextQuestion, answer.getWeight());
            questionCount++;
        }
    }

    private void handleGuess(Map<Character, Double> probabilities, Scanner scanner) {
        Map.Entry<Character, Double> guess = ProbabilityEngine.getBestGuess(probabilities);
        if (guess != null) {
            System.out.println();
            System.out.println("Ich denke, dein Charakter ist: " + guess.getKey().getName() + "!");
            System.out.printf("(Konfidenz: %.1f%%)%n", guess.getValue() * 100);

            System.out.println("Habe ich richtig geraten? (Ja/Nein)");
            String answer = scanner.nextLine().trim();
            if (answer.equalsIgnoreCase("ja")) {
                System.out.println("Großartig! Ich habe es gewusst!");
            } else {
                System.out.println("Schade! Ich muss noch dazulernen.");
                askForCharacterAndSave(scanner);
            }
        } else {
            System.out.println("Ich konnte leider niemanden erraten.");
        }
    }

    private void askForCharacterAndSave(Scanner scanner) {
        System.out.println("An wen hast du gedacht? (Name eingeben oder Enter zum Überspringen):");
        String characterName = scanner.nextLine().trim();
        if (characterName.isEmpty()) {
            return;
        }
        try (DBContext db = new DBContext(env)) {
            CharacterLearner.saveOrUpdateCharacter(characterName, sessionAnswers, db);
            System.out.println(characterName + " wurde gespeichert/aktualisiert!");
        } catch (Exception e) {
            System.err.println("Speichern fehlgeschlagen: " + e.getMessage());
        }
    }
}
