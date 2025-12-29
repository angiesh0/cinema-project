package ru.cinema.cinema_server.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.cinema.cinema_server.model.MovieSession;

public interface MovieSessionRepository extends JpaRepository<MovieSession, Long> {
}
