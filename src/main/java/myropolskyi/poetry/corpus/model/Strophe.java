package myropolskyi.poetry.corpus.model;

import jakarta.persistence.*;
import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "strophes", schema = "russian_poetry_corpus")
public class Strophe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_strophes")
    private Integer id;

    @OneToOne
    @JoinColumn(name = "id_metrical_line")
    private MetricalLine metricalLine;


    private String rhymeType;

    private String stropheType;

    private String solidForm;


}