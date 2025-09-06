package com.mpt.journal.model;

import java.time.LocalDateTime;

public class CourseModel {
    private int id;
    private String name;
    private String description;
    private int credits;
    private String semester;
    private int year;
    private boolean isDeleted;
    private LocalDateTime deletedAt;

    public CourseModel(int id, String name, String description, int credits, 
                      String semester, int year) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.credits = credits;
        this.semester = semester;
        this.year = year;
        this.isDeleted = false;
        this.deletedAt = null;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public boolean isDeleted() {
        return isDeleted;
    }

    public void setDeleted(boolean deleted) {
        isDeleted = deleted;
        if (deleted) {
            this.deletedAt = LocalDateTime.now();
        } else {
            this.deletedAt = null;
        }
    }

    public LocalDateTime getDeletedAt() {
        return deletedAt;
    }

    public void setDeletedAt(LocalDateTime deletedAt) {
        this.deletedAt = deletedAt;
    }
}
