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
@Table(name = "wordacc_reference", schema = "russian_poetry_corpus")
public class WordaccReference {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_wordacc")
    private Integer id;

    // cultural / geographic / religious attribution, e.g. "Античная Греция", "Россия"
    private String wordacc;

    @OneToMany(mappedBy = "wordaccReference")
    private List<Onomastic> onomastics;
}
