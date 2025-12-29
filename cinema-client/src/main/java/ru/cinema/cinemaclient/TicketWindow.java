package ru.cinema.cinemaclient;

import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.util.List;
import java.util.Optional;

public class TicketWindow {

    private final ApiClient apiClient;
    private final LoginResult currentUser;

    public TicketWindow(ApiClient apiClient, LoginResult currentUser) {
        this.apiClient = apiClient;
        this.currentUser = currentUser;
    }

    public void show(Stage stage) throws Exception {
        boolean isAdmin = "admin".equalsIgnoreCase(currentUser.getUsername());

        stage.setTitle("Билеты " + (isAdmin ? "(режим администратора)" : "(только просмотр)"));

        TableView<TicketDto> table = new TableView<>();
        ObservableList<TicketDto> data = FXCollections.observableArrayList();

        // ID
        TableColumn<TicketDto, Number> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(cell ->
                new SimpleLongProperty(cell.getValue().getId())
        );

        // Фильм
        TableColumn<TicketDto, String> filmCol = new TableColumn<>("Фильм");
        filmCol.setCellValueFactory(cell ->
                new SimpleStringProperty(
                        cell.getValue().getSession() != null &&
                                cell.getValue().getSession().getFilm() != null
                                ? cell.getValue().getSession().getFilm().getTitle()
                                : ""
                )
        );

        // Зал
        TableColumn<TicketDto, String> hallCol = new TableColumn<>("Зал");
        hallCol.setCellValueFactory(cell ->
                new SimpleStringProperty(
                        cell.getValue().getSession() != null &&
                                cell.getValue().getSession().getHall() != null
                                ? cell.getValue().getSession().getHall().getName()
                                : ""
                )
        );

        // Место
        TableColumn<TicketDto, String> seatCol = new TableColumn<>("Место");
        seatCol.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getSeatNumber())
        );

        // Время покупки
        TableColumn<TicketDto, String> timeCol = new TableColumn<>("Время покупки");
        timeCol.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getPurchaseTime())
        );

        table.getColumns().addAll(idCol, filmCol, hallCol, seatCol, timeCol);

        List<TicketDto> tickets = apiClient.getTickets();
        data.setAll(tickets);
        table.setItems(data);

        // Кнопка "Главное меню"
        Button backButton = new Button("Главное меню");
        backButton.setOnAction(e -> {
            try {
                new MainWindow(apiClient, currentUser).show(stage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        HBox topPanel;

        if (isAdmin) {
            // Кнопка "Продать билет" только для admin
            Button sellButton = new Button("Продать билет");
            sellButton.setOnAction(e -> {
                try {
                    handleSellTicket(data);
                } catch (Exception ex) {
                    showError("Ошибка при продаже билета: " + ex.getMessage());
                    ex.printStackTrace();
                }
            });
            topPanel = new HBox(10, backButton, sellButton);
        } else {
            Label info = new Label("Режим пользователя: продажа билетов недоступна");
            topPanel = new HBox(10, backButton, info);
        }

        topPanel.setPadding(new Insets(10));

        BorderPane root = new BorderPane();
        root.setTop(topPanel);
        root.setCenter(table);

        Scene scene = new Scene(root, 1000, 500);
        stage.setScene(scene);
        stage.show();
    }

    private void handleSellTicket(ObservableList<TicketDto> data) throws Exception {
        // Ввод ID сеанса
        TextInputDialog sessionDialog = new TextInputDialog();
        sessionDialog.setTitle("Продажа билета");
        sessionDialog.setHeaderText("Введите ID сеанса");
        sessionDialog.setContentText("ID сеанса:");

        Optional<String> sessionResult = sessionDialog.showAndWait();
        if (sessionResult.isEmpty()) {
            return;
        }

        long sessionId;
        try {
            sessionId = Long.parseLong(sessionResult.get().trim());
        } catch (NumberFormatException ex) {
            showError("Некорректный ID сеанса");
            return;
        }

        // Ввод места
        TextInputDialog seatDialog = new TextInputDialog();
        seatDialog.setTitle("Продажа билета");
        seatDialog.setHeaderText("Введите место (например, A3)");
        seatDialog.setContentText("Место:");

        Optional<String> seatResult = seatDialog.showAndWait();
        if (seatResult.isEmpty()) {
            return;
        }

        String seat = seatResult.get().trim();
        if (seat.isEmpty()) {
            showError("Место не может быть пустым");
            return;
        }

        // Создание билета через API
        TicketDto newTicket = apiClient.createTicket(sessionId, seat);
        data.add(newTicket);
        showInfo("Билет успешно продан. ID: " + newTicket.getId());
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Ошибка");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showInfo(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Информация");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
