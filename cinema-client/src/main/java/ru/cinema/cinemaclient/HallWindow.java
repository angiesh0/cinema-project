package ru.cinema.cinemaclient;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.util.List;

public class HallWindow {

    private final ApiClient apiClient;
    private final LoginResult currentUser;

    public HallWindow(ApiClient apiClient, LoginResult currentUser) {
        this.apiClient = apiClient;
        this.currentUser = currentUser;
    }

    public void show(Stage stage) throws Exception {
        stage.setTitle("Залы");

        TableView<HallDto> table = new TableView<>();
        ObservableList<HallDto> data = FXCollections.observableArrayList();

        TableColumn<HallDto, Long> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<HallDto, String> nameCol = new TableColumn<>("Название");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<HallDto, Integer> capCol = new TableColumn<>("Вместимость");
        capCol.setCellValueFactory(new PropertyValueFactory<>("capacity"));

        table.getColumns().addAll(idCol, nameCol, capCol);

        List<HallDto> halls = apiClient.getHalls();
        data.setAll(halls);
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

        Scene scene = new Scene(root, 600, 400);
        stage.setScene(scene);
        stage.show();
    }
}
