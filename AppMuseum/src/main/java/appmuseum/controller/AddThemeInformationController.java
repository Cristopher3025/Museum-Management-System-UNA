package appmuseum.controller;

import appmuseum.client.Room;
import appmuseum.client.Themes;
import appmuseum.services.RoomService;
import appmuseum.services.ThemesService;
import appmuseum.util.AlertUtil;
import com.jfoenix.controls.JFXComboBox;
import com.jfoenix.controls.JFXTextArea;
import com.jfoenix.controls.JFXTextField;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.stage.Stage;

public class AddThemeInformationController implements Initializable {

    @FXML
    private JFXTextField tf_themeName;
    @FXML
    private JFXTextArea ta_characteristicTheme;
    @FXML
    private JFXTextField tf_themeEra;
    @FXML
    private JFXComboBox<Room> cb_roomsName;

    private Themes themeToEdit = null;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        loadRooms();
    }

    public void setThemeToEdit(Themes theme) {
        this.themeToEdit = theme;
        if (theme != null) {
            tf_themeName.setText(theme.getThemename());
            ta_characteristicTheme.setText(theme.getCharacteristictheme());
            tf_themeEra.setText(theme.getEratheme());
            cb_roomsName.getSelectionModel().select(theme.getRoomid());
        }
    }

    @FXML
    private void saveThemeInformation(ActionEvent event) {
        String themeName = tf_themeName.getText().trim();
        String characteristic = ta_characteristicTheme.getText().trim();
        String era = tf_themeEra.getText().trim();
        Room selectedRoom = cb_roomsName.getValue();

        if (themeName.isEmpty() || characteristic.isEmpty() || era.isEmpty() || selectedRoom == null) {
            AlertUtil.showError("Error", "Por favor complete todos los campos y seleccione una sala.");
            return;
        }

        try {
            if (themeToEdit == null) {

                Themes newTheme = new Themes(themeName, characteristic, era, selectedRoom);
                ThemesService.addThemes(newTheme);
                AlertUtil.showInfo("Éxito", "Tema agregado correctamente.");
                clearFields();
            } else {

                themeToEdit.setThemename(themeName);
                themeToEdit.setCharacteristictheme(characteristic);
                themeToEdit.setEratheme(era);
                themeToEdit.setRoomid(selectedRoom);
                ThemesService.updateThemes(themeToEdit);
                AlertUtil.showInfo("Éxito", "Tema editado correctamente.");
                closeWindow();
            }
        } catch (Exception e) {
            e.printStackTrace();
            AlertUtil.showError("Error", "Ocurrió un problema al guardar el tema.");
        }
    }

    private void clearFields() {
        tf_themeName.clear();
        ta_characteristicTheme.clear();
        tf_themeEra.clear();
        cb_roomsName.getSelectionModel().clearSelection();
    }

    private void loadRooms() {
        try {
            List<Room> rooms = RoomService.getAllRooms();
            cb_roomsName.getItems().setAll(rooms);
        } catch (Exception e) {
            e.printStackTrace();
            AlertUtil.showError("Error", "No se pudieron cargar las salas.");
        }
    }

    private void closeWindow() {
        Stage stage = (Stage) tf_themeName.getScene().getWindow();
        stage.close();
    }
}
