/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

/**
 *
 * @author munoz
 */

import java.util.*;
import java.util.stream.Collectors;

public class LanguageStats {

    /** Fila: Lenguaje, Conteo, Porcentaje (0..100). */
    public record LanguageStat(String language, long count, double percent) {}

    /** Mapa Lenguaje -> Conteo (ignora null). */
    public static Map<String, Long> countMap(List<Repo> repos) {
        if (repos == null || repos.isEmpty()) return Map.of();
        return repos.stream()
                .map(Repo::getLanguage)
                .filter(Objects::nonNull)
                .collect(Collectors.groupingBy(lang -> lang, Collectors.counting()));
    }

    /** Lista ordenada por conteo desc, con porcentaje (0..100). */
    public static List<LanguageStat> fromRepos(List<Repo> repos) {
        Map<String, Long> counts = countMap(repos);
        long total = counts.values().stream().mapToLong(Long::longValue).sum();
        if (total == 0) return List.of();

        return counts.entrySet().stream()
                .map(e -> new LanguageStat(
                        e.getKey(),
                        e.getValue(),
                        (e.getValue() * 100.0) / total
                ))
                .sorted(Comparator.comparingLong(LanguageStat::count).reversed())
                .collect(Collectors.toList());
    }
}

