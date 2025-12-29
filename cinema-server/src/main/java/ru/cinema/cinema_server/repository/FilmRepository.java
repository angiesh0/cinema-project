package ru.cinema.cinema_server.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.cinema.cinema_server.model.Film;

public interface FilmRepository extends JpaRepository<Film, Long> {
}
