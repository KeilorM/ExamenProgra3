module com.una.githubclient {
    requires javafx.controls;
    requires javafx.fxml;

    
    requires java.net.http;
    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.core;
    requires com.fasterxml.jackson.annotation;

    
    opens com.una.githubclient to javafx.fxml;

   
    opens domain to com.fasterxml.jackson.databind;

   
    exports ui;
    exports com.una.githubclient;
    exports domain;
    exports service;
    exports util;
}

