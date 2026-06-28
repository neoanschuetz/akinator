package model;

import java.util.HashMap;
import java.util.Map;

public class Character {
    private final String name;
    private final Map<Trait, Double> traitValues;

    public Character(String name) {
        this.name = name;
        this.traitValues = new HashMap<>();
    }

    public String getName() {
        return name;
    }

    public void setCharacterInfo(Trait trait, Double value) {
        traitValues.put(trait, value);
    }

    public double getCharacterInfo(Trait trait) {
        return traitValues.getOrDefault(trait, 0.5);
    }

    public void setAllCharacterInfo(Map<Trait, Double> traits) {
        traitValues.putAll(traits);
    }
}
