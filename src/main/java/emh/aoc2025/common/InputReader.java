package emh.aoc2025.common;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class InputReader {

    public static List<String> readLines(String fileName) {
        try {
            var url = ClassLoader.getSystemResource(fileName);
            if (url == null) {
                throw new IllegalArgumentException("Resource not found: " + fileName);
            }
            return Files.readAllLines(Path.of(url.toURI()));
        } catch (IOException | URISyntaxException e) {
            throw new RuntimeException("Failed to read input: " + fileName, e);
        }
    }
}
