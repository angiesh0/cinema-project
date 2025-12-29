package ru.cinema.cinema_server;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import ru.cinema.cinema_server.model.*;
import ru.cinema.cinema_server.repository.*;

import java.time.LocalDateTime;
import java.util.List;

@SpringBootApplication
public class CinemaServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(CinemaServerApplication.class, args);
    }

    @Bean
    public CommandLineRunner initData(FilmRepository filmRepository,
                                      HallRepository hallRepository,
                                      MovieSessionRepository movieSessionRepository,
                                      TicketRepository ticketRepository,
                                      UserRepository userRepository) {
        return args -> {

            // --- Фильмы ---
            if (filmRepository.count() == 0) {
                Film film1 = new Film();
                film1.setTitle("Интерстеллар");
                film1.setGenre("Фантастика");
                film1.setDurationMinutes(169);
                film1.setAgeRating(12);
                film1.setDescription("Космическая драма о путешествии через червоточину.");

                Film film2 = new Film();
                film2.setTitle("Начало");
                film2.setGenre("Триллер");
                film2.setDurationMinutes(148);
                film2.setAgeRating(16);
                film2.setDescription("Фильм о проникновении в сны и краже идей.");

                filmRepository.save(film1);
                filmRepository.save(film2);
            }

            // --- Залы ---
            if (hallRepository.count() == 0) {
                Hall hall1 = new Hall();
                hall1.setName("Зал 1");
                hall1.setCapacity(100);

                Hall hall2 = new Hall();
                hall2.setName("Зал 2");
                hall2.setCapacity(80);

                hallRepository.save(hall1);
                hallRepository.save(hall2);
            }

            // --- Сеансы ---
            if (movieSessionRepository.count() == 0) {
                List<Film> films = filmRepository.findAll();
                List<Hall> halls = hallRepository.findAll();

                if (!films.isEmpty() && !halls.isEmpty()) {
                    MovieSession session1 = new MovieSession();
                    session1.setFilm(films.get(0));
                    session1.setHall(halls.get(0));
                    session1.setStartTime(LocalDateTime.now().plusDays(1).withHour(19).withMinute(0));
                    session1.setTicketPrice(400);

                    MovieSession session2 = new MovieSession();
                    session2.setFilm(films.get(1));
                    session2.setHall(halls.get(1));
                    session2.setStartTime(LocalDateTime.now().plusDays(1).withHour(21).withMinute(0));
                    session2.setTicketPrice(450);

                    movieSessionRepository.save(session1);
                    movieSessionRepository.save(session2);
                }
            }

            // --- Билеты ---
            if (ticketRepository.count() == 0) {
                List<MovieSession> sessions = movieSessionRepository.findAll();
                if (!sessions.isEmpty()) {
                    MovieSession s1 = sessions.get(0);
                    MovieSession s2 = sessions.size() > 1 ? sessions.get(1) : sessions.get(0);

                    Ticket t1 = new Ticket();
                    t1.setSession(s1);
                    t1.setSeatNumber("A1");
                    t1.setPurchaseTime(LocalDateTime.now().minusHours(1));

                    Ticket t2 = new Ticket();
                    t2.setSession(s1);
                    t2.setSeatNumber("A2");
                    t2.setPurchaseTime(LocalDateTime.now().minusMinutes(30));

                    Ticket t3 = new Ticket();
                    t3.setSession(s2);
                    t3.setSeatNumber("B5");
                    t3.setPurchaseTime(LocalDateTime.now().minusMinutes(10));

                    ticketRepository.save(t1);
                    ticketRepository.save(t2);
                    ticketRepository.save(t3);
                }
            }

            // --- Пользователь-админ по умолчанию ---
            if (userRepository.count() == 0) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword("admin"); // норм для курсовой
                admin.setRole("ADMIN");
                userRepository.save(admin);
            }
        };
    }
}
