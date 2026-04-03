package myropolskyi.poetry.corpus.model;

import jakarta.persistence.*;
import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "metrical_lines", schema = "russian_poetry_corpus")
public class MetricalLine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_metrical_lines")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_verse")
    private Poem poem;

    @OneToOne(mappedBy = "metricalLine")
    private GrammaticalLine grammaticalLine;

    @OneToOne(mappedBy = "metricalLine")
    private Rhyme rhyme;

    @OneToOne(mappedBy = "metricalLine")
    private Strophe strophe;

    private Integer rowKey;

    private String line;

    private String representation;

    private String meterGroup;

    private Integer numberOfTonicFeet;

    private String representationWithSpaces;

    private Integer irregularityOnSyllable;

    private Integer length;

    private String ending;


}