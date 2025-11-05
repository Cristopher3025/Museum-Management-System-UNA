package appmuseum.controller;

import appmuseum.client.Room;
import appmuseum.services.RoomService;
import com.jfoenix.controls.JFXButton;
import io.github.palexdev.materialfx.controls.MFXTextField;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import java.util.stream.Collectors;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class RoomsInformationController implements Initializable {

    @FXML
    private TableView<Room> tv_roomInformation;
    @FXML
    private TableColumn<Room, String> tv_nameRoomColumn;
    @FXML
    private TableColumn<Room, String> tv_descriptionRoomColumn;
    @FXML
    private TableColumn<Room, String> tv_museumNameColumn;
    @FXML
    private TableColumn<Room, Void> tv_actionsButtons;
    @FXML
    private MFXTextField tf_searchNameRoom;

    @FXML
    private JFXButton btn_addNewRoom;
    @FXML
    private JFXButton btn_updateRoomInformation;

    private ObservableList<Room> roomList = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        tv_nameRoomColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getRoomname()));
        tv_descriptionRoomColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getRoomdescription()));
        tv_museumNameColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getMuseumid().getMuseumname()));

        tf_searchNameRoom.textProperty().addListener((obs, oldVal, newVal) -> filterRooms(newVal));

        addButtonsToTable();
        loadRoomData();
    }

    private void addButtonsToTable() {
        tv_actionsButtons.setCellFactory(column -> new javafx.scene.control.TableCell<>() {
            private final JFXButton btnEdit = new JFXButton("Editar");
            private final JFXButton btnDelete = new JFXButton("Eliminar");

            {
                btnEdit.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-cursor: hand;");
                btnEdit.setOnAction(event -> {
                    Room room = getTableView().getItems().get(getIndex());
                    try {
                        FXMLLoader loader = new FXMLLoader(App.class.getResource("AddRoomInformation.fxml"));
                        Parent root = loader.load();

                        AddRoomInformationController controller = loader.getController();
                        controller.setRoomToEdit(room);

                        Stage stage = new Stage();
                        stage.setTitle("Editar Sala");
                        stage.setScene(new Scene(root, 372, 659));
                        stage.setResizable(false);
                        stage.initOwner(App.getPrimaryStage());
                        stage.setOnHidden(e -> loadRoomData());
                        stage.show();

                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                });

                btnDelete.setStyle("-fx-background-color: #f44336; -fx-text-fill: white; -fx-cursor: hand;");
                btnDelete.setOnAction(event -> {
                    Room room = getTableView().getItems().get(getIndex());
                    try {
                        RoomService.deleteRoom(room.getRoomid());
                        loadRoomData();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    AnchorPane pane = new AnchorPane(btnEdit, btnDelete);
                    AnchorPane.setLeftAnchor(btnEdit, 5.0);
                    AnchorPane.setLeftAnchor(btnDelete, 70.0);
                    setGraphic(pane);
                }
            }
        });
    }

    public void loadRoomData() {
        try {
            List<Room> rooms = RoomService.getAllRooms();
            roomList.setAll(rooms);
            tv_roomInformation.setItems(roomList);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void filterRooms(String filter) {
        if (filter == null || filter.isEmpty()) {
            tv_roomInformation.setItems(roomList);
            return;
        }

        String lowerFilter = filter.toLowerCase();
        ObservableList<Room> filtered = FXCollections.observableArrayList(
                roomList.stream()
                        .filter(r -> r.getRoomname().toLowerCase().contains(lowerFilter)
                        || r.getRoomdescription().toLowerCase().contains(lowerFilter)
                        || r.getMuseumid().getMuseumname().toLowerCase().contains(lowerFilter))
                        .collect(Collectors.toList())
        );
        tv_roomInformation.setItems(filtered);
    }

    @FXML
    private void addNewRoom(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("AddRoomInformation.fxml"));
        Parent root = fxmlLoader.load();
        Stage newWindow = new Stage();
        newWindow.setTitle("Datos de la Sala");
        newWindow.setScene(new Scene(root, 372, 659));
        newWindow.initOwner(App.getPrimaryStage());
        newWindow.show();
        loadRoomData();
    }

    @FXML
    private void updateData(ActionEvent event) {
        loadRoomData();
    }
}
