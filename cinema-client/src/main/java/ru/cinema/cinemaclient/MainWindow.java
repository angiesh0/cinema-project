package ru.cinema.cinemaclient;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class MainWindow {

    private final ApiClient apiClient;
    private final LoginResult currentUser;

    public MainWindow(ApiClient apiClient, LoginResult currentUser) {
        this.apiClient = apiClient;
        this.currentUser = currentUser;
    }

    public void show(Stage stage) throws Exception {
        boolean isAdmin = "admin".equalsIgnoreCase(currentUser.getUsername());

        stage.setTitle("Кинотеатр — Фильмы (пользователь: "
                + currentUser.getUsername() + (isAdmin ? " [ADMIN]" : " [USER]") + ")");

        // ---------------------------
        // Таблица фильмов
        // ---------------------------
        TableView<FilmDto> table = new TableView<>();
        ObservableList<FilmDto> data = FXCollections.observableArrayList();

        TableColumn<FilmDto, Long> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<FilmDto, String> titleCol = new TableColumn<>("Название");
        titleCol.setCellValueFactory(new PropertyValueFactory<>("title"));

        TableColumn<FilmDto, String> genreCol = new TableColumn<>("Жанр");
        genreCol.setCellValueFactory(new PropertyValueFactory<>("genre"));

        TableColumn<FilmDto, Integer> durationCol = new TableColumn<>("Длительность");
        durationCol.setCellValueFactory(new PropertyValueFactory<>("durationMinutes"));

        TableColumn<FilmDto, Integer> ageCol = new TableColumn<>("Возраст");
        ageCol.setCellValueFactory(new PropertyValueFactory<>("ageRating"));

        table.getColumns().addAll(idCol, titleCol, genreCol, durationCol, ageCol);

        // исходные данные
        List<FilmDto> films = apiClient.getFilms();
        List<FilmDto> allFilms = new ArrayList<>(films);
        data.setAll(allFilms);
        table.setItems(data);

        // ---------------------------
        // Кнопки навигации
        // ---------------------------
        Button filmsButton = new Button("Фильмы");
        filmsButton.setOnAction(e -> {
            try {
                new MainWindow(apiClient, currentUser).show(stage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        Button hallsButton = new Button("Залы");
        hallsButton.setOnAction(e -> {
            try {
                new HallWindow(apiClient, currentUser).show(stage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        Button sessionsButton = new Button("Сеансы");
        sessionsButton.setOnAction(e -> {
            try {
                new SessionWindow(apiClient, currentUser).show(stage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        Button ticketsButton = new Button("Билеты");
        ticketsButton.setOnAction(e -> {
            try {
                new TicketWindow(apiClient, currentUser).show(stage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // обычному пользователю раздел "Билеты" недоступен
        if (!isAdmin) {
            ticketsButton.setDisable(true);
        }

        Button statsButton = new Button("Статистика");
        statsButton.setOnAction(e -> {
            try {
                new StatisticsWindow(apiClient, currentUser).show(stage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        Button aboutButton = new Button("Об авторе");
        aboutButton.setOnAction(e -> {
            AboutWindow aw = new AboutWindow();
            aw.show(stage);
        });

        HBox topMenu = new HBox(10, filmsButton, hallsButton, sessionsButton, ticketsButton, statsButton, aboutButton);
        topMenu.setPadding(new Insets(10));

        // ---------------------------
        // Поиск по названию фильма
        // ---------------------------
        Label searchLabel = new Label("Поиск по названию:");
        TextField searchField = new TextField();
        searchField.setPromptText("Введите часть названия...");

        searchField.textProperty().addListener((obs, oldText, newText) -> {
            String query = newText == null ? "" : newText.trim().toLowerCase();
            if (query.isEmpty()) {
                data.setAll(allFilms);
            } else {
                List<FilmDto> filtered = new ArrayList<>();
                for (FilmDto f : allFilms) {
                    if (f.getTitle() != null &&
                            f.getTitle().toLowerCase().contains(query)) {
                        filtered.add(f);
                    }
                }
                data.setAll(filtered);
            }
        });

        HBox searchBox = new HBox(10, searchLabel, searchField);
        searchBox.setPadding(new Insets(0, 10, 10, 10));

        VBox topContainer = new VBox(topMenu, searchBox);

        // ---------------------------
        // Размещение
        // ---------------------------
        BorderPane root = new BorderPane();
        root.setTop(topContainer);
        root.setCenter(table);

        Scene scene = new Scene(root, 950, 500);
        stage.setScene(scene);
        stage.show();
    }
}
