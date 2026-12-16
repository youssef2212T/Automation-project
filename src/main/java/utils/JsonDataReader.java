package utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.List;

public final class JsonDataReader {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private JsonDataReader() {
    }

    private static JsonNode load(String resourcePath) {
        try (InputStream in = JsonDataReader.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (in == null) {
                throw new IllegalArgumentException("Test data file not found on classpath: " + resourcePath);
            }
            return MAPPER.readTree(in);
        } catch (IOException e) {
            throw new UncheckedIOException("Could not read " + resourcePath, e);
        }
    }

    public static <T> T get(String resourcePath, String pointer, Class<T> type) {
        JsonNode node = load(resourcePath).at(pointer);
        if (node.isMissingNode()) {
            throw new IllegalArgumentException(pointer + " not found in " + resourcePath);
        }
        try {
            return MAPPER.treeToValue(node, type);
        } catch (IOException e) {
            throw new UncheckedIOException("Could not map " + pointer + " in " + resourcePath, e);
        }
    }

    public static <T> List<T> getList(String resourcePath, String pointer, Class<T> elementType) {
        JsonNode node = load(resourcePath).at(pointer);
        if (node.isMissingNode()) {
            throw new IllegalArgumentException(pointer + " not found in " + resourcePath);
        }
        try {
            return MAPPER.readerFor(MAPPER.getTypeFactory().constructCollectionType(List.class, elementType))
                    .readValue(node);
        } catch (IOException e) {
            throw new UncheckedIOException("Could not map list " + pointer + " in " + resourcePath, e);
        }
    }

    public static String getString(String resourcePath, String pointer) {
        return get(resourcePath, pointer, String.class);
    }
}
