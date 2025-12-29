module ru.cinema.cinemaclient {
    requires javafx.controls;
    requires javafx.fxml;

    // Jackson
    requires com.fasterxml.jackson.databind;

    // HTTP client
    requires java.net.http;

    // Разрешаем Jackson доступ к классам
    opens ru.cinema.cinemaclient to com.fasterxml.jackson.databind;

    exports ru.cinema.cinemaclient;
}
