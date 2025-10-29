/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

/**
 *
 * @author munoz
 */
import java.util.List;
import java.util.Map;

public class RateLimitInfo {
    public final String remaining;
    public final String resetEpoch;

    public RateLimitInfo(String remaining, String resetEpoch) {
        this.remaining = remaining;
        this.resetEpoch = resetEpoch;
    }

    public static RateLimitInfo fromHeaders(Map<String, List<String>> h) {
        String r = h.getOrDefault("X-RateLimit-Remaining", List.of("?")).stream().findFirst().orElse("?");
        String reset = h.getOrDefault("X-RateLimit-Reset", List.of("?")).stream().findFirst().orElse("?");
        return new RateLimitInfo(r, reset);
    }

    @Override public String toString() {
        return "Remaining=" + remaining + ", reset(unix)=" + resetEpoch;
    }
}
