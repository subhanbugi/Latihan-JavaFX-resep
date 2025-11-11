package com.mycompany.latihanjavafx.model;

import java.time.LocalDate;

public class Recipe {
    private LocalDate date;
    private String name;
    private int calories;
    private String category;

    public Recipe(LocalDate date, String name, int calories, String category) {
        this.date = date;
        this.name = name;
        this.calories = calories;
        this.category = category;
    }

    // Getter dan Setter
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getCalories() { return calories; }
    public void setCalories(int calories) { this.calories = calories; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
}
