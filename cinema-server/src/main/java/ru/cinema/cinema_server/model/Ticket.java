package ru.cinema.cinema_server.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tickets")
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Сеанс, на который куплен билет
    @ManyToOne(optional = false)
    @JoinColumn(name = "session_id")
    private MovieSession session;

    // Номер места (можно просто строкой, типа "A5" или "12")
    private String seatNumber;

    // Время покупки билета
    private LocalDateTime purchaseTime;

    public Ticket() {
    }

    public Long getId() {
        return id;
    }

    public MovieSession getSession() {
        return session;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public LocalDateTime getPurchaseTime() {
        return purchaseTime;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setSession(MovieSession session) {
        this.session = session;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public void setPurchaseTime(LocalDateTime purchaseTime) {
        this.purchaseTime = purchaseTime;
    }
}
