package myropolskyi.poetry.corpus.model;

import jakarta.persistence.*;
import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "coordinate_segments", schema = "russian_poetry_corpus")
public class CoordinateSegment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_coordinate_segment")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_sub_sentence")
    private SubSentence subSentence;

    private String text;

    private Integer startChar;

    private Integer endChar;

    private Integer startSyllableDistanceFromSentenceBeginning;

    private Integer endSyllableDistanceFromSentenceBeginning;


}