package ru.cinema.cinemaclient;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class ApiClient {

    private static final String BASE_URL = "http://localhost:8080";

    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;

    public ApiClient() {
        this.httpClient = HttpClient.newHttpClient();
        this.objectMapper = new ObjectMapper();
    }

    // -------------------------------
    //  Авторизация
    // -------------------------------
    public LoginResult login(String username, String password) throws Exception {

        String jsonBody = String.format(
                "{\"username\":\"%s\", \"password\":\"%s\"}",
                username, password
        );

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/auth/login"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();

        HttpResponse<String> response =
                httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200) {
            return objectMapper.readValue(response.body(), LoginResult.class);
        } else {
            throw new RuntimeException("Ошибка авторизации: " + response.body());
        }
    }

    // -------------------------------
    //  Фильмы
    // -------------------------------
    public List<FilmDto> getFilms() throws Exception {

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/films"))
                .GET()
                .build();

        HttpResponse<String> response =
                httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200) {
            return objectMapper.readValue(
                    response.body(),
                    new TypeReference<List<FilmDto>>() {}
            );
        } else {
            throw new RuntimeException("Ошибка получения фильмов: " + response.body());
        }
    }

    // -------------------------------
    //  Залы
    // -------------------------------
    public List<HallDto> getHalls() throws Exception {

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/halls"))
                .GET()
                .build();

        HttpResponse<String> response =
                httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200) {
            return objectMapper.readValue(
                    response.body(),
                    new TypeReference<List<HallDto>>() {}
            );
        } else {
            throw new RuntimeException("Ошибка получения залов: " + response.body());
        }
    }

    // -------------------------------
    //  Сеансы
    // -------------------------------
    public List<SessionDto> getSessions() throws Exception {

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/sessions"))
                .GET()
                .build();

        HttpResponse<String> response =
                httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200) {
            return objectMapper.readValue(
                    response.body(),
                    new TypeReference<List<SessionDto>>() {}
            );
        } else {
            throw new RuntimeException("Ошибка получения сеансов: " + response.body());
        }
    }

    // -------------------------------
    //  Билеты
    // -------------------------------
    public List<TicketDto> getTickets() throws Exception {

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/tickets"))
                .GET()
                .build();

        HttpResponse<String> response =
                httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200) {
            return objectMapper.readValue(
                    response.body(),
                    new TypeReference<List<TicketDto>>() {}
            );
        } else {
            throw new RuntimeException("Ошибка получения билетов: " + response.body());
        }
    }

    // -------------------------------
    //  Продажа билета
    // -------------------------------
    public TicketDto createTicket(long sessionId, String seatNumber) throws Exception {

        String encodedSeat = URLEncoder.encode(seatNumber, StandardCharsets.UTF_8);
        String url = BASE_URL + "/tickets/" + sessionId + "?seatNumber=" + encodedSeat;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .POST(HttpRequest.BodyPublishers.noBody())
                .build();

        HttpResponse<String> response =
                httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200 || response.statusCode() == 201) {
            return objectMapper.readValue(response.body(), TicketDto.class);
        } else {
            throw new RuntimeException("Ошибка создания билета: " + response.body());
        }
    }
}
