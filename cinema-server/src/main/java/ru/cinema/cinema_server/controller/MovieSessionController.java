package ru.cinema.cinema_server.controller;

import org.springframework.web.bind.annotation.*;
import ru.cinema.cinema_server.model.MovieSession;
import ru.cinema.cinema_server.repository.MovieSessionRepository;

import java.util.List;

@RestController
@RequestMapping("/sessions")
@CrossOrigin
public class MovieSessionController {

    private final MovieSessionRepository movieSessionRepository;

    public MovieSessionController(MovieSessionRepository movieSessionRepository) {
        this.movieSessionRepository = movieSessionRepository;
    }

    @GetMapping(produces = "application/json; charset=UTF-8")
    public List<MovieSession> getAll() {
        return movieSessionRepository.findAll();
    }

    @PostMapping
    public MovieSession create(@RequestBody MovieSession session) {
        return movieSessionRepository.save(session);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        movieSessionRepository.deleteById(id);
    }
}
