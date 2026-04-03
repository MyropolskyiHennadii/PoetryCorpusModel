package myropolskyi.poetry.corpus.model;

import jakarta.persistence.*;
import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "rhymes", schema = "russian_poetry_corpus")
public class Rhyme {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_rhymes")
    private Integer id;

    @OneToOne
    @JoinColumn(name = "id_metrical_line")
    private MetricalLine metricalLine;

    private String rhymeSort;

    private String rhymeKind;

    private String rhymeGender;

    private String grammatical;

    private String clause;


}