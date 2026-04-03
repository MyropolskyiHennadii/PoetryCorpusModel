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
@Table(name = "authors", schema = "russian_poetry_corpus")
public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_author")
    private Integer id;

    private String authorsName;

    @OneToMany(mappedBy = "author")
    private List<BooksSource> booksSources;
}