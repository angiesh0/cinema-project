package ru.cinema.cinemaclient;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.List;

public class StatisticsWindow {

    private final ApiClient apiClient;
    private final LoginResult currentUser;

    public StatisticsWindow(ApiClient apiClient, LoginResult currentUser) {
        this.apiClient = apiClient;
        this.currentUser = currentUser;
    }

    public void show(Stage stage) throws Exception {
        stage.setTitle("Статистика системы");

        int filmsCount;
        int hallsCount;
        int sessionsCount;
        int ticketsCount;

        List<FilmDto> films = apiClient.getFilms();
        List<HallDto> halls = apiClient.getHalls();
        List<SessionDto> sessions = apiClient.getSessions();
        List<TicketDto> tickets = apiClient.getTickets();

        filmsCount = films.size();
        hallsCount = halls.size();
        sessionsCount = sessions.size();
        ticketsCount = tickets.size();

        Label filmsLabel = new Label("Количество фильмов: " + filmsCount);
        Label hallsLabel = new Label("Количество залов: " + hallsCount);
        Label sessionsLabel = new Label("Количество сеансов: " + sessionsCount);
        Label ticketsLabel = new Label("Количество проданных билетов: " + ticketsCount);

        Button backButton = new Button("Главное меню");
        backButton.setOnAction(e -> {
            try {
                new MainWindow(apiClient, currentUser).show(stage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        VBox root = new VBox(10, filmsLabel, hallsLabel, sessionsLabel, ticketsLabel, backButton);
        root.setPadding(new Insets(15));

        Scene scene = new Scene(root, 400, 220);
        stage.setScene(scene);
        stage.show();
    }
}
