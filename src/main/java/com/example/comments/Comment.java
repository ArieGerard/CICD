package com.example.comments;

import java.time.LocalDateTime;

public class Comment {
    private final long id;
    private final String author;
    private final String text;
    private final LocalDateTime submittedAt;

    public Comment(long id, String author, String text, LocalDateTime submittedAt) {
        this.id = id;
        this.author = author;
        this.text = text;
        this.submittedAt = submittedAt;
    }

    public long getId() { return id; }
    public String getAuthor() { return author; }
    public String getText() { return text; }
    public LocalDateTime getSubmittedAt() { return submittedAt; }
}
