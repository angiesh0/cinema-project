package ru.cinema.cinemaclient;

public class SessionDto {

    private long id;
    private FilmDto film;
    private HallDto hall;
    private String startTime;
    private int ticketPrice;

    public SessionDto() {
    }

    public long getId() {
        return id;
    }

    public FilmDto getFilm() {
        return film;
    }

    public HallDto getHall() {
        return hall;
    }

    public String getStartTime() {
        return startTime;
    }

    public int getTicketPrice() {
        return ticketPrice;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setFilm(FilmDto film) {
        this.film = film;
    }

    public void setHall(HallDto hall) {
        this.hall = hall;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public void setTicketPrice(int ticketPrice) {
        this.ticketPrice = ticketPrice;
    }
}
