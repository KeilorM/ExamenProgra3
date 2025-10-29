module com.una.githubclient {
    requires javafx.controls;
    requires javafx.fxml;

    // si ya estás usando HTTP y Jackson:
    requires java.net.http;
    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.core;
    requires com.fasterxml.jackson.annotation;

    // FXML crea instancias por reflexión -> el paquete del controller DEBE estar "opened"
    opens com.una.githubclient to javafx.fxml;

    // Si Jackson deserializa tus POJOs del paquete 'domain'
    opens domain to com.fasterxml.jackson.databind;

    // Exports (opcional según tu uso público)
    exports ui;
    exports com.una.githubclient;
    exports domain;
    exports service;
    exports util;
}

