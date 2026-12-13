package myropolskyi.poetry.corpus.model;

import jakarta.persistence.*;
import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "onomastics", schema = "russian_poetry_corpus")
public class Onomastic {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_onomastic")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_verse")
    private Poem poem;

    // line number within the poem (= metrical_lines.row_key); often 1 for title occurrences
    private Integer rowKey;

    // proper name, canonical form
    private String wordform;

    // ontological category (31 types)
    private String wordtype;

    // secondary qualifier (century, city, field of activity)
    private String descript;

    // 1 if the name occurs in the poem title
    private Byte itisname;

    // 1 if in epigraph
    private Byte itisepig;

    // 1 if in dedication
    private Byte itisdedc;

    @ManyToOne
    @JoinColumn(name = "id_wordacc")
    private WordaccReference wordaccReference;
}
