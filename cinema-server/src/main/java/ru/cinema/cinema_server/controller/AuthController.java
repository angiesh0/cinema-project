package ru.cinema.cinema_server.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.cinema.cinema_server.model.User;
import ru.cinema.cinema_server.repository.UserRepository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;

    public AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        try {
            String username = body.get("username");
            String password = body.get("password");

            if (username == null || password == null) {
                return ResponseEntity
                        .badRequest()
                        .body("Не заполнены логин или пароль");
            }

            // Если user/user — авторизация без проверки БД
            if (username.equals("user") && password.equals("user")) {
                Map<String, Object> response = new HashMap<>();
                response.put("username", "user");
                response.put("role", "USER");
                return ResponseEntity.ok(response);
            }

            // Проверка admin/admin или других пользователей в БД
            Optional<User> optionalUser = userRepository.findByUsername(username);
            if (optionalUser.isEmpty()) {
                return ResponseEntity
                        .status(HttpStatus.UNAUTHORIZED)
                        .body("Пользователь не найден");
            }

            User user = optionalUser.get();

            if (!user.getPassword().equals(password)) {
                return ResponseEntity
                        .status(HttpStatus.UNAUTHORIZED)
                        .body("Неверный пароль");
            }

            Map<String, Object> response = new HashMap<>();
            response.put("username", user.getUsername());
            response.put("role", user.getRole()); // role — обычная строка

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Ошибка на сервере при авторизации");
        }
    }
}