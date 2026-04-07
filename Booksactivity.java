package com.example.inkverse;

public class Bookmodel {

    private String title;
    private String author;
    private int image;
    private String description;
    private String genre;  // ⭐ NEW FIELD

    public Bookmodel(String title, String author, int image, String description, String genre) {
        this.title = title;
        this.author = author;
        this.image = image;
        this.description = description;
        this.genre = genre;  // ⭐ SET GENRE
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getImage() { return image; }
    public String getDescription() { return description; }
    public String getGenre() { return genre; } // ⭐ NEW GETTER
}
