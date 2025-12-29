package ru.cinema.cinema_server.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "sessions")
public class MovieSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Фильм, который показывают на сеансе
    @ManyToOne(optional = false)
    @JoinColumn(name = "film_id")
    private Film film;

    // Зал, в котором идёт сеанс
    @ManyToOne(optional = false)
    @JoinColumn(name = "hall_id")
    private Hall hall;

    // Дата и время начала сеанса
    private LocalDateTime startTime;

    // Стоимость билета на этот сеанс
    private Integer ticketPrice;

    public MovieSession() {
    }

    public Long getId() {
        return id;
    }

    public Film getFilm() {
        return film;
    }

    public Hall getHall() {
        return hall;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public Integer getTicketPrice() {
        return ticketPrice;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setFilm(Film film) {
        this.film = film;
    }

    public void setHall(Hall hall) {
        this.hall = hall;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public void setTicketPrice(Integer ticketPrice) {
        this.ticketPrice = ticketPrice;
    }
}
