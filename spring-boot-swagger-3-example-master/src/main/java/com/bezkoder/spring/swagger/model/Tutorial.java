package com.bezkoder.spring.swagger.model;

import io.swagger.v3.oas.annotations.media.Schema;

public class Tutorial {

    @Schema(accessMode = Schema.AccessMode.READ_ONLY) // id is read-only in Swagger
    private long id = 0;

    private String title;        // Tutorial title
    private String description;  // Tutorial description
    private boolean published;   // Published status

    public Tutorial() {
        // Empty constructor
    }

    // Constructor to create a tutorial with all fields except id
    public Tutorial(String title, String description, boolean published) {
        this.title = title;
        this.description = description;
        this.published = published;
    }

    // Setter and getter for id
    public void setId(long id) {
        this.id = id;
    }

    public long getId() {
        return id;
    }

    // Getter and setter for title
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    // Getter and setter for description
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // Getter and setter for published status
    public boolean isPublished() {
        return published;
    }

    public void setPublished(boolean isPublished) {
        this.published = isPublished;
    }

    @Override
    public String toString() {
        // Return object as string
        return "Tutorial [id=" + id + ", title=" + title + ", desc=" + description + ", published=" + published + "]";
    }

}