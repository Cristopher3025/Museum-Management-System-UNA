package appmuseum.controller;

import appmuseum.client.CollectionM;
import appmuseum.client.Room;
import appmuseum.services.RoomService;
import appmuseum.services.CollectionMService;
import appmuseum.util.AlertUtil;
import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextArea;
import io.github.palexdev.materialfx.controls.MFXComboBox;
import io.github.palexdev.materialfx.controls.MFXTextField;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.stage.Stage;

public class AddCollectionInformationController implements Initializable {

    @FXML
    private JFXButton btn_saveData;
    @FXML
    private MFXTextField tf_nameCollection;
    @FXML
    private JFXTextArea ta_collectionObservation;
    @FXML
    private MFXTextField tf_centuryCollection;
    @FXML
    private MFXComboBox<Room> cb_nameRoom;

    private CollectionM collectionToEdit;

    private final RoomService roomService = new RoomService();
    private final CollectionMService collectionService = new CollectionMService();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        loadRoomComboBox();
    }

    public void setCollectionToEdit(CollectionM collection) {
        this.collectionToEdit = collection;
        if (collection != null) {
            tf_nameCollection.setText(collection.getCollectionname());
            tf_centuryCollection.setText(collection.getCenturycollection());
            ta_collectionObservation.setText(collection.getObservationcollection());
            cb_nameRoom.getSelectionModel().select(collection.getRoomid());
        }
    }

    @FXML
    private void saveCollectionInformation(ActionEvent event) {
        String name = tf_nameCollection.getText().trim();
        String century = tf_centuryCollection.getText().trim();
        String observation = ta_collectionObservation.getText().trim();
        Room selectedRoom = cb_nameRoom.getValue();

        if (name.isEmpty() || century.isEmpty() || selectedRoom == null) {
            AlertUtil.showConfirmation("Error", "Campos incompletos, por favor completa todos los campos.");
            return;
        }

        try {
            if (collectionToEdit == null) {
                // Agregar nuevo
                CollectionM newCollection = new CollectionM(name, century, observation, selectedRoom);
                collectionService.addCollection(newCollection); // Uso del servicio directo
                AlertUtil.showWarning("ÉXITO", "Colección agregada correctamente.");
            } else {

                collectionToEdit.setCollectionname(name);
                collectionToEdit.setCenturycollection(century);
                collectionToEdit.setObservationcollection(observation);
                collectionToEdit.setRoomid(selectedRoom);
                collectionService.updateCollection(collectionToEdit); // Uso del servicio directo
                AlertUtil.showWarning("ÉXITO", "Colección editada correctamente.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            AlertUtil.showConfirmation("Error", "Ocurrió un error al guardar la colección.");
        }

        closeWindow();
    }

    private void loadRoomComboBox() {
        try {
            List<Room> rooms = roomService.getAllRooms();
            cb_nameRoom.getItems().setAll(rooms);
        } catch (Exception e) {
            e.printStackTrace();
            AlertUtil.showConfirmation("Error", "No se pudieron cargar las salas.");
        }
    }

    private void closeWindow() {
        Stage stage = (Stage) tf_nameCollection.getScene().getWindow();
        stage.close();
    }
}
