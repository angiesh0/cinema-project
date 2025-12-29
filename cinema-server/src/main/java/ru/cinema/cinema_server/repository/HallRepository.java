package ru.cinema.cinema_server.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.cinema.cinema_server.model.Hall;

public interface HallRepository extends JpaRepository<Hall, Long> {
}
