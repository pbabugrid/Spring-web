package com.bobocode.mvc.model;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public class Note {
    private UUID id;
    private String title;
    private String text;
    private LocalDateTime createdOn;

    public Note() {
    }

    public Note(String title, String text) {
        this.title = title;
        this.text = text;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public LocalDateTime getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(LocalDateTime createdOn) {
        this.createdOn = createdOn;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Note note = (Note) o;
        return Objects.equals(id, note.id)
                && Objects.equals(title, note.title)
                && Objects.equals(text, note.text)
                && Objects.equals(createdOn, note.createdOn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, text, createdOn);
    }
}
