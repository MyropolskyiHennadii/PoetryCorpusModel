# That is the model for russian_poetry_corpus database

## Database Schema

### Entities

| Entity | Table | Description |
|--------|-------|-------------|
| Author | `authors` | Poet/author information |
| BooksSource | `books_source` | Book or publication source |
| Poem | `poems` | Individual poem |
| MetricalLine | `metrical_lines` | Single metrical line of a poem |
| GrammaticalLine | `grammatical_lines` | Grammatical analysis of a metrical line |
| Rhyme | `rhymes` | Rhyme characteristics of a metrical line |
| Strophe | `strophes` | Strophe characteristics of a metrical line |
| MetersGroup | `meters_group` | Meter type definitions |
| PoemSentence | `poem_sentences` | Sentence extracted from a poem |
| SubSentence | `sub_sentences` | Sub-sentence (clause) within a poem sentence |
| CoordinateSegment | `coordinate_segments` | Coordinate segment within a sub-sentence |
| ExtractedRange | `extracted_ranges` | Character range extracted from a sub-sentence |

### Key Columns (`metrical_lines`)

| Column | Type | Description |
|--------|------|-------------|
| `id_metrical_line` | INT | Primary key |
| `id_verse` | INT | FK → `poems` |
| `row_key` | INT | Line position within the poem |
| `line` | VARCHAR | Original text of the line |
| `representation` | VARCHAR | Numerical stress pattern (e.g., `0010010`) |
| `meter_group` | VARCHAR | Meter type name (e.g., Анапест) |
| `number_of_tonic_feet` | INT | Number of metrical feet |
| `representation_with_spaces` | VARCHAR | Stress pattern split by words (e.g., `0 01 0 010`) |
| `irregularity_on_syllable` | INT | Syllable position of metrical irregularity (0 = none) |
| `length` | INT | Total number of syllables in the line |
| `ending` | VARCHAR | Clausula type: `1` = masculine, `10` = feminine, `100` = dactylic, etc. (pattern mirrors the ending stress) |

### Entity Relationships

```
Author (1) ──────────< (N) BooksSource (1) ──< (N) Poem
                              │                   │
                              ├──< (N) Poem...    ├──< (N) MetricalLine
                              │                   │         ├──── (1) GrammaticalLine
                              │                   │         ├──── (1) Rhyme
                              │                   │         └──── (1) Strophe
                              │                   │
                              └──< (N) PoemSentence
                                          │
                  ┌───────────────────────────────────────────┐
                  │           SubSentence                     │
                  │  FK: id_book_source   → BooksSource       │
                  │  FK: id_verse         → Poem              │
                  │  FK: id_poem_sentence → PoemSentence      │
                  │                                           │
                  │  ├──< (N) CoordinateSegment               │
                  │  └──< (N) ExtractedRange                  │
                  └───────────────────────────────────────────┘

MetersGroup (standalone, no FK relations)
```

### Relationship Details

| Parent | Child | Type | FK Column |
|--------|-------|------|-----------|
| Author | BooksSource | One-to-Many | `id_author` |
| BooksSource | Poem | One-to-Many | `id_book_source` |
| BooksSource | SubSentence | One-to-Many | `id_book_source` |
| Poem | MetricalLine | One-to-Many | `id_verse` |
| Poem | SubSentence | One-to-Many | `id_verse` |
| MetricalLine | GrammaticalLine | One-to-One | `id_metrical_line` |
| MetricalLine | Rhyme | One-to-One | `id_metrical_line` |
| MetricalLine | Strophe | One-to-One | `id_metrical_line` |
| PoemSentence | SubSentence | One-to-Many | `id_poem_sentence` |
| BooksSource | PoemSentence | One-to-Many | `id_book_source` |
| Poem | PoemSentence | One-to-Many | `id_verse` |
| SubSentence | CoordinateSegment | One-to-Many | `id_sub_sentence` |
| SubSentence | ExtractedRange | One-to-Many | `id_sub_sentence` |
