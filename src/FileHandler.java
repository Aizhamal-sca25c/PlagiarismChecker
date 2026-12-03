
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileHandler {

    // 1. Read text from a file
    public static String readFile(String filePath) {

        try {
            return Files.readString(
                    Path.of(filePath),
                    StandardCharsets.UTF_8
            );

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Error reading file: " + filePath, e
            );
        }
    }
}
