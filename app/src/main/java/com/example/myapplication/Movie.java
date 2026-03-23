package com.example.myapplication;

public class Movie {

    private String title;
    private int year;
    private String genre;
    private int posterResId;

    public Movie(String title, int year, String genre, int posterResId) {

        if (title == null || title.equals("")) {
            this.title = "Unknown Title";
        } else {
            this.title = title;
        }

        if (year <= 0) {
            this.year = 0;
        } else {
            this.year = year;
        }

        if (genre == null || genre.equals("")) {
            this.genre = "Unknown Genre";
        } else {
            this.genre = genre;
        }

        if (posterResId == 0) {
            this.posterResId = android.R.drawable.ic_menu_report_image;
        } else {
            this.posterResId = posterResId;
        }
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    public String getGenre() {
        return genre;
    }

    public int getPosterResId() {
        return posterResId;
    }
}