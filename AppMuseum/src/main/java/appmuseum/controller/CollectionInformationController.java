package appmuseum.controller;

import appmuseum.client.CollectionM;
import appmuseum.client.Room;
import appmuseum.services.CollectionMService;
import appmuseum.services.RoomService;
import com.jfoenix.controls.JFXButton;
import io.github.palexdev.materialfx.controls.MFXTextField;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import java.util.stream.Collectors;
import javafx.beans.property.SimpleStringProperty;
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

public class CollectionInformationController implements Initializable {

    @FXML
    private TableColumn<CollectionM, Void> tv_actionsButtons;
    @FXML
    private MFXTextField tf_searchNameCollection;
    @FXML
    private JFXButton btn_addNewCollection;
    @FXML
    private TableView<CollectionM> tv_collectionInformation;
    @FXML
    private TableColumn<CollectionM, String> tv_nameCollectionColumn;
    @FXML
    private TableColumn<CollectionM, String> tv_descriptionCollectionColumn;
    @FXML
    private TableColumn<CollectionM, String> tv_roomNameColumn;
    @FXML
    private TableColumn<CollectionM, String> tv_observationCollectionColumn;

    private final CollectionMService collectionService = new CollectionMService();
    private final RoomService roomService = new RoomService();

    private List<CollectionM> originalCollectionList;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        loadCollections();

        tv_nameCollectionColumn.setCellValueFactory(cellData
                -> new SimpleStringProperty(cellData.getValue().getCollectionname()));

        tv_descriptionCollectionColumn.setCellValueFactory(cellData
                -> new SimpleStringProperty(cellData.getValue().getCenturycollection()));

        tv_roomNameColumn.setCellValueFactory(cellData -> {
            Room room = cellData.getValue().getRoomid();
            String roomName = room != null ? room.getRoomname() : "";
            return new SimpleStringProperty(roomName);
        });

        tv_observationCollectionColumn.setCellValueFactory(cellData
                -> new SimpleStringProperty(cellData.getValue().getObservationcollection()));

        addButtonsToTable();

        tf_searchNameCollection.textProperty().addListener((observable, oldValue, newValue) -> {
            filterCollections(newValue);
        });
    }

    @FXML
    private void addNewCollection(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("AddCollectionInformation.fxml"));
        Parent root = fxmlLoader.load();

        Stage newWindow = new Stage();
        newWindow.setTitle("Ingresar datos colección");
        newWindow.setScene(new Scene(root, 372, 659));
        newWindow.setResizable(false);
        newWindow.initOwner(App.getPrimaryStage());
        newWindow.show();
    }

    private void addButtonsToTable() {
        tv_actionsButtons.setCellFactory(column -> new javafx.scene.control.TableCell<>() {
            private final JFXButton btnEdit = new JFXButton("Editar");
            private final JFXButton btnDelete = new JFXButton("Eliminar");

            {
                btnEdit.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-cursor: hand;");
                btnEdit.setOnAction(event -> {
                    CollectionM collectionM = getTableView().getItems().get(getIndex());
                    try {
                        FXMLLoader loader = new FXMLLoader(App.class.getResource("AddCollectionInformation.fxml"));
                        Parent root = loader.load();

                        AddCollectionInformationController controller = loader.getController();
                        controller.setCollectionToEdit(collectionM);

                        Stage stage = new Stage();
                        stage.setTitle("Editar colección");
                        stage.setScene(new Scene(root, 372, 659));
                        stage.setResizable(false);
                        stage.initOwner(App.getPrimaryStage());
                        stage.setOnHidden(e -> loadCollections());
                        stage.show();

                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                });

                btnDelete.setStyle("-fx-background-color: #f44336; -fx-text-fill: white; -fx-cursor: hand;");
                btnDelete.setOnAction(event -> {
                    CollectionM collectionM = getTableView().getItems().get(getIndex());
                    try {
                        collectionService.deleteCollection(collectionM.getCollectionid());
                        loadCollections();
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

    private void loadCollections() {
        try {

            originalCollectionList = CollectionMService.getAllCollection();
            tv_collectionInformation.getItems().setAll(originalCollectionList);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void filterCollections(String filter) {
        if (filter == null || filter.isEmpty()) {
            tv_collectionInformation.getItems().setAll(originalCollectionList);
            return;
        }

        String lowerFilter = filter.toLowerCase();
        List<CollectionM> filtered = originalCollectionList.stream()
                .filter(c -> c.getCollectionname().toLowerCase().contains(lowerFilter)
                || (c.getRoomid() != null && c.getRoomid().getRoomname().toLowerCase().contains(lowerFilter))
                || (c.getCenturycollection() != null && c.getCenturycollection().toLowerCase().contains(lowerFilter)))
                .collect(Collectors.toList());

        tv_collectionInformation.getItems().setAll(filtered);
    }
}
