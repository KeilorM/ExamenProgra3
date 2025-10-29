/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

/**
 *
 * @author munoz
 */
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import domain.Repo;
import domain.User;
import util.RateLimitInfo;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.*;
import java.util.stream.Collectors;

public class GitHubApi {

    public static class ApiException extends RuntimeException {
        public final int status;
        public final Map<String, List<String>> headers;
        public ApiException(String message, int status, Map<String, List<String>> headers) {
            super(message); this.status = status; this.headers = headers;
        }
    }

    private static final String API = "https://api.github.com";
    private final ObjectMapper mapper = new ObjectMapper()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    private HttpRequest.Builder base(String url) {
        HttpRequest.Builder b = HttpRequest.newBuilder(URI.create(url))
                .timeout(Duration.ofSeconds(20))
                .header("Accept", "application/vnd.github+json")
                .header("User-Agent", "java-github-client");
        String token = System.getenv("GITHUB_TOKEN");
        if (token != null && !token.isBlank()) {
            b.header("Authorization", "Bearer " + token);
        }
        return b;
    }

    public User getUser(String username) {
        String url = API + "/users/" + username;
        try {
            HttpResponse<String> res = HttpClientFactory.get().send(
                    base(url).GET().build(), HttpResponse.BodyHandlers.ofString());
            int s = res.statusCode();
            if (s == 200) return mapper.readValue(res.body(), User.class);
            if (s == 404) throw new ApiException("Usuario no encontrado (404)", s, res.headers().map());
            if (s == 403) {
                RateLimitInfo info = RateLimitInfo.fromHeaders(res.headers().map());
                throw new ApiException("Límite de peticiones (403). " + info, s, res.headers().map());
            }
            throw new ApiException("HTTP " + s, s, res.headers().map());
        } catch (IOException | InterruptedException e) {
            if (e instanceof InterruptedException) Thread.currentThread().interrupt();
            throw new RuntimeException("Error de red/IO: " + e.getMessage(), e);
        }
    }

    public List<Repo> getRepos(String username) {
        String url = API + "/users/" + username + "/repos?per_page=100&sort=updated";
        try {
            HttpResponse<String> res = HttpClientFactory.get().send(
                    base(url).GET().build(), HttpResponse.BodyHandlers.ofString());
            int s = res.statusCode();
            if (s == 200) return mapper.readValue(res.body(), new TypeReference<>() {});
            if (s == 404) throw new ApiException("Repos no encontrados (404)", s, res.headers().map());
            if (s == 403) {
                RateLimitInfo info = RateLimitInfo.fromHeaders(res.headers().map());
                throw new ApiException("Límite de peticiones (403). " + info, s, res.headers().map());
            }
            throw new ApiException("HTTP " + s, s, res.headers().map());
        } catch (IOException | InterruptedException e) {
            if (e instanceof InterruptedException) Thread.currentThread().interrupt();
            throw new RuntimeException("Error de red/IO: " + e.getMessage(), e);
        }
    }

    /** Lenguaje -> conteo de repos (ignora null). */
    public Map<String, Long> languageSummary(List<Repo> repos) {
        return repos.stream()
                .map(Repo::getLanguage)
                .filter(Objects::nonNull)
                .collect(Collectors.groupingBy(x -> x, Collectors.counting()));
    }
}

