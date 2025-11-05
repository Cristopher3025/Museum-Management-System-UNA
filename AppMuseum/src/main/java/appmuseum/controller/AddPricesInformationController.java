package appmuseum.controller;

import appmuseum.client.Room;
import appmuseum.client.Roomentryprices;
import appmuseum.services.RoomService;
import appmuseum.services.RoomentrypricesService;
import appmuseum.util.AlertUtil;
import com.jfoenix.controls.JFXTextField;
import io.github.palexdev.materialfx.controls.MFXComboBox;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;

public class AddPricesInformationController implements Initializable {

    @FXML
    private MFXComboBox<String> cb_daysPrices;
    @FXML
    private MFXComboBox<Room> cb_roomPrice;
    @FXML
    private JFXTextField tf_priceMondaySaturday;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        loadDaysComboBox();
        loadRoomComboBox();
    }

    @FXML
    private void savePricesInformation(ActionEvent event) {
        String selectedDay = cb_daysPrices.getSelectionModel().getSelectedItem();
        Room selectedRoom = cb_roomPrice.getSelectionModel().getSelectedItem();
        String priceText = tf_priceMondaySaturday.getText();

        if (selectedDay == null || selectedRoom == null || priceText.isEmpty()) {
            AlertUtil.showError("Error", "Campos incompletos. Por favor completa todos los campos.");
            return;
        }

        Long price;
        try {
            price = Long.parseLong(priceText);
            if (price < 0) {
                AlertUtil.showWarning("Error", "El precio no puede ser negativo.");
                return;
            }
        } catch (NumberFormatException e) {
            AlertUtil.showWarning("Error", "El precio debe ser un número entero válido.");
            return;
        }

        Roomentryprices roomEntryPrice = new Roomentryprices(selectedDay, price, selectedRoom);

        try {

            RoomentrypricesService.addRoomsPrices(roomEntryPrice);

            AlertUtil.showInfo("Éxito", "Precio guardado correctamente.");

            tf_priceMondaySaturday.clear();
            cb_daysPrices.getSelectionModel().clearSelection();
            cb_roomPrice.getSelectionModel().clearSelection();

        } catch (Exception e) {
            e.printStackTrace();
            AlertUtil.showError("Error", "No se pudo guardar el precio. Intente nuevamente.");
        }
    }

    private void loadDaysComboBox() {
        ObservableList<String> daysPrices = FXCollections.observableArrayList(
                "LUNES", "MARTES", "MIÉRCOLES", "JUEVES", "VIERNES", "SÁBADO", "DOMINGO"
        );
        cb_daysPrices.setItems(daysPrices);
    }

    private void loadRoomComboBox() {
        try {
            List<Room> rooms = RoomService.getAllRooms();
            cb_roomPrice.setItems(FXCollections.observableArrayList(rooms));
        } catch (Exception e) {
            e.printStackTrace();
            AlertUtil.showError("Error", "No se pudo cargar la lista de salas.");
        }
    }
}
