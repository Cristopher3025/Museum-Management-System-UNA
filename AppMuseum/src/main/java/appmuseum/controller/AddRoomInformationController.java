package appmuseum.controller;

import appmuseum.client.Museum;
import appmuseum.client.Room;
import appmuseum.services.MuseumService;
import appmuseum.services.RoomService;
import appmuseum.util.AlertUtil;
import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextArea;
import io.github.palexdev.materialfx.controls.MFXComboBox;
import io.github.palexdev.materialfx.controls.MFXTextField;
import java.util.List;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.stage.Stage;

public class AddRoomInformationController implements Initializable {

    @FXML
    private JFXButton btn_saveData;
    @FXML
    private MFXTextField tf_nameRoom;
    @FXML
    private JFXTextArea ta_RoomDescription;
    @FXML
    private MFXComboBox<Museum> cb_nameMuseum;

    private Room roomToEdit;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        loadMuseumComboBox();
    }

    public void setRoomToEdit(Room room) {
        this.roomToEdit = room;
        if (room != null) {
            tf_nameRoom.setText(room.getRoomname());
            ta_RoomDescription.setText(room.getRoomdescription());
            cb_nameMuseum.getSelectionModel().select(room.getMuseumid());
        }
    }

    private void loadMuseumComboBox() {
        try {
            List<Museum> museums = MuseumService.getAllMuseums();
            cb_nameMuseum.getItems().addAll(museums);
        } catch (Exception ex) {
            ex.printStackTrace();
            AlertUtil.showError("Error", "No se pudo cargar la lista de museos.");
        }
    }

    @FXML
    private void saveRoomInformation(ActionEvent event) {
        String roomName = tf_nameRoom.getText().trim();
        String roomDescription = ta_RoomDescription.getText().trim();
        Museum selectedMuseum = cb_nameMuseum.getValue();

        if (roomName.isEmpty() || roomDescription.isEmpty() || selectedMuseum == null) {
            AlertUtil.showError("Error", "Campos incompletos, por favor completa todos los campos.");
            return;
        }

        try {
            if (roomToEdit == null) {

                Room room = new Room(roomName, roomDescription, selectedMuseum);
                RoomService.addRooms(room);
                AlertUtil.showInfo("Éxito", "Sala agregada correctamente.");
            } else {

                roomToEdit.setRoomname(roomName);
                roomToEdit.setRoomdescription(roomDescription);
                roomToEdit.setMuseumid(selectedMuseum);
                RoomService.updateRooms(roomToEdit);
                AlertUtil.showInfo("Éxito", "Sala editada correctamente.");
            }

            closeWindow();

        } catch (Exception ex) {
            ex.printStackTrace();
            AlertUtil.showError("Error", "No se pudo guardar la sala.");
        }
    }

    private void closeWindow() {
        Stage stage = (Stage) tf_nameRoom.getScene().getWindow();
        stage.close();
    }
}
