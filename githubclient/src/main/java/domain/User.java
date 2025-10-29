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

public class User {
    private String login;
    @JsonProperty("avatar_url") private String avatarUrl;
    private String name;
    private String bio;
    private String location;
    private String blog;
    private int followers;
    private int following;
    @JsonProperty("created_at") private String createdAt;

    public String getLogin() { return login; }
    public String getAvatarUrl() { return avatarUrl; }
    public String getName() { return name; }
    public String getBio() { return bio; }
    public String getLocation() { return location; }
    public String getBlog() { return blog; }
    public int getFollowers() { return followers; }
    public int getFollowing() { return following; }
    public String getCreatedAt() { return createdAt; }

    public void setLogin(String login) { this.login = login; }
    public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }
    public void setName(String name) { this.name = name; }
    public void setBio(String bio) { this.bio = bio; }
    public void setLocation(String location) { this.location = location; }
    public void setBlog(String blog) { this.blog = blog; }
    public void setFollowers(int followers) { this.followers = followers; }
    public void setFollowing(int following) { this.following = following; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
}
