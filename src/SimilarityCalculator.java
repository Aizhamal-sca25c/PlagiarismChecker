
import java.util.*;

public class SimilarityCalculator {

    // 1. Calculate Jaccard similarity
    public static double calculateJaccard(
            String text1, String text2) {

        Set<String> set1 = new HashSet<>(
                Arrays.asList(TextProcessor.tokenize(text1)));

        Set<String> set2 = new HashSet<>(
                Arrays.asList(TextProcessor.tokenize(text2)));

        Set<String> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);

        Set<String> union = new HashSet<>(set1);
        union.addAll(set2);

        if (union.isEmpty()) {
            return 0.0;
        }

        return (double) intersection.size() / union.size();
    }

    // 2. Calculate similarity percentage
    public static double calculatePercentage(
            String text1, String text2) {

        return calculateJaccard(text1, text2) * 100;
    }

    // 3. Calculate n-gram similarity
    public static double calculateNGramSimilarity(
            String text1, String text2) {

        Set<String> set1 = new HashSet<>(
                TextProcessor.createNGrams(text1, 3));

        Set<String> set2 = new HashSet<>(
                TextProcessor.createNGrams(text2, 3));

        Set<String> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);

        Set<String> union = new HashSet<>(set1);
        union.addAll(set2);

        if (union.isEmpty()) {
            return 0.0;
        }

        return (double) intersection.size() / union.size() * 100;
    }

    // 4. Find common n-grams between two texts
    public static List<String> findCommonNGrams(
            String text1, String text2) {

        Set<String> set1 = new HashSet<>(
                TextProcessor.createNGrams(text1, 3));

        Set<String> set2 = new HashSet<>(
                TextProcessor.createNGrams(text2, 3));

        set1.retainAll(set2);

        List<String> result = new ArrayList<>(set1);
        Collections.sort(result);

        return result;
    }

    // 5. Count word frequencies
    private static Map<String, Integer> countWords(String text) {

        Map<String, Integer> frequencies = new HashMap<>();

        String[] words = TextProcessor.tokenize(
                TextProcessor.cleanText(text));

        for (String word : words) {
            frequencies.put(
                    word,
                    frequencies.getOrDefault(word, 0) + 1
            );
        }

        return frequencies;
    }

    // 6. Find common keywords and their frequencies
    public static Map<String, int[]> findCommonKeywords(
            String text1, String text2) {

        Map<String, Integer> words1 = countWords(text1);
        Map<String, Integer> words2 = countWords(text2);

        Map<String, int[]> commonKeywords = new TreeMap<>();

        for (String word : words1.keySet()) {

            if (words2.containsKey(word)) {

                commonKeywords.put(
                        word,
                        new int[]{
                                words1.get(word),
                                words2.get(word)
                        }
                );
            }
        }

        return commonKeywords;
    }
}

