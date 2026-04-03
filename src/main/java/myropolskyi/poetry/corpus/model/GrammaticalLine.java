package myropolskyi.poetry.corpus.model;

import jakarta.persistence.*;
import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "grammatical_lines", schema = "russian_poetry_corpus")
public class GrammaticalLine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_grammatical_analysis")
    private Integer id;

    @OneToOne
    @JoinColumn(name = "id_metrical_line")
    private MetricalLine metricalLine;

    private String representation;


}