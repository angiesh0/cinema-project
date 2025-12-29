package ru.cinema.cinema_server.controller;

import org.springframework.web.bind.annotation.*;
import ru.cinema.cinema_server.model.Hall;
import ru.cinema.cinema_server.repository.HallRepository;

import java.util.List;

@RestController
@RequestMapping("/halls")
@CrossOrigin
public class HallController {

    private final HallRepository hallRepository;

    public HallController(HallRepository hallRepository) {
        this.hallRepository = hallRepository;
    }

    @GetMapping(produces = "application/json; charset=UTF-8")
    public List<Hall> getAll() {
        return hallRepository.findAll();
    }

    @PostMapping
    public Hall create(@RequestBody Hall hall) {
        return hallRepository.save(hall);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        hallRepository.deleteById(id);
    }
}
