package engine;

import model.Trait;
import org.jooq.InsertValuesStep3;
import org.jooq.impl.DSL;
import org.jooq.Record;
import util.DBContext;

import java.util.Map;

public class CharacterLearner {
    private static final double UNKNOWN_TRAIT_VALUE = 0.5;

    public static void saveOrUpdateCharacter(String name, Map<Trait, Double> sessionAnswers, DBContext db) {
        if (db == null) {
            return;
        }
        if (CharacterEngine.characterExists(name, db)) {
            mergeTraits(name, sessionAnswers, db);
        } else {
            insertCharacter(name, sessionAnswers, db);
        }
    }

    private static void mergeTraits(String charName, Map<Trait, Double> sessionAnswers, DBContext db) {
        for (Map.Entry<Trait, Double> entry : sessionAnswers.entrySet()) {
            Trait trait = entry.getKey();
            Double stored = CharacterEngine.getTraitValue(charName, trait, db);
            if (stored == null || stored == UNKNOWN_TRAIT_VALUE) {
                continue;
            }
            double newValue = (stored + entry.getValue()) / 2.0;
            db.db
                .update(DSL.table("character_traits"))
                .set(DSL.field("value"), newValue)
                .where(DSL.field("char_name").eq(charName)
                        .and(DSL.field("trait_name").eq(trait.name())))
                .execute();
        }
    }

    private static void insertCharacter(String charName, Map<Trait, Double> sessionAnswers, DBContext db) {
        db.db
            .insertInto(DSL.table("characters"))
            .columns(DSL.field("name"))
            .values(charName)
            .execute();

        InsertValuesStep3<Record, Object, Object, Object> batch = db.db
            .insertInto(DSL.table("character_traits"),
                DSL.field("char_name"), DSL.field("trait_name"), DSL.field("value"));
        for (Trait trait : Trait.values()) {
            batch = batch.values(charName, trait.name(), sessionAnswers.getOrDefault(trait, UNKNOWN_TRAIT_VALUE));
        }
        batch.execute();
    }
}
