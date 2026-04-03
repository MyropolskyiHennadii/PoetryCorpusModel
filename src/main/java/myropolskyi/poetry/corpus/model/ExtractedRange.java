package myropolskyi.poetry.corpus.model;

import jakarta.persistence.*;
import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "extracted_ranges", schema = "russian_poetry_corpus")
public class ExtractedRange {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_extracted_range")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_sub_sentence")
    private SubSentence subSentence;

    private Integer startChar;

    private Integer endChar;


}