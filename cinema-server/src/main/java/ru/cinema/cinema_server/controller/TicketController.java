package ru.cinema.cinema_server.controller;

import org.springframework.web.bind.annotation.*;
import ru.cinema.cinema_server.model.MovieSession;
import ru.cinema.cinema_server.model.Ticket;
import ru.cinema.cinema_server.repository.MovieSessionRepository;
import ru.cinema.cinema_server.repository.TicketRepository;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/tickets")
@CrossOrigin
public class TicketController {

    private final TicketRepository ticketRepository;
    private final MovieSessionRepository movieSessionRepository;

    public TicketController(TicketRepository ticketRepository,
                            MovieSessionRepository movieSessionRepository) {
        this.ticketRepository = ticketRepository;
        this.movieSessionRepository = movieSessionRepository;
    }

    // Все билеты
    @GetMapping(produces = "application/json; charset=UTF-8")
    public List<Ticket> getAll() {
        return ticketRepository.findAll();
    }

    // Билеты по конкретному сеансу
    @GetMapping(value = "/by-session/{sessionId}", produces = "application/json; charset=UTF-8")
    public List<Ticket> getBySession(@PathVariable Long sessionId) {
        MovieSession session = movieSessionRepository.findById(sessionId)
                .orElseThrow(() -> new RuntimeException("Сеанс не найден"));
        return ticketRepository.findBySession(session);
    }

    // Создать новый билет на существующий сеанс
    @PostMapping("/{sessionId}")
    public Ticket createTicket(@PathVariable Long sessionId,
                               @RequestParam String seatNumber) {
        MovieSession session = movieSessionRepository.findById(sessionId)
                .orElseThrow(() -> new RuntimeException("Сеанс не найден"));

        Ticket ticket = new Ticket();
        ticket.setSession(session);
        ticket.setSeatNumber(seatNumber);
        ticket.setPurchaseTime(LocalDateTime.now());

        return ticketRepository.save(ticket);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        ticketRepository.deleteById(id);
    }
}
