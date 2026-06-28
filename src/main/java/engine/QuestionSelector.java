package engine;

import model.Character;
import model.Trait;

import java.util.Map;
import java.util.Set;

public class QuestionSelector {

    public static Trait selectBestQuestion(Map<Character, Double> probabilities, Set<Trait> askedTraits) {
        Trait bestTrait = null;
        double bestScore = -1;

        for (Trait trait : Trait.values()) {
            if (askedTraits.contains(trait)) {
                continue;
            }

            double score = calculateInformationGain(probabilities, trait);
            if (score > bestScore) {
                bestScore = score;
                bestTrait = trait;
            }
        }

        return bestTrait;
    }

    private static double calculateInformationGain(Map<Character, Double> probabilities, Trait trait) {
        double weightedSum = 0;
        double weightedSumSq = 0;
        double totalWeight = 0;

        for (Map.Entry<Character, Double> entry : probabilities.entrySet()) {
            double traitValue = entry.getKey().getCharacterInfo(trait);
            double prob = entry.getValue();
            weightedSum += traitValue * prob;
            weightedSumSq += traitValue * traitValue * prob;
            totalWeight += prob;
        }

        if (totalWeight == 0) return 0;

        double mean = weightedSum / totalWeight;
        return (weightedSumSq / totalWeight) - (mean * mean);
    }
}
