package engine;

import model.Character;
import model.Trait;

import org.jooq.impl.DSL;

import util.DBContext;
import util.DatabaseInitializer;
import util.Env;

import java.sql.SQLException;
import java.util.List;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Map;
import java.util.LinkedHashMap;

public class CharacterEngine {
    private final Env env;

    public CharacterEngine(Env env) {
        this.env = env;
    }

    public List<Character> getCharacterInfoFromLocalData() {
        List<Character> characters = new ArrayList<>();

        // Lionel Messi
        Character messi = new Character("Lionel Messi");
        HashMap<Trait, Double> messiTraits = new HashMap<>();
        messiTraits.put(Trait.human, 1.0);
        messiTraits.put(Trait.fictional, 0.0);
        messiTraits.put(Trait.male, 1.0);
        messiTraits.put(Trait.alive, 1.0);
        messiTraits.put(Trait.athlete, 1.0);
        messiTraits.put(Trait.musician, 0.0);
        messiTraits.put(Trait.actor, 0.0);
        messiTraits.put(Trait.scientist, 0.0);
        messiTraits.put(Trait.politician, 0.0);
        messiTraits.put(Trait.european, 0.2);
        messiTraits.put(Trait.american, 0.8);
        messiTraits.put(Trait.superpower, 0.0);
        messiTraits.put(Trait.villain, 0.0);
        messiTraits.put(Trait.young, 0.8);
        messiTraits.put(Trait.asian, 0.0);
        messiTraits.put(Trait.royal, 0.0);
        messiTraits.put(Trait.writer, 0.0);
        messiTraits.put(Trait.animated, 0.0);
        messi.setAllCharacterInfo(messiTraits);
        characters.add(messi);

        // Albert Einstein
        Character einstein = new Character("Albert Einstein");
        HashMap<Trait, Double> einsteinTraits = new HashMap<>();
        einsteinTraits.put(Trait.human, 1.0);
        einsteinTraits.put(Trait.fictional, 0.0);
        einsteinTraits.put(Trait.male, 1.0);
        einsteinTraits.put(Trait.alive, 0.0);
        einsteinTraits.put(Trait.athlete, 0.0);
        einsteinTraits.put(Trait.musician, 0.0);
        einsteinTraits.put(Trait.actor, 0.0);
        einsteinTraits.put(Trait.scientist, 1.0);
        einsteinTraits.put(Trait.politician, 0.0);
        einsteinTraits.put(Trait.european, 1.0);
        einsteinTraits.put(Trait.american, 0.5);
        einsteinTraits.put(Trait.superpower, 0.0);
        einsteinTraits.put(Trait.villain, 0.0);
        einsteinTraits.put(Trait.young, 0.0);
        einsteinTraits.put(Trait.asian, 0.0);
        einsteinTraits.put(Trait.royal, 0.0);
        einsteinTraits.put(Trait.writer, 0.3);
        einsteinTraits.put(Trait.animated, 0.0);
        einstein.setAllCharacterInfo(einsteinTraits);
        characters.add(einstein);

        // Darth Vader
        Character vader = new Character("Darth Vader");
        HashMap<Trait, Double> vaderTraits = new HashMap<>();
        vaderTraits.put(Trait.human, 0.5);
        vaderTraits.put(Trait.fictional, 1.0);
        vaderTraits.put(Trait.male, 1.0);
        vaderTraits.put(Trait.alive, 0.0);
        vaderTraits.put(Trait.athlete, 0.0);
        vaderTraits.put(Trait.musician, 0.0);
        vaderTraits.put(Trait.actor, 0.0);
        vaderTraits.put(Trait.scientist, 0.0);
        vaderTraits.put(Trait.politician, 0.2);
        vaderTraits.put(Trait.european, 0.0);
        vaderTraits.put(Trait.american, 0.0);
        vaderTraits.put(Trait.superpower, 1.0);
        vaderTraits.put(Trait.villain, 1.0);
        vaderTraits.put(Trait.young, 0.0);
        vaderTraits.put(Trait.asian, 0.0);
        vaderTraits.put(Trait.royal, 0.0);
        vaderTraits.put(Trait.writer, 0.0);
        vaderTraits.put(Trait.animated, 0.0);
        vader.setAllCharacterInfo(vaderTraits);
        characters.add(vader);

        // Spider-Man
        Character spiderman = new Character("Spider-Man");
        HashMap<Trait, Double> spidermanTraits = new HashMap<>();
        spidermanTraits.put(Trait.human, 0.8);
        spidermanTraits.put(Trait.fictional, 1.0);
        spidermanTraits.put(Trait.male, 1.0);
        spidermanTraits.put(Trait.alive, 1.0);
        spidermanTraits.put(Trait.athlete, 0.3);
        spidermanTraits.put(Trait.musician, 0.0);
        spidermanTraits.put(Trait.actor, 0.0);
        spidermanTraits.put(Trait.scientist, 0.5);
        spidermanTraits.put(Trait.politician, 0.0);
        spidermanTraits.put(Trait.european, 0.0);
        spidermanTraits.put(Trait.american, 1.0);
        spidermanTraits.put(Trait.superpower, 1.0);
        spidermanTraits.put(Trait.villain, 0.0);
        spidermanTraits.put(Trait.young, 1.0);
        spidermanTraits.put(Trait.asian, 0.0);
        spidermanTraits.put(Trait.royal, 0.0);
        spidermanTraits.put(Trait.writer, 0.0);
        spidermanTraits.put(Trait.animated, 0.3);
        spiderman.setAllCharacterInfo(spidermanTraits);
        characters.add(spiderman);

        // Angela Merkel
        Character merkel = new Character("Angela Merkel");
        HashMap<Trait, Double> merkelTraits = new HashMap<>();
        merkelTraits.put(Trait.human, 1.0);
        merkelTraits.put(Trait.fictional, 0.0);
        merkelTraits.put(Trait.male, 0.0);
        merkelTraits.put(Trait.alive, 1.0);
        merkelTraits.put(Trait.athlete, 0.0);
        merkelTraits.put(Trait.musician, 0.0);
        merkelTraits.put(Trait.actor, 0.0);
        merkelTraits.put(Trait.scientist, 0.5);
        merkelTraits.put(Trait.politician, 1.0);
        merkelTraits.put(Trait.european, 1.0);
        merkelTraits.put(Trait.american, 0.0);
        merkelTraits.put(Trait.superpower, 0.0);
        merkelTraits.put(Trait.villain, 0.0);
        merkelTraits.put(Trait.young, 0.0);
        merkelTraits.put(Trait.asian, 0.0);
        merkelTraits.put(Trait.royal, 0.0);
        merkelTraits.put(Trait.writer, 0.0);
        merkelTraits.put(Trait.animated, 0.0);
        merkel.setAllCharacterInfo(merkelTraits);
        characters.add(merkel);

        // Taylor Swift
        Character swift = new Character("Taylor Swift");
        HashMap<Trait, Double> swiftTraits = new HashMap<>();
        swiftTraits.put(Trait.human, 1.0);
        swiftTraits.put(Trait.fictional, 0.0);
        swiftTraits.put(Trait.male, 0.0);
        swiftTraits.put(Trait.alive, 1.0);
        swiftTraits.put(Trait.athlete, 0.0);
        swiftTraits.put(Trait.musician, 1.0);
        swiftTraits.put(Trait.actor, 0.2);
        swiftTraits.put(Trait.scientist, 0.0);
        swiftTraits.put(Trait.politician, 0.0);
        swiftTraits.put(Trait.european, 0.0);
        swiftTraits.put(Trait.american, 1.0);
        swiftTraits.put(Trait.superpower, 0.0);
        swiftTraits.put(Trait.villain, 0.0);
        swiftTraits.put(Trait.young, 1.0);
        swiftTraits.put(Trait.asian, 0.0);
        swiftTraits.put(Trait.royal, 0.0);
        swiftTraits.put(Trait.writer, 0.5);
        swiftTraits.put(Trait.animated, 0.0);
        swift.setAllCharacterInfo(swiftTraits);
        characters.add(swift);

        // Harry Potter
        Character harry = new Character("Harry Potter");
        HashMap<Trait, Double> harryTraits = new HashMap<>();
        harryTraits.put(Trait.human, 0.8);
        harryTraits.put(Trait.fictional, 1.0);
        harryTraits.put(Trait.male, 1.0);
        harryTraits.put(Trait.alive, 1.0);
        harryTraits.put(Trait.athlete, 0.5);
        harryTraits.put(Trait.musician, 0.0);
        harryTraits.put(Trait.actor, 0.0);
        harryTraits.put(Trait.scientist, 0.0);
        harryTraits.put(Trait.politician, 0.0);
        harryTraits.put(Trait.european, 1.0);
        harryTraits.put(Trait.american, 0.0);
        harryTraits.put(Trait.superpower, 1.0);
        harryTraits.put(Trait.villain, 0.0);
        harryTraits.put(Trait.young, 1.0);
        harryTraits.put(Trait.asian, 0.0);
        harryTraits.put(Trait.royal, 0.0);
        harryTraits.put(Trait.writer, 0.0);
        harryTraits.put(Trait.animated, 0.0);
        harry.setAllCharacterInfo(harryTraits);
        characters.add(harry);

        // Cristiano Ronaldo
        Character ronaldo = new Character("Cristiano Ronaldo");
        HashMap<Trait, Double> ronaldoTraits = new HashMap<>();
        ronaldoTraits.put(Trait.human, 1.0);
        ronaldoTraits.put(Trait.fictional, 0.0);
        ronaldoTraits.put(Trait.male, 1.0);
        ronaldoTraits.put(Trait.alive, 1.0);
        ronaldoTraits.put(Trait.athlete, 1.0);
        ronaldoTraits.put(Trait.musician, 0.0);
        ronaldoTraits.put(Trait.actor, 0.0);
        ronaldoTraits.put(Trait.scientist, 0.0);
        ronaldoTraits.put(Trait.politician, 0.0);
        ronaldoTraits.put(Trait.european, 1.0);
        ronaldoTraits.put(Trait.american, 0.0);
        ronaldoTraits.put(Trait.superpower, 0.0);
        ronaldoTraits.put(Trait.villain, 0.0);
        ronaldoTraits.put(Trait.young, 0.8);
        ronaldoTraits.put(Trait.asian, 0.0);
        ronaldoTraits.put(Trait.royal, 0.0);
        ronaldoTraits.put(Trait.writer, 0.0);
        ronaldoTraits.put(Trait.animated, 0.0);
        ronaldo.setAllCharacterInfo(ronaldoTraits);
        characters.add(ronaldo);

        // Cleopatra
        Character cleopatra = new Character("Kleopatra");
        HashMap<Trait, Double> cleopatraTraits = new HashMap<>();
        cleopatraTraits.put(Trait.human, 1.0);
        cleopatraTraits.put(Trait.fictional, 0.0);
        cleopatraTraits.put(Trait.male, 0.0);
        cleopatraTraits.put(Trait.alive, 0.0);
        cleopatraTraits.put(Trait.athlete, 0.0);
        cleopatraTraits.put(Trait.musician, 0.0);
        cleopatraTraits.put(Trait.actor, 0.0);
        cleopatraTraits.put(Trait.scientist, 0.0);
        cleopatraTraits.put(Trait.politician, 1.0);
        cleopatraTraits.put(Trait.european, 0.0);
        cleopatraTraits.put(Trait.american, 0.0);
        cleopatraTraits.put(Trait.superpower, 0.0);
        cleopatraTraits.put(Trait.villain, 0.2);
        cleopatraTraits.put(Trait.young, 0.0);
        cleopatraTraits.put(Trait.asian, 0.0);
        cleopatraTraits.put(Trait.royal, 1.0);
        cleopatraTraits.put(Trait.writer, 0.0);
        cleopatraTraits.put(Trait.animated, 0.0);
        cleopatra.setAllCharacterInfo(cleopatraTraits);
        characters.add(cleopatra);

        // The Joker
        Character joker = new Character("Der Joker");
        HashMap<Trait, Double> jokerTraits = new HashMap<>();
        jokerTraits.put(Trait.human, 1.0);
        jokerTraits.put(Trait.fictional, 1.0);
        jokerTraits.put(Trait.male, 1.0);
        jokerTraits.put(Trait.alive, 1.0);
        jokerTraits.put(Trait.athlete, 0.0);
        jokerTraits.put(Trait.musician, 0.0);
        jokerTraits.put(Trait.actor, 0.0);
        jokerTraits.put(Trait.scientist, 0.0);
        jokerTraits.put(Trait.politician, 0.0);
        jokerTraits.put(Trait.european, 0.0);
        jokerTraits.put(Trait.american, 1.0);
        jokerTraits.put(Trait.superpower, 0.0);
        jokerTraits.put(Trait.villain, 1.0);
        jokerTraits.put(Trait.young, 0.5);
        jokerTraits.put(Trait.asian, 0.0);
        jokerTraits.put(Trait.royal, 0.0);
        jokerTraits.put(Trait.writer, 0.0);
        jokerTraits.put(Trait.animated, 0.3);
        joker.setAllCharacterInfo(jokerTraits);
        characters.add(joker);

        characters.add(buildCharacter("Barack Obama",
                1.0, 0.0, 1.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.5, 0.0));
        characters.add(buildCharacter("Mickey Mouse",
                0.0, 1.0, 1.0, 1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0));
        characters.add(buildCharacter("Bruce Lee",
                1.0, 0.0, 1.0, 0.0, 1.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.3, 0.0, 0.0, 1.0, 1.0, 0.0, 0.2, 0.0));
        characters.add(buildCharacter("Marie Curie",
                1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.3, 0.0));
        characters.add(buildCharacter("Sherlock Holmes",
                1.0, 1.0, 1.0, 1.0, 0.0, 0.2, 0.0, 0.5, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("William Shakespeare",
                1.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.3, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0));
        characters.add(buildCharacter("Beyoncé",
                1.0, 0.0, 0.0, 1.0, 0.0, 1.0, 0.3, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.8, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Queen Elizabeth II",
                1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.5, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0));
        characters.add(buildCharacter("Mahatma Gandhi",
                1.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.4, 0.0));
        characters.add(buildCharacter("Pikachu",
                0.0, 1.0, 0.5, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 1.0, 0.7, 0.0, 0.0, 1.0));
        characters.add(buildCharacter("Serena Williams",
                1.0, 0.0, 0.0, 1.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.7, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Tom Brady",
                1.0, 0.0, 1.0, 1.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.3, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Usain Bolt",
                1.0, 0.0, 1.0, 1.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.6, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Oprah Winfrey",
                1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.8, 0.0, 0.2, 0.0, 1.0, 0.0, 0.0, 0.2, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Bill Gates",
                1.0, 0.0, 1.0, 1.0, 0.0, 0.0, 0.0, 0.8, 0.0, 0.0, 1.0, 0.0, 0.0, 0.1, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Meryl Streep",
                1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Johnny Depp",
                1.0, 0.0, 1.0, 1.0, 0.0, 0.8, 1.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Leonardo DiCaprio",
                1.0, 0.0, 1.0, 1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.3, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Ed Sheeran",
                1.0, 0.0, 1.0, 1.0, 0.0, 1.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.5, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("The Weeknd",
                1.0, 0.0, 1.0, 1.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.8, 0.0, 0.0, 0.8, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Neil deGrasse Tyson",
                1.0, 0.0, 1.0, 1.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Stephen Hawking",
                1.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Vladimir Putin",
                1.0, 0.0, 1.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 1.0, 0.0, 0.0, 0.5, 0.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Kamala Harris",
                1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 1.0, 0.0, 0.0, 0.7, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Dwayne Johnson",
                1.0, 0.0, 1.0, 1.0, 0.7, 0.0, 1.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.3, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Margot Robbie",
                1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.3, 0.8, 0.0, 0.0, 0.7, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Michael Jordan",
                1.0, 0.0, 1.0, 1.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("LeBron James",
                1.0, 0.0, 1.0, 1.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.5, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Roger Federer",
                1.0, 0.0, 1.0, 1.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Naomi Osaka",
                1.0, 0.0, 0.0, 1.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 1.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Rihanna",
                1.0, 0.0, 0.0, 1.0, 0.0, 1.0, 0.8, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.7, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Taylor Swift",
                1.0, 0.0, 0.0, 1.0, 0.0, 1.0, 0.2, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.7, 0.0, 0.0, 0.5, 0.0));
        characters.add(buildCharacter("Lady Gaga",
                1.0, 0.0, 0.0, 1.0, 0.0, 1.0, 0.8, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.7, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("The Rock",
                1.0, 0.0, 1.0, 1.0, 0.7, 0.0, 1.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.3, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Tom Cruise",
                1.0, 0.0, 1.0, 1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Brad Pitt",
                1.0, 0.0, 1.0, 1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Angelina Jolie",
                1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Will Smith",
                1.0, 0.0, 1.0, 1.0, 0.0, 0.8, 1.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Denzel Washington",
                1.0, 0.0, 1.0, 1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Tom Hanks",
                1.0, 0.0, 1.0, 1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Gal Gadot",
                1.0, 0.0, 0.0, 1.0, 0.3, 0.0, 1.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.7, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Harry Styles",
                1.0, 0.0, 1.0, 1.0, 0.0, 1.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Ariana Grande",
                1.0, 0.0, 0.0, 1.0, 0.0, 1.0, 0.5, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Dua Lipa",
                1.0, 0.0, 0.0, 1.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Post Malone",
                1.0, 0.0, 1.0, 1.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.8, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Billie Eilish",
                1.0, 0.0, 0.0, 1.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Justin Bieber",
                1.0, 0.0, 1.0, 1.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.5, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Shakira",
                1.0, 0.0, 0.0, 1.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.7, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Cristiano Ronaldo",
                1.0, 0.0, 1.0, 1.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.8, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Neymar Jr",
                1.0, 0.0, 1.0, 1.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.7, 1.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Kylian Mbappé",
                1.0, 0.0, 1.0, 1.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Donald Trump",
                1.0, 0.0, 1.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 1.0, 0.0, 0.2, 0.2, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Joe Biden",
                1.0, 0.0, 1.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Elon Musk",
                1.0, 0.0, 1.0, 1.0, 0.0, 0.0, 0.0, 1.0, 0.2, 0.2, 1.0, 0.0, 0.1, 0.5, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Mark Zuckerberg",
                1.0, 0.0, 1.0, 1.0, 0.0, 0.0, 0.0, 0.8, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Jeff Bezos",
                1.0, 0.0, 1.0, 1.0, 0.0, 0.0, 0.0, 0.5, 0.0, 0.0, 1.0, 0.0, 0.0, 0.1, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Lionel Messi",
                1.0, 0.0, 1.0, 1.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.2, 0.8, 0.0, 0.0, 0.8, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Pele",
                1.0, 0.0, 1.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Diego Maradona",
                1.0, 0.0, 1.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("David Beckham",
                1.0, 0.0, 1.0, 1.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Ronaldinho",
                1.0, 0.0, 1.0, 1.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.5, 1.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Zinedine Zidane",
                1.0, 0.0, 1.0, 1.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Novak Djokovic",
                1.0, 0.0, 1.0, 1.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.3, 1.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Muhammad Ali",
                1.0, 0.0, 1.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Mike Tyson",
                1.0, 0.0, 1.0, 1.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.2, 0.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Giannis Antetokounmpo",
                1.0, 0.0, 1.0, 1.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.7, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Kobe Bryant",
                1.0, 0.0, 1.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Stephen Curry",
                1.0, 0.0, 1.0, 1.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.7, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Kevin Durant",
                1.0, 0.0, 1.0, 1.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.5, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Venus Williams",
                1.0, 0.0, 0.0, 1.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.5, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Rafael Nadal",
                1.0, 0.0, 1.0, 1.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Jackie Chan",
                1.0, 0.0, 1.0, 1.0, 0.8, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Jet Li",
                1.0, 0.0, 1.0, 1.0, 1.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Arnold Schwarzenegger",
                1.0, 0.0, 1.0, 1.0, 1.0, 0.0, 1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Sylvester Stallone",
                1.0, 0.0, 1.0, 1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Jean-Claude Van Damme",
                1.0, 0.0, 1.0, 1.0, 0.8, 0.0, 1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Ryan Reynolds",
                1.0, 0.0, 1.0, 1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.3, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Ryan Gosling",
                1.0, 0.0, 1.0, 1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.2, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Matthew McConaughey",
                1.0, 0.0, 1.0, 1.0, 0.5, 0.0, 1.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("George Clooney",
                1.0, 0.0, 1.0, 1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Robert Downey Jr",
                1.0, 0.0, 1.0, 1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Chris Evans",
                1.0, 0.0, 1.0, 1.0, 0.5, 0.0, 1.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.3, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Chris Hemsworth",
                1.0, 0.0, 1.0, 1.0, 0.7, 0.0, 1.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.3, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Robert Pattinson",
                1.0, 0.0, 1.0, 1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Timothee Chalamet",
                1.0, 0.0, 1.0, 1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Zendaya",
                1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Emma Watson",
                1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.7, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Emma Stone",
                1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.7, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Scarlett Johansson",
                1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.3, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Jennifer Lawrence",
                1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.5, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Charlize Theron",
                1.0, 0.0, 0.0, 1.0, 0.3, 0.0, 1.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Jennifer Aniston",
                1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Eminem",
                1.0, 0.0, 1.0, 1.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.3, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Drake",
                1.0, 0.0, 1.0, 1.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.5, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Kanye West",
                1.0, 0.0, 1.0, 1.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.1, 0.3, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Jay-Z",
                1.0, 0.0, 1.0, 1.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.3, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Nicki Minaj",
                1.0, 0.0, 0.0, 1.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.7, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Cardi B",
                1.0, 0.0, 0.0, 1.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.7, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Kendrick Lamar",
                1.0, 0.0, 1.0, 1.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.5, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Snoop Dogg",
                1.0, 0.0, 1.0, 1.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Travis Scott",
                1.0, 0.0, 1.0, 1.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.8, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Calvin Harris",
                1.0, 0.0, 1.0, 1.0, 0.0, 1.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.5, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("David Guetta",
                1.0, 0.0, 1.0, 1.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.3, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Britney Spears",
                1.0, 0.0, 0.0, 1.0, 0.0, 1.0, 0.5, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
        characters.add(buildCharacter("Christina Aguilera",
                1.0, 0.0, 0.0, 1.0, 0.0, 1.0, 0.3, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0));

        return characters;
    }

    private Character buildCharacter(String name,
            double human, double fictional, double male, double alive,
            double athlete, double musician, double actor, double scientist,
            double politician, double european, double american, double superpower,
            double villain, double young, double asian, double royal,
            double writer, double animated) {
        Character c = new Character(name);
        HashMap<Trait, Double> t = new HashMap<>();
        t.put(Trait.human, human);
        t.put(Trait.fictional, fictional);
        t.put(Trait.male, male);
        t.put(Trait.alive, alive);
        t.put(Trait.athlete, athlete);
        t.put(Trait.musician, musician);
        t.put(Trait.actor, actor);
        t.put(Trait.scientist, scientist);
        t.put(Trait.politician, politician);
        t.put(Trait.european, european);
        t.put(Trait.american, american);
        t.put(Trait.superpower, superpower);
        t.put(Trait.villain, villain);
        t.put(Trait.young, young);
        t.put(Trait.asian, asian);
        t.put(Trait.royal, royal);
        t.put(Trait.writer, writer);
        t.put(Trait.animated, animated);
        c.setAllCharacterInfo(t);
        return c;
    }

    public List<Character> getCharacterInfoFromDB() {
        Map<String, Character> characterMap = new LinkedHashMap<>();

        try (DBContext ctx = new DBContext(env)) {
            DatabaseInitializer.initializeDatabase(ctx.connection);

            ctx.db
                    .select(DSL.field("char_name", String.class),
                            DSL.field("trait_name", String.class),
                            DSL.field("value", Double.class))
                    .from(DSL.table("character_traits"))
                    .fetch()
                    .forEach(row -> {
                        Character character = characterMap.computeIfAbsent(row.value1(), Character::new);
                        try {
                            character.setCharacterInfo(Trait.valueOf(row.value2()), row.value3());
                        } catch (IllegalArgumentException ignored) {
                            // Unknown trait in DB, skip
                        }
                    });
        } catch (SQLException e) {
            System.err.println("DB-Fehler: " + e.getMessage());
            System.out.println("(Keine DB-Verbindung, nutze lokale Daten)");
            return getCharacterInfoFromLocalData();
        } catch (Exception e) {
            System.err.println("DB-Initialisierungsfehler: " + e.getMessage());
            System.out.println("(Nutze lokale Daten)");
            return getCharacterInfoFromLocalData();
        }

        return new ArrayList<>(characterMap.values());
    }

    public List<Trait> getTraitsFromDB() {
        List<Trait> traits = new ArrayList<>();

        try (DBContext ctx = new DBContext(env)) {
            ctx.db
                    .select(DSL.field("name", String.class))
                    .from(DSL.table("traits"))
                    .fetch()
                    .forEach(row -> {
                        try {
                            traits.add(Trait.valueOf(row.value1()));
                        } catch (IllegalArgumentException ignored) {
                            // DB has trait not in enum, skip
                        }
                    });
        } catch (SQLException e) {
            System.err.println("DB-Fehler: " + e.getMessage());
            return List.of(Trait.values());
        }

        return traits;
    }

    public static boolean characterExists(String name, DBContext db) {
        return db.db.fetchExists(
                DSL.selectOne()
                        .from(DSL.table("characters"))
                        .where(DSL.field("name").eq(name)));
    }

    public static Double getTraitValue(String charName, Trait trait, DBContext db) {
        var record = db.db
                .select(DSL.field("value", Double.class))
                .from(DSL.table("character_traits"))
                .where(DSL.field("char_name").eq(charName)
                        .and(DSL.field("trait_name").eq(trait.name())))
                .fetchOne();
        return record == null ? null : record.value1();
    }
}
