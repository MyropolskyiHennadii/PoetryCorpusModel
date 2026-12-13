package myropolskyi.poetry.corpus.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "poems", schema = "russian_poetry_corpus")
public class Poem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_verse")
    private Integer id;

    private Integer oldId;

    @ManyToOne
    @JoinColumn(name = "id_book_source")
    private BooksSource bookSource;

    @OneToMany(mappedBy = "poem")
    private List<MetricalLine> metricalLines;

    @OneToMany(mappedBy = "poem")
    private List<SubSentence> subSentences;

    @OneToMany(mappedBy = "poem")
    private List<PoemSentence> poemSentences;

    @OneToMany(mappedBy = "poem")
    private List<Onomastic> onomastics;

    private String translateFrom;

    private String meterGroup;

    private String poemTitle;

    private String poemInfo;

    private String dedicatedTo;

    private String epigraph;

    private String poemDate;

    private Integer maxNumberOfStressInLines;

    private String poemLink;

    private Float coefficientMonotone;

    private Integer poemYear;

    private Integer poemSyllableLen;

    private Integer poemWordLen;

    private Integer poemLineLen;

    private Byte syntaxSuspicious;


}