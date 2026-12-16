package utils;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.time.Instant;
import java.util.Optional;
import java.util.stream.Stream;

public final class FileUtils {

    private FileUtils() {
    }

    public static String resourceAbsolutePath(String resource) {
        try {
            var url = FileUtils.class.getClassLoader().getResource(resource);
            if (url == null) {
                throw new IllegalArgumentException("Resource not found: " + resource);
            }
            return Paths.get(url.toURI()).toAbsolutePath().toString();
        } catch (URISyntaxException e) {
            throw new IllegalArgumentException("Bad resource path: " + resource, e);
        }
    }

    public static Optional<Path> waitForDownload(Path dir, String prefix, Duration timeout) {
        Instant end = Instant.now().plus(timeout);
        while (Instant.now().isBefore(end)) {
            try (Stream<Path> files = Files.list(dir)) {
                Optional<Path> found = files
                        .filter(Files::isRegularFile)
                        .filter(p -> p.getFileName().toString().toLowerCase().startsWith(prefix.toLowerCase()))
                        .filter(p -> !p.getFileName().toString().endsWith(".part"))
                        .filter(p -> !p.getFileName().toString().endsWith(".crdownload"))
                        .filter(p -> p.toFile().length() > 0)
                        .findFirst();
                if (found.isPresent()) {
                    return found;
                }
            } catch (IOException ignored) {

            }
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        return Optional.empty();
    }
}
