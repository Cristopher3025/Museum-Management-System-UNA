package appmuseum.controller;

import appmuseum.client.Museum;
import appmuseum.services.MuseumService;
import com.jfoenix.controls.JFXTextArea;
import io.github.palexdev.materialfx.controls.MFXTextField;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class AddMuseumInformationController {

    @FXML
    private MFXTextField tf_museumName, tf_museumTypw, tf_museumUbication, tf_directorName;
    @FXML
    private JFXTextArea ta_webSite;

    private Museum museumToEdit;

    public void setMuseumToEdit(Museum museum) {
        this.museumToEdit = museum;
        if (museum != null) {
            tf_museumName.setText(museum.getMuseumname());
            tf_museumTypw.setText(museum.getMuseumtype());
            tf_museumUbication.setText(museum.getMuseumubication());
            tf_directorName.setText(museum.getMuseumdirectorname());
            ta_webSite.setText(museum.getMuseumwebsite());
        }
    }

    @FXML
    private void saveMuseumInformation(ActionEvent event) {
        String name = tf_museumName.getText();
        String type = tf_museumTypw.getText();
        String ubication = tf_museumUbication.getText();
        String director = tf_directorName.getText();
        String website = ta_webSite.getText();

        if (name.isEmpty() || type.isEmpty() || ubication.isEmpty() || director.isEmpty() || website.isEmpty()) {
            showAlert("Error", "Por favor completa todos los campos");
            return;
        }

        Museum museum = new Museum(name, type, ubication, director, website);
        try {
            if (museumToEdit == null) {
                MuseumService.addMuseum(museum);
            } else {
                museum.setMuseumid(museumToEdit.getMuseumid());
                MuseumService.updateMuseum(museum);
            }
            showAlert("Éxito", "Operación realizada correctamente");
            closeWindow();
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Error", "No se pudo conectar con el servidor");
        }
    }

    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    private void closeWindow() {
        Stage stage = (Stage) tf_museumName.getScene().getWindow();
        stage.close();
    }
}
