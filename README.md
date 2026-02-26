# Introductory Programming Search Engine

## Overview
Group 29's final project for IT University of Copenhagen's Introductory Programming course (2024): Complete search engine with inverted index, OR queries, and TF-IDF ranking.
Implements Tasks 1-5: refactoring, empty query handling, page validation, inverted indexing, multi-word/OR queries, and ranking algorithms.

## Key Findings

### Iterative Refactoring Essential
Initial class diagram → final production structure through continuous refactoring across all tasks.
Main, QueryHandler, Pages, InvertedIndex, Ranker, SearchTermHandler emerged organically.

### Inverted Index Dramatically Faster
HashMap<String, Set<String>> maps words → "URL*Title" pages, skipping linear page scans.
Content indexed from line 3+ (post-URL/title); titles skipped due to casing/multi-word complexity.

### TF-IDF Outperforms Pure Term Frequency
Query "word1 OR word3": Page2 scores 0.15 (TF-IDF) vs 0.50 (TF), downweighting common terms.
Cumulative scoring for multi-word queries (spaces); max score per page across OR branches.

### Query Parsing Robust (Mostly)
spaceHandler() for multi-word AND; orHandler() splits/combines OR subqueries with intersection.
Handles "word1 word2", "word1 OR word2", "word1 word2 OR word3 word4".

## Methods
- **InvertedIndex**: Constructor builds word→pages mapping; get() retrieves matches
- **QueryHandler**: spaceHandler() + intersectionOfResults(); orHandler() unions subquery results
- **SearchTermHandler**: format() splits queries; handles OR vs space cases
- **Ranker**: createRankedMap() → calculateScore() (tf * idf per term, summed)
- **Pages**: Parses *PAGE blocks, validates ≥3 lines (URL+title+content)

## Tech Stack
- Java + Gradle build
- JUnit 4 testing (97% coverage)
- Jacoco test reports
- Git version control
- JavaScript frontend (code.js)

## Reproducibility
Install dependencies:
./gradlew build test
