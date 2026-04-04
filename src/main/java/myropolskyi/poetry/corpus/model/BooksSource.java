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
@Table(name = "books_source", schema = "russian_poetry_corpus")
public class BooksSource {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_book_source")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_author")
    private Author author;

    @OneToMany(mappedBy = "bookSource")
    private List<Poem> poems;

    @OneToMany(mappedBy = "bookSource")
    private List<SubSentence> subSentences;

    @OneToMany(mappedBy = "bookSource")
    private List<PoemSentence> poemSentences;

    private String bookTitle;

    private String bookData;


}