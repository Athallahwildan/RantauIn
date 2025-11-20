package com.mycompany.kostapp.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Button loginButton;
    @FXML private ImageView logo;

    @FXML
    public void initialize() {
        try {
            Image img = new Image(getClass().getResourceAsStream("/com/mycompany/kostapp/assets/logo_kost.png"));
            logo.setImage(img);
        } catch (Exception e) {
        }
    }

    @FXML
    private void handleLogin(ActionEvent event) {
        String u = usernameField.getText().trim();
        String p = passwordField.getText();

        if (u.isEmpty() || p.isEmpty()) {
            showAlert("Isi username & password");
            return;
        }

        // contoh cek sederhana (ganti dengan DB autentikasi)
        if (u.equals("admin") && p.equals("admin")) {
            System.out.println("Login sukses");
        } else {
            showAlert("Username atau password salah.");
        }
    }

    @FXML
    private void handleExit(ActionEvent event) {
        Stage s = (Stage) ((Button) event.getSource()).getScene().getWindow();
        s.close();
    }

    private void showAlert(String message) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(message);
        a.showAndWait();
    }
}
