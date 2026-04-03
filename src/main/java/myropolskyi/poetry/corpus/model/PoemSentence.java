package myropolskyi.poetry.corpus.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.List;
import java.util.Map;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "poem_sentences", schema = "russian_poetry_corpus", uniqueConstraints = {@UniqueConstraint(name = "id_poem_sentences_UNIQUE",
        columnNames = {"id_poem_sentences"})})
public class PoemSentence {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_poem_sentences")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_book_source")
    private BooksSource bookSource;

    @ManyToOne
    @JoinColumn(name = "id_verse")
    private Poem poem;

    @OneToMany(mappedBy = "poemSentence")
    private List<SubSentence> subSentences;

    private Integer idSentence;

    private Integer idMetricalLinesStart;

    private Integer idMetricalLinesEnd;

    private String sentenceText;

    private Integer sentenceWordLen;

    private Integer sentenceSyllableLen;

    private Integer linesInSentence;

    private Integer syllablesFromLineStart;

    private Integer syllablesFromLineEnd;

    private Integer syllablesFromPoemStart;

    private String sentenceDelimiter;

    private Double sentenceRatioToPoem;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "sentence_dependency_tree", columnDefinition = "json")
    private Map<String, Object> sentenceDependencyTree;


    private Integer maxSubordinationLevel;


}