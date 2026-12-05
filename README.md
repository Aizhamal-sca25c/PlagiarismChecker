# Plagiarism & Text Similarity Checker

**Presentation:** [Add presentation link here]

**Video Demonstration:** [Add video link here]

---

## 1. Project Overview

**Plagiarism & Text Similarity Checker** is a Java application that compares two text documents and measures how similar they are.

The program uses text normalization, tokenization, Jaccard similarity, and 3-word N-grams to identify common words and phrases between documents.

The application generates a similarity report containing word counts, similarity percentages, overlapping sentences, common phrases, and a final similarity level.

## 2. Project Objectives

- Compare two text documents.
- Normalize text by converting it to lowercase and removing punctuation.
- Remove unnecessary whitespace.
- Split text into individual words (tokenization).
- Generate 3-word N-grams.
- Calculate Word Jaccard Similarity.
- Calculate N-gram Jaccard Similarity.
- Find common phrases and overlapping sentences.
- Generate a structured similarity report.
- Handle empty documents and short texts without crashing.

## 3. Technologies Used

- **Programming Language:** Java
- **IDE:** IntelliJ IDEA
- **Libraries:** Java Standard Library
- **File Handling:** `java.nio.file`
- **Data Structures:** ArrayList, HashSet, Arrays, Lists, Sets

## 4. Project Architecture

The project is divided into five Java classes.

| Class | Responsibility |
|---|---|
| Main.java | Runs the application and displays the report. |
| FileHandler.java | Reads text documents from files. |
| TextProcessor.java | Cleans, normalizes, tokenizes text, creates N-grams, and removes stop words. |
| SimilarityCalculator.java | Calculates Jaccard and N-gram similarity and finds common phrases. |
| PhraseExtractor.java | Extracts sentences from documents. |

### Project Structure

```text
PlagiarismChecker/
│
├── src/
│   ├── Main.java
│   ├── FileHandler.java
│   ├── PhraseExtractor.java
│   ├── SimilarityCalculator.java
│   └── TextProcessor.java
│
├── text_files/
│   ├── text1.txt
│   └── text2.txt
│
├── tests/
│   ├── test01_identical/
│   ├── test02_different/
│   ├── test03_partial_overlap/
│   ├── test04_empty_first/
│   ├── test05_both_empty/
│   ├── test06_same_words_different_order/
│   ├── test07_case_and_punctuation/
│   ├── test08_extra_spaces/
│   ├── test09_stop_words/
│   └── test10_short_text/
│
└── README.md
```

Each test folder contains:

- `input1.txt`
- `input2.txt`
- `expected_output.txt`

## 5. Algorithms Used

### 5.1 Text Cleaning and Normalization

The program:

1. Converts all characters to lowercase.
2. Removes punctuation and special characters.
3. Removes extra spaces and normalizes whitespace.

Example:

Input:

```text
HELLO WORLD! THIS IS JAVA.
```

Output:

```text
hello world this is java
```

### 5.2 Tokenization

Tokenization splits the cleaned text into individual words.

Example:

```text
java is easy to learn
```

Tokens:

```text
java
is
easy
to
learn
```

### 5.3 Stop Word Removal

The project includes a separate method for removing common English stop words.

Examples include:

- the
- is
- a
- an
- and
- or
- in
- on
- of
- to

This method is implemented as an additional text-processing utility and is not applied to the main similarity calculations.

### 5.4 N-gram Generation

The program generates 3-word sequences from each sentence.

Example:

Input:

```text
java is easy to learn
```

3-word N-grams:

```text
java is easy
is easy to
easy to learn
```

N-grams help identify matching word sequences.

### 5.5 Jaccard Similarity

The program uses the Jaccard Similarity algorithm to compare unique word sets.

Formula:

```text
J(A,B) = |A ∩ B| / |A ∪ B| × 100%
```

Where:

- A and B are sets of words.
- Intersection represents common words.
- Union represents all unique words.

The same principle is used to calculate 3-word N-gram similarity.

## 6. Similarity Classification

The program classifies the Word Jaccard Similarity result using these thresholds:

| Similarity | Classification |
|---|---|
| Below 20% | Low similarity |
| 20%–50% | Moderate similarity |
| Above 50% | High similarity |

These categories describe textual similarity and do not independently prove plagiarism.

## 7. Testing

The project includes 10 test cases covering normal and edge scenarios.

| Test | Description |
|---|---|
| 01 | Identical documents |
| 02 | Completely different documents |
| 03 | Partial text overlap |
| 04 | First document is empty |
| 05 | Both documents are empty |
| 06 | Same words in different order |
| 07 | Uppercase letters and punctuation |
| 08 | Extra spaces |
| 09 | Stop words |
| 10 | Short texts with fewer than three words |

The test cases are stored in separate folders with input and expected output files.

The test scenarios were manually executed and their results were checked against the expected results.

## 8. How to Run the Project

**Requirements:**

- Java Development Kit (JDK 11 or later).
- IntelliJ IDEA or another Java IDE.

**Steps:**

1. Open the project in IntelliJ IDEA.
2. Open the `text_files` folder.
3. Put the first document into `text1.txt`.
4. Put the second document into `text2.txt`.
5. Open `Main.java`.
6. Run the `main()` method.
7. View the generated similarity report in the console.

## 9. Sample Output

```text
========== PLAGIARISM REPORT ==========

FIRST DOCUMENT
File: text_files/text1.txt
Words: 3

SECOND DOCUMENT
File: text_files/text2.txt
Words: 3

OVERLAPPING SENTENCES:

COMMON 3-WORD PHRASES:
No common phrases found.

COMMON KEYWORDS:
Keyword              Document 1      Document 2
is                   1               1
java                 1               1

SIMILARITY RESULTS:
Word similarity: 50.0%
N-gram similarity: 0.0%
Overlapping sentences: 0

CONCLUSION:
Moderate similarity.

=======================================
```

## 10. Challenges and Improvements

### Challenges

- Handling empty documents without errors.
- Comparing texts with different capitalization and punctuation.
- Detecting common phrases using N-grams.
- Handling short texts that cannot form 3-word N-grams.
- Avoiding incorrect results caused by extra whitespace.

### Possible Future Improvements

- Add a graphical user interface.
- Support PDF and DOCX documents.
- Add configurable stop-word lists.
- Improve phrase extraction and matching.
- Export reports to PDF or TXT.
- Add additional similarity algorithms such as Cosine Similarity.

## 11. Project Screenshots

### Project Structure

![Project Structure](Screenshots/project-structure.png)

### Main.java - Main Code

![Main.java Start](Screenshots/main-code.png)

![Main.java Processing](Screenshots/main1-code.png)

![Main.java Similarity Report](Screenshots/main2-code.png)

![Main.java Final Results](Screenshots/main3-code.png)

### Console Output

![Console Output](Screenshots/console-output.png)

## 12. GitHub Repository

**Repository:** [Add GitHub repository link here]

---

**Project:** Plagiarism & Text Similarity Checker  
**Language:** Java  
**Course:** Programming Language - Java





