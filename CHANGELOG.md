# Changelog

## [1.1.0] - 04.04.2026

### Fixed — Naming inconsistencies in PK columns (singular convention)
- `metrical_lines.id_metrical_lines` → `id_metrical_line`
- `grammatical_lines.id_grammatical_analysis` → `id_grammatical_line`
- `rhymes.id_rhymes` → `id_rhyme`
- `strophes.id_strophes` → `id_strophe`
- `poem_sentences.id_poem_sentences` → `id_poem_sentence`
- `meters_group.id_meters` → `id_meters_group`

### Fixed — Java field naming
- `BooksSource.idAuthor` → `author` (consistent with other `@ManyToOne` fields)

### Removed
- Redundant `@UniqueConstraint` on PK column in `PoemSentence`

### Added — Missing bidirectional relationships
- `Poem.poemSentences` (`@OneToMany` back to `PoemSentence`)
- `BooksSource.poemSentences` (`@OneToMany` back to `PoemSentence`)

### Fixed — Miscellaneous
- Artifact name typo in `pom.xml`: `PoetryCorposModel` → `PoetryCorpusModel`

### Improved
- `README.md` — clarified `SubSentence` entity relationship diagram
