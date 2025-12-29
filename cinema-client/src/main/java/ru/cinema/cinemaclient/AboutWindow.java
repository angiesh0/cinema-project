package ru.cinema.cinemaclient;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class AboutWindow {

    public void show(Stage owner) {
        Stage stage = new Stage();
        stage.setTitle("Об авторе");
        stage.initOwner(owner);
        stage.initModality(Modality.WINDOW_MODAL);

        Label fio = new Label("Автор: Шевченко Ангелина Александровна");
        Label group = new Label("Группа: ДПИ23-1");
        Label uni = new Label("Учебное заведение: Финансовый Университет при Правительстве РФ");
        Label contact = new Label("Контакты: 233268@edu.fa.ru"); // можно поставить тире или свой контакт
        Label tech = new Label("Используемые технологии: Java, JavaFX, Spring Boot, PostgreSQL");
        Label dates = new Label("Сроки разработки: декабрь 2025");


        Button closeBtn = new Button("Закрыть");
        closeBtn.setOnAction(e -> stage.close());

        VBox root = new VBox(10, fio, group, uni, contact, tech, dates, closeBtn);
        root.setPadding(new Insets(15));

        Scene scene = new Scene(root, 400, 250);
        stage.setScene(scene);
        stage.showAndWait();
    }
}
