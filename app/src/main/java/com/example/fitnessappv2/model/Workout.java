package com.example.fitnessappv2.model;

import java.util.Arrays;
import java.util.List;
public class Workout {
    private static final List<String> VALID_CATEGORIES = Arrays.asList("Strength", "Cardio", "Flexibility", "Yoga", "Calisthenics", "CrossFit");

    private String name;
    private String category;
    private int difficulty;
    private int duration;
    private boolean isCompleted;

    public Workout(String name, String category, int difficulty, int duration, boolean isCompleted) {
        setName(name);
        setCategory(category);
        setDifficulty(difficulty);
        setDuration(duration);
        this.isCompleted = isCompleted;
    }

    public Workout(){
        setName(name);
        setCategory(category);
        setDifficulty(difficulty);
        setDuration(duration);
        this.isCompleted = isCompleted;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().length() < 2 || name.trim().length() > 40) {
            throw new IllegalArgumentException("Workout name must be between 2 and 40 characters and cannot be empty");
        }
        this.name = name.trim();
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        if (category == null || !VALID_CATEGORIES.contains(category)) {
            throw new IllegalArgumentException("Please select a category from the predefined list");
        }
        this.category = category;
    }

    public int getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(int difficulty) {
        if (difficulty < 1 || difficulty > 10) {
            throw new IllegalArgumentException("Please select a difficulty level between 1 and 10");
        }
        this.difficulty = difficulty;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        if (duration < 5 || duration > 120) {
            throw new IllegalArgumentException("Please enter a duration between 5 and 120 minutes");
        }
        this.duration = duration;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean isCompleted) {
        this.isCompleted = isCompleted;
    }

    @Override
    public String toString() {
        return "Workout{" +
                "name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", difficulty=" + difficulty +
                ", duration=" + duration +
                ", isCompleted=" + isCompleted +
                '}';
    }
}
