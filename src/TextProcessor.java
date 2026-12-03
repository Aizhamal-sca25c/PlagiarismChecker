

import java.util.*;

public class TextProcessor {

    // 1. Convert text to lowercase
    public static String toLower(String text) {
        if (text == null) {
            return "";
        }
        return text.toLowerCase(Locale.ROOT);
    }

    // 2. Remove punctuation
    public static String removePunctuation(String text) {
        if (text == null) {
            return "";
        }
        return text.replaceAll("[^\\p{L}\\p{N}\\s]", "");
    }

    // 3. Remove extra spaces
    public static String removeExtraSpaces(String text) {
        if (text == null) {
            return "";
        }
        return text.trim().replaceAll("\\s+", " ");
    }

    // 4. Clean the complete text
    public static String cleanText(String text) {
        text = toLower(text);
        text = removePunctuation(text);
        text = removeExtraSpaces(text);
        return text;
    }

    // 5. Split text into words
    public static String[] tokenize(String text) {
        if (text == null || text.trim().isEmpty()) {
            return new String[0];
        }

        return text.trim().split("\\s+");
    }

    // 6. Create n-grams without crossing sentence boundaries
    public static List<String> createNGrams(String text, int n) {

        List<String> ngrams = new ArrayList<>();

        if (text == null || text.isEmpty() || n <= 0) {
            return ngrams;
        }

        // Split the original text into sentences
        String[] sentences = text.split("[.!?]+");

        // Process each sentence separately
        for (String sentence : sentences) {

            String cleanedSentence = cleanText(sentence);
            String[] words = tokenize(cleanedSentence);

            // Create n-grams inside this sentence
            for (int i = 0; i <= words.length - n; i++) {

                String gram = String.join(" ",
                        Arrays.copyOfRange(words, i, i + n));

                ngrams.add(gram);
            }
        }

        return ngrams;
    }

    // 7. Remove common stop words
    public static String removeStopWords(String text) {

        Set<String> stopWords = new HashSet<>(Arrays.asList(
                "the", "is", "a", "an", "and",
                "or", "in", "on", "of", "to"
        ));

        String cleanedText = cleanText(text);
        String[] words = tokenize(cleanedText);

        List<String> result = new ArrayList<>();

        for (String word : words) {
            if (!stopWords.contains(word)) {
                result.add(word);
            }
        }

        return String.join(" ", result);
    }
}

