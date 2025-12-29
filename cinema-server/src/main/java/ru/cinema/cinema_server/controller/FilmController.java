package ru.cinema.cinema_server.controller;

import org.springframework.web.bind.annotation.*;
import ru.cinema.cinema_server.model.Film;
import ru.cinema.cinema_server.repository.FilmRepository;

import java.util.List;

@RestController
@RequestMapping("/films")
@CrossOrigin
public class FilmController {

    private final FilmRepository filmRepository;

    public FilmController(FilmRepository filmRepository) {
        this.filmRepository = filmRepository;
    }

    @GetMapping(produces = "application/json; charset=UTF-8")
    public List<Film> getAll() {
        return filmRepository.findAll();
    }

    @PostMapping
    public Film create(@RequestBody Film film) {
        return filmRepository.save(film);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        filmRepository.deleteById(id);
    }
}



