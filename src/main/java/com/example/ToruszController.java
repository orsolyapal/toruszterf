/*
* File: ToruszController.java
* Author: Pál Orsolya
* Copyright: 2026, Pál Orsolya
* Group: Szoft II-E
* Date: 2026-12-13
* Github: https://github.com/orsolyapal/
* Licenc: MIT
*/

package com.example;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;

public class ToruszController {

    @FXML
    private Button aboutBtn;

    @FXML
    private Button countBtn;

    @FXML
    private Button deleteBtn;

    @FXML
    private Button exitBtn;

    @FXML
    private TextField distanceField;

    @FXML
    private TextField radiusField;

    @FXML
    private TextField volumeField;

    @FXML
    void onClickAboutBtn(ActionEvent event) {
        Alert aboutAlert = new Alert(AlertType.INFORMATION);
        aboutAlert.setHeaderText("Tórusz térfogat számítás");
        aboutAlert.setTitle("Névjegy"); 
        aboutAlert.setContentText("Pál Orsolya\nSzoft II-E\n2026-12-13");
        aboutAlert.initOwner(App.currentStage);
        aboutAlert.showAndWait();
    }

    @FXML
    void onClickCountBtn(ActionEvent event) {
        ToruszDto dto = new ToruszDto(radiusField.getText(), distanceField.getText());
        if (validDto(dto)){
            Torusz torusz = new Torusz(
                Double.parseDouble(dto.getRadius().replace(",",".")), 
                Double.parseDouble(dto.getDistance().replace(",",".")));
            this.volumeField.setText(String.valueOf(torusz.countVolume()));
        } else {
            this.volumeField.setText(null);
        }
    }

    @FXML
    void onClickDeleteBtn(ActionEvent event) {
        this.radiusField.setText("");
        this.distanceField.setText(null);
        this.volumeField.setText(null);
    }

    @FXML
    void onClickExitBtn(ActionEvent event) {
        Platform.exit();
    }

    boolean validDto(ToruszDto dto){
        Double radius = null;
        Double distance = null;
        try{
            radius = Double.parseDouble(dto.getRadius().replace(",",".")); 
        } catch(NumberFormatException e){
            invalidDataAlert("A megadott sugár nem valós szám.");
            return false;
        }   
        try{
            distance = Double.parseDouble(dto.getDistance().replace(",","."));
        } catch(NumberFormatException e){
            invalidDataAlert("A megadott távolság nem valós szám.");
            return false;
        }   
        if (radius<0){
            invalidDataAlert("A sugár nem lehet negatív szám.");
            return false;
        }
        if (distance<0){
            invalidDataAlert("A távolság nem lehet negatív szám.");
            return false;
        }
        return true;
    }

    void invalidDataAlert(String message){
        Alert alert = new Alert(AlertType.WARNING);
        alert.setHeaderText("Érvénytelen adat");
        alert.setTitle("Hiba"); 
        alert.setContentText(message);
        alert.initOwner(App.currentStage);
        alert.showAndWait();
    }

}
