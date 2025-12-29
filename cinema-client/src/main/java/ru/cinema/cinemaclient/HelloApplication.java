package ru.cinema.cinemaclient;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    private final ApiClient apiClient = new ApiClient();

    @Override
    public void start(Stage stage) {
        stage.setTitle("Вход в информационную систему кинотеатра");

        Label userLabel = new Label("Логин:");
        TextField usernameField = new TextField();
        usernameField.setPromptText("например, admin");

        Label passLabel = new Label("Пароль:");
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("пароль");

        Button loginButton = new Button("Войти");

        loginButton.setOnAction(e -> {
            String username = usernameField.getText().trim();
            String password = passwordField.getText().trim();

            if (username.isEmpty() || password.isEmpty()) {
                showError("Введите логин и пароль");
                return;
            }

            try {
                LoginResult result = apiClient.login(username, password);
                MainWindow mainWindow = new MainWindow(apiClient, result);
                mainWindow.show(stage);
            } catch (Exception ex) {
                showError("Ошибка авторизации: " + ex.getMessage());
                ex.printStackTrace();
            }
        });

        GridPane root = new GridPane();
        root.setPadding(new Insets(20));
        root.setHgap(10);
        root.setVgap(10);

        root.add(userLabel, 0, 0);
        root.add(usernameField, 1, 0);
        root.add(passLabel, 0, 1);
        root.add(passwordField, 1, 1);
        root.add(loginButton, 1, 2);

        Scene scene = new Scene(root, 400, 200);
        stage.setScene(scene);
        stage.show();
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Ошибка");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch();
    }
}
