# Changelog

## [2.0.0] - 13.12.2026

### Added
- Table `onomastics` — migrated from standalone `onomastics.brodsky` database. Contains 2,958 proper name occurrences across 521 Brodsky poems. Each row links a proper name to a specific poem (`id_verse` FK → `poems`) and line (`row_key`).
  - `wordform` — the proper name (canonical form)
  - `wordtype` — semantic category (31 types: топоним, персонаж библейский, историко-культурный деятель, etc.)
  - `descript` — further description (century, city, field of activity)
  - `itisname` — 1 if the name appears in the poem title
  - `itisepig` — 1 if in epigraph
  - `itisdedc` — 1 if in dedication
  - `id_wordacc` — FK → `wordacc_reference`
- Table `wordacc_reference` — lookup table for cultural/geographic/religious attribution of proper names (70 entries). Normalized from the former `wordacc` varchar field.
- Java entities `Onomastic`, `WordaccReference`; `Poem.onomastics` back-reference.

### Notes on original `onomastics.brodsky` fields

Dropped (redundant with corpus):
- `author` — always "Бродский Иосиф Александрович"
- `book` — resolved to `id_verse` via `books_source.book_title` + `poems.old_id`
- `poemkey` — = `poems.old_id`
- `poemname` — = `poems.poem_title`
- `poemdata` — = `poems.poem_date`
- `verse` — = `metrical_lines.line`

Kept / transformed:
- `versekey` → `row_key` (when `itisname=1`, `row_key` is often 1 = title line, not body line 1)
- `wordacc` → `wordacc_reference` + FK `id_wordacc` (civilizational "home" of the name)
- `wordtype` — kind of entity (person, place, concept, artifact, deity, ...); 31 values
- `descript` — secondary qualifier (e.g. "Литература, 19 век")
- `itisname`, `itisepig`, `itisdedc` — flags allowing exclusion of titles, epigraphs and dedications from analysis of names within the poetic text

## [1.1.0] - 13.04.2026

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
