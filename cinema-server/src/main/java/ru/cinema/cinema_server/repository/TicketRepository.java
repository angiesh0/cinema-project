package ru.cinema.cinema_server.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.cinema.cinema_server.model.Ticket;
import ru.cinema.cinema_server.model.MovieSession;

import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    // Найти все билеты по конкретному сеансу
    List<Ticket> findBySession(MovieSession session);
}
