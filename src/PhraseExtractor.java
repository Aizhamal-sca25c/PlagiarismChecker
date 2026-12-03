
public class PhraseExtractor {

    // Extract sentences from text
    public static String[] extractSentences(String text) {

        if (text == null || text.trim().isEmpty()) {
            return new String[0];
        }

        String[] sentences = text.split("[.!?]+");

        return sentences;
    }
}
