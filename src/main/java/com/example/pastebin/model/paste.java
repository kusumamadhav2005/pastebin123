package com.example.pastebin.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Data
@Document(collection = "pastes")
public class paste {

    @Id
    private String id;

    private String content;

    private Instant createdAt;

    private Instant expiresAt;

    private Integer maxViews;

    private int viewsUsed;

    public paste(String id, String content, Instant createdAt, Instant expiresAt, Integer maxViews, int viewsUsed) {
        this.id = id;
        this.content = content;
        this.createdAt = createdAt;
        this.expiresAt = expiresAt;
        this.maxViews = maxViews;
        this.viewsUsed = viewsUsed;
    }

    public paste() {
    }

    public int getViewsUsed() {
        return viewsUsed;
    }

    public void setViewsUsed(int viewsUsed) {
        this.viewsUsed = viewsUsed;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(Instant expiresAt) {
        this.expiresAt = expiresAt;
    }

    public Integer getMaxViews() {
        return maxViews;
    }

    public void setMaxViews(Integer maxViews) {
        this.maxViews = maxViews;
    }
}
