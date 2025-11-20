/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.kostapp.controller;

import com.mycompany.kostapp.App;
import java.io.IOException;
import javafx.fxml.FXML;

/**
 *
 * @author zahraaa
 */
public class DashboardController {
    @FXML
    private void handleLogin() {
        try {
            App.setRoot("login");
        } catch (IOException ex) {
            System.getLogger(DashboardController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
}
