package myropolskyi.poetry.corpus.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.List;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "sub_sentences", schema = "russian_poetry_corpus")
public class SubSentence {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_sub_sentence")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_poem_sentence")
    private PoemSentence poemSentence;

    @ManyToOne
    @JoinColumn(name = "id_book_source")
    private BooksSource bookSource;

    @ManyToOne
    @JoinColumn(name = "id_verse")
    private Poem poem;

    @OneToMany(mappedBy = "subSentence")
    private List<CoordinateSegment> coordinateSegments;

    @OneToMany(mappedBy = "subSentence")
    private List<ExtractedRange> extractedRanges;

    private String subId;

    private String text;

    private Integer startChar;

    private Integer endChar;

    private Integer startSyllableDistanceFromSentenceBeginning;

    private Integer endSyllableDistanceFromSentenceBeginning;

    private Integer syllableCount;

    private Integer startMetricalLine;

    private Integer distanceFromLineBeginningStart;

    private Integer endMetricalLine;

    private Integer distanceFromLineBeginningEnd;

    private String relation;

    private String parentSubId;

    private Integer subordinationLevel;

    private Boolean hasGaps;

    private Instant processingTimestamp;

    private Integer gapsLength;


}