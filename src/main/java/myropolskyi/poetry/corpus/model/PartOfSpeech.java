package myropolskyi.poetry.corpus.model;

import lombok.Getter;

@Getter
public enum PartOfSpeech {
    PARENTHETICAL_WORD("Вводное слово"),
    FINITE_VERB("Глагол в личной форме"),
    ADVERBIAL_PARTICIPLE("Деепричастие"),
    INFINITIVE("Инфинитив"),
    PREDICATIVE_PRONOUN("Местоимение предикатив"),
    SUBSTANTIVE_PRONOUN("Местоимение существительное"),
    PRONOMINAL_ADJECTIVE("Местоименное прилагательное"),
    ADVERB("Наречие"),
    ADJECTIVE("Прилагательное"),
    PARTICIPLE("Причастие"),
    FUNCTION_WORD("Служебное"),
    NOUN("Существительное"),
    PHRASEOLOGICAL_UNIT("Фразеологизм"),
    CARDINAL_NUMERAL("Числительное количественное");

    private final String russianName;

    PartOfSpeech(String russianName) {
        this.russianName = russianName;
    }

    public static PartOfSpeech fromRussian(String russianName) {
        for (PartOfSpeech pos : values()) {
            if (pos.russianName.equals(russianName)) {
                return pos;
            }
        }
        throw new IllegalArgumentException("Unknown part of speech: " + russianName);
    }
}
