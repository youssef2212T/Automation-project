package utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import framework.config.ConfigReader;
import models.User;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public final class UserApiClient {

    private static final HttpClient CLIENT = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(15))
            .build();
    private static final ObjectMapper MAPPER = new ObjectMapper();

    private UserApiClient() {
    }

    public static boolean createAccount(User u) {
        Map<String, String> form = new LinkedHashMap<>();
        form.put("name", u.name());
        form.put("email", u.email());
        form.put("password", u.password());
        form.put("title", u.title());
        form.put("birth_date", u.birthDay());
        form.put("birth_month", u.birthMonth());
        form.put("birth_year", u.birthYear());
        form.put("firstname", u.firstName());
        form.put("lastname", u.lastName());
        form.put("company", u.company());
        form.put("address1", u.address1());
        form.put("address2", u.address2());
        form.put("country", u.country());
        form.put("zipcode", u.zipcode());
        form.put("state", u.state());
        form.put("city", u.city());
        form.put("mobile_number", u.mobileNumber());
        return send("POST", "/api/createAccount", form, 201);
    }

    public static boolean verifyLogin(User u) {
        return send("POST", "/api/verifyLogin", credentials(u), 200);
    }

    public static boolean deleteAccount(User u) {
        return send("DELETE", "/api/deleteAccount", credentials(u), 200);
    }

    private static Map<String, String> credentials(User u) {
        Map<String, String> form = new LinkedHashMap<>();
        form.put("email", u.email());
        form.put("password", u.password());
        return form;
    }

    private static boolean send(String method, String path, Map<String, String> form, int expectedCode) {
        try {
            String body = form.entrySet().stream()
                    .map(e -> URLEncoder.encode(e.getKey(), StandardCharsets.UTF_8) + "="
                            + URLEncoder.encode(e.getValue(), StandardCharsets.UTF_8))
                    .collect(Collectors.joining("&"));

            HttpRequest request = HttpRequest.newBuilder(URI.create(ConfigReader.baseUrl() + path))
                    .timeout(Duration.ofSeconds(20))
                    .header("Content-Type", "application/x-www-form-urlencoded")
                    .header("User-Agent", "Mozilla/5.0 (AutomationExercise test suite)")
                    .method(method, HttpRequest.BodyPublishers.ofString(body))
                    .build();

            HttpResponse<String> response = CLIENT.send(request, HttpResponse.BodyHandlers.ofString());
            JsonNode json = MAPPER.readTree(response.body());
            return json.path("responseCode").asInt(-1) == expectedCode;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        } catch (Exception e) {
            return false;
        }
    }
}
