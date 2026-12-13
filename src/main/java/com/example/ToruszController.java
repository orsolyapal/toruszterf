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
        aboutAlert.showAndWait();
    }

    @FXML
    void onClickCountBtn(ActionEvent event) {
        ToruszDto dto = new ToruszDto(radiusField.getText(), distanceField.getText());
        if (validDto(dto)){
            Torusz torusz = new Torusz(Double.parseDouble(dto.getRadius()), Double.parseDouble(dto.getDistance()));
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
        return true;
    }

}
