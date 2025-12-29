package ru.cinema.cinemaclient;

public class FilmDto {

    private Long id;
    private String title;
    private String genre;
    private Integer durationMinutes;
    private Integer ageRating;
    private String description;

    public FilmDto() {
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public Integer getAgeRating() {
        return ageRating;
    }

    public String getDescription() {
        return description;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setDurationMinutes(Integer durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public void setAgeRating(Integer ageRating) {
        this.ageRating = ageRating;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
