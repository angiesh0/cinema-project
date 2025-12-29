package ru.cinema.cinemaclient;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.util.List;

public class SessionWindow {

    private final ApiClient apiClient;
    private final LoginResult currentUser;

    public SessionWindow(ApiClient apiClient, LoginResult currentUser) {
        this.apiClient = apiClient;
        this.currentUser = currentUser;
    }

    public void show(Stage stage) throws Exception {
        stage.setTitle("Сеансы");

        TableView<SessionDto> table = new TableView<>();
        ObservableList<SessionDto> data = FXCollections.observableArrayList();

        // ID сеанса
        TableColumn<SessionDto, Number> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(cell ->
                new SimpleLongProperty(cell.getValue().getId())
        );

        // Фильм
        TableColumn<SessionDto, String> filmCol = new TableColumn<>("Фильм");
        filmCol.setCellValueFactory(cell ->
                new SimpleStringProperty(
                        cell.getValue().getFilm() != null
                                ? cell.getValue().getFilm().getTitle()
                                : ""
                )
        );

        // Зал
        TableColumn<SessionDto, String> hallCol = new TableColumn<>("Зал");
        hallCol.setCellValueFactory(cell ->
                new SimpleStringProperty(
                        cell.getValue().getHall() != null
                                ? cell.getValue().getHall().getName()
                                : ""
                )
        );

        // Время начала
        TableColumn<SessionDto, String> timeCol = new TableColumn<>("Время");
        timeCol.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getStartTime())
        );

        // Цена
        TableColumn<SessionDto, Number> priceCol = new TableColumn<>("Цена");
        priceCol.setCellValueFactory(cell ->
                new SimpleIntegerProperty(cell.getValue().getTicketPrice())
        );

        table.getColumns().addAll(idCol, filmCol, hallCol, timeCol, priceCol);

        List<SessionDto> sessions = apiClient.getSessions();
        data.setAll(sessions);
        table.setItems(data);

        Button backButton = new Button("Главное меню");
        backButton.setOnAction(e -> {
            try {
                new MainWindow(apiClient, currentUser).show(stage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        HBox topPanel = new HBox(10, backButton);
        topPanel.setPadding(new Insets(10));

        BorderPane root = new BorderPane();
        root.setTop(topPanel);
        root.setCenter(table);

        Scene scene = new Scene(root, 900, 500);
        stage.setScene(scene);
        stage.show();
    }
}
