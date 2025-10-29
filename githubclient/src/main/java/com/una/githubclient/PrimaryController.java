package com.una.githubclient;

import domain.Repo;
import domain.User;
import domain.LanguageStats;                          // <-- NUEVO
import domain.LanguageStats.LanguageStat;            // <-- NUEVO
import service.GitHubApi;
import util.Formatter;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.chart.PieChart;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.Comparator;
import java.util.List;

public class PrimaryController {

    // top
    @FXML private TextField txtUsername;
    @FXML private Button btnBuscar;

    // perfil
    @FXML private ImageView imgAvatar;
    @FXML private Label lblNombre, lblBio, lblFollow, lblLoc, lblBlog, lblCreado;

    // tabla
    @FXML private TableView<Repo> tblRepos;
    @FXML private TableColumn<Repo, String> colName, colDesc, colLang, colUpd;
    @FXML private TableColumn<Repo, Number> colStars, colForks;

    // gráfico
    @FXML private PieChart pieLanguages;

    private final GitHubApi api = new GitHubApi();

    @FXML
    public void initialize() {
        colName.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getName()));
        colDesc.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().getDescription() == null ? "" : d.getValue().getDescription()));
        colLang.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().getLanguage() == null ? "—" : d.getValue().getLanguage()));
        colStars.setCellValueFactory(d -> new SimpleIntegerProperty(d.getValue().getStars()));
        colForks.setCellValueFactory(d -> new SimpleIntegerProperty(d.getValue().getForks()));
        colUpd.setCellValueFactory(d -> new SimpleStringProperty(
                Formatter.isoDate(d.getValue().getUpdatedAt())));
    }

    @FXML
    public void onBuscar(ActionEvent e) {
        String u = txtUsername.getText().trim();
        if (u.isEmpty()) { info("Ingrese un usuario"); return; }

        try {
            User user = api.getUser(u);
            List<Repo> repos = api.getRepos(u);

            // Perfil
            lblNombre.setText("Nombre: " + (user.getName() != null ? user.getName() : user.getLogin()));
            lblBio.setText("Bio: " + (user.getBio() != null ? user.getBio() : "—"));
            lblFollow.setText("Seguidores/Seguidos: " + user.getFollowers() + "/" + user.getFollowing());
            lblLoc.setText("Ubicación: " + (user.getLocation() != null ? user.getLocation() : "—"));
            lblBlog.setText("Blog: " + (user.getBlog() != null ? user.getBlog() : "—"));
            lblCreado.setText("Creado: " + Formatter.isoDate(user.getCreatedAt()));
            if (user.getAvatarUrl() != null) imgAvatar.setImage(new Image(user.getAvatarUrl(), true));
            else imgAvatar.setImage(null);

            // Repos (ordenados por última actualización desc)
            repos.sort(Comparator.comparing(
                    Repo::getUpdatedAt, Comparator.nullsLast(String::compareTo)).reversed());
            tblRepos.getItems().setAll(repos);

            // Lenguajes: porcentajes
            var stats = LanguageStats.fromRepos(repos);
            pieLanguages.getData().clear();

            for (LanguageStat s : stats) {
                // etiqueta con porcentaje redondeado
                String label = s.language() + " (" + String.format("%.0f%%", s.percent()) + ")";
                // Puedes usar porcentaje como valor del sector (o s.count() si prefieres por cantidad de repos)
                pieLanguages.getData().add(new PieChart.Data(label, s.percent()));
            }

        } catch (GitHubApi.ApiException ex) {
            if (ex.status == 404) info("Usuario no encontrado (404)");
            else if (ex.status == 403) info("Límite de peticiones (403). " + ex.getMessage());
            else info("Error HTTP: " + ex.status);
        } catch (RuntimeException ex) {
            info("Error: " + ex.getMessage());
        }
    }

    private void info(String msg) {
        new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK).showAndWait();
    }
}
