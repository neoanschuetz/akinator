package engine;

import model.Character;
import model.Trait;

import java.util.Map;

public class ProbabilityEngine {

    public static void updateProbabilities(Map<Character, Double> probabilities, Trait trait, double answerWeight) {
        double totalProbability = 0.0;

        for (Map.Entry<Character, Double> entry : probabilities.entrySet()) {
            double prior = entry.getValue();
            double traitValue = entry.getKey().getCharacterInfo(trait);
            double likelihood = 1.0 - 0.9 * Math.abs(traitValue - answerWeight);
            double updated = prior * likelihood;
            entry.setValue(updated);
            totalProbability += updated;
        }

        if (totalProbability > 0) {
            for (Map.Entry<Character, Double> entry : probabilities.entrySet()) {
                entry.setValue(entry.getValue() / totalProbability);
            }
        }
    }

    public static Map.Entry<Character, Double> getBestGuess(Map<Character, Double> probabilities) {
        Map.Entry<Character, Double> best = null;

        for (Map.Entry<Character, Double> entry : probabilities.entrySet()) {
            if (best == null || entry.getValue() > best.getValue()) {
                best = entry;
            }
        }

        return best;
    }
}
