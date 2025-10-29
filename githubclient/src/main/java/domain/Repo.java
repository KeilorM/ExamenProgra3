/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

/**
 *
 * @author munoz
 */

import com.fasterxml.jackson.annotation.JsonProperty;

public class Repo {
    private String name;
    private String description;
    private String language;
    @JsonProperty("stargazers_count") private int stars;
    private int forks;
    @JsonProperty("updated_at") private String updatedAt;

    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getLanguage() { return language; }
    public int getStars() { return stars; }
    public int getForks() { return forks; }
    public String getUpdatedAt() { return updatedAt; }

    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }
    public void setLanguage(String language) { this.language = language; }
    public void setStars(int stars) { this.stars = stars; }
    public void setForks(int forks) { this.forks = forks; }
    public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }
}
