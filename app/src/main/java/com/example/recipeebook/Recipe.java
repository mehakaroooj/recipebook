package com.example.recipeebook;

public class Recipe {
    public int id;
    public String title;
    public String category;
    public String time;
    public String description;
    public boolean favorite;

    public Recipe(int id, String title, String category, String time,
                  String description, boolean favorite) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.time = time;
        this.description = description;
        this.favorite = favorite;
    }
}