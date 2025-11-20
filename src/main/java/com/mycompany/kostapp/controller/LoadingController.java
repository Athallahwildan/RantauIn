/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.kostapp.controller;

import com.mycompany.kostapp.App;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;
/**
 *
 * @author zahraaa
 */
public class LoadingController{
    @FXML
    private Rectangle loadingBar;

    public void initialize() {
        startLoadingAnimation();
    }

    private void startLoadingAnimation() {
        javafx.animation.Timeline timeline = new javafx.animation.Timeline(
            new javafx.animation.KeyFrame(
                Duration.seconds(7), // durasi penuh
                new javafx.animation.KeyValue(loadingBar.widthProperty(), 1000) // target width
            )
        );
        
        timeline.setOnFinished(e -> {
            try {
                App.setRoot("login");
            } catch (IOException ex) {
                System.err.println("Gagal memuat halaman login: " + ex.getMessage());
            }
        });

        timeline.play();
    }
}
