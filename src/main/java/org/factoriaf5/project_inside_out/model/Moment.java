package org.factoriaf5.project_inside_out.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Moment {

    private int id;
    private String title;
    private String description;
    private Emotion emotion;
    private LocalDate momentDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;


public Moment(String title, String description, Emotion emotion, LocalDate momentDate) {
    this.title = title;
    this.description = description;
    this.emotion = emotion;
    this.momentDate = momentDate;
    this.createdAt = LocalDateTime.now();
    this.updatedAt = LocalDateTime.now();
}
public int getId() {
    return id;
}

public void setId(int id) {
    this.id = id;
}
public String getTitle() {
    return title;
}

public String getDescription() {
    return description;
}

public Emotion getEmotion() {
    return emotion;
}

public LocalDate getMomentDate() {
    return momentDate;
}

public LocalDateTime getCreatedAt() {
    return createdAt;
}

public LocalDateTime getUpdatedAt() {
    return updatedAt;
}
@Override
public String toString() {
    return id
            + ". Ocurrió el: " + momentDate
            + ". Título: " + title
            + ". Descripción: " + description
            + ". Emoción: " + emotion;
}
public void update(String title, String description, Emotion emotion, LocalDate momentDate) {
    this.title = title;
    this.description = description;
    this.emotion = emotion;
    this.momentDate = momentDate;
    this.updatedAt = LocalDateTime.now();
}
}