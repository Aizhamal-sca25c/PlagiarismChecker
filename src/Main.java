import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        String fileName1 = "text_files/text1.txt";
        String fileName2 = "text_files/text2.txt";

        String file1 = FileHandler.readFile(fileName1);
        String file2 = FileHandler.readFile(fileName2);

        String clean1 = TextProcessor.cleanText(file1);
        String clean2 = TextProcessor.cleanText(file2);

        String[] words1 = TextProcessor.tokenize(clean1);
        String[] words2 = TextProcessor.tokenize(clean2);

        String[] sents1 = PhraseExtractor.extractSentences(file1);
        String[] sents2 = PhraseExtractor.extractSentences(file2);

        // Calculates word similarity
        double similarity =
                SimilarityCalculator.calculatePercentage(clean1, clean2);

        // Calculates N-gram similarity
        double ngramSimilarity =
                SimilarityCalculator.calculateNGramSimilarity(file1, file2);

        // Find common N-grams
        List<String> commonPhrases =
                SimilarityCalculator.findCommonNGrams(file1, file2);

        // Find common keywords and frequencies
        Map<String, int[]> commonKeywords =
                SimilarityCalculator.findCommonKeywords(clean1, clean2);

        // Count overlapping sentences
        int overlappingSentences = 0;

        System.out.println("========== PLAGIARISM REPORT ==========");

        System.out.println("\nFIRST DOCUMENT");
        System.out.println("File: " + fileName1);
        System.out.println("Words: " + words1.length);

        System.out.println("\nSECOND DOCUMENT");
        System.out.println("File: " + fileName2);
        System.out.println("Words: " + words2.length);

        // Display overlapping sentences
        System.out.println("\nOVERLAPPING SENTENCES:");

        for (String sentence1 : sents1) {

            String cleanSentence1 = TextProcessor.cleanText(sentence1);

            if (cleanSentence1.isEmpty()) {
                continue;
            }

            for (String sentence2 : sents2) {

                String cleanSentence2 = TextProcessor.cleanText(sentence2);

                if (!cleanSentence2.isEmpty()
                        && cleanSentence1.equals(cleanSentence2)) {

                    System.out.println("- " + sentence1.trim());
                    overlappingSentences++;
                    break;
                }
            }
        }

        // Display common phrases
        System.out.println("\nCOMMON 3-WORD PHRASES:");

        if (commonPhrases.isEmpty()) {
            System.out.println("No common phrases found.");
        } else {
            for (String phrase : commonPhrases) {
                System.out.println("- " + phrase);
            }
        }

        // Display common keywords and frequencies
        System.out.println("\nCOMMON KEYWORDS:");

        if (commonKeywords.isEmpty()) {
            System.out.println("No common keywords found.");
        } else {

            System.out.printf("%-20s %-15s %-15s%n",
                    "Keyword", "Document 1", "Document 2");

            for (Map.Entry<String, int[]> entry :
                    commonKeywords.entrySet()) {

                System.out.printf("%-20s %-15d %-15d%n",
                        entry.getKey(),
                        entry.getValue()[0],
                        entry.getValue()[1]);
            }
        }

        // Display similarity results
        System.out.println("\nSIMILARITY RESULTS:");
        System.out.println("Word similarity: " + similarity + "%");
        System.out.println("N-gram similarity: " + ngramSimilarity + "%");
        System.out.println("Overlapping sentences: " + overlappingSentences);

        // Generate conclusion
        System.out.println("\nCONCLUSION:");

        if (similarity < 20) {
            System.out.println("Low similarity.");
        } else if (similarity <= 50) {
            System.out.println("Moderate similarity.");
        } else {
            System.out.println("High similarity.");
        }

        System.out.println("\n=======================================");
    }
}




