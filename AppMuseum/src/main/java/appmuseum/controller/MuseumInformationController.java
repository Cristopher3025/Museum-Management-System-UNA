package appmuseum.controller;

import appmuseum.client.Museum;
import appmuseum.services.MuseumService;
import com.jfoenix.controls.JFXButton;
import io.github.palexdev.materialfx.controls.MFXTextField;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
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
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class MuseumInformationController implements Initializable {

    @FXML
    private AnchorPane tf_searchMuseum;
    @FXML
    private TableView<Museum> tv_museumInformation;
    @FXML
    private JFXButton btn_addNewMuseum;
    @FXML
    private JFXButton btn_updateMuseumInformation;
    @FXML
    private TableColumn<Museum, String> tv_nameMuseumColumn;
    @FXML
    private TableColumn<Museum, String> tv_ubicationMuseumColumn;
    @FXML
    private TableColumn<Museum, String> tv_directorNameMuseumColumn;
    @FXML
    private TableColumn<Museum, String> tv_webSiteMuseumColumn;
    @FXML
    private TableColumn<Museum, Void> tv_actionsButtons;
    @FXML
    private TableColumn<Museum, String> tv_typeMuseumColumn;
    @FXML
    private MFXTextField tf_searchNameMuseum;

    private List<Museum> originalMuseumList;

    @Override
    public void initialize(URL url, ResourceBundle rb) {

        tv_nameMuseumColumn.setCellValueFactory(new PropertyValueFactory<>("museumname"));
        tv_ubicationMuseumColumn.setCellValueFactory(new PropertyValueFactory<>("museumubication"));
        tv_directorNameMuseumColumn.setCellValueFactory(new PropertyValueFactory<>("museumdirectorname"));
        tv_webSiteMuseumColumn.setCellValueFactory(new PropertyValueFactory<>("museumwebsite"));
        tv_typeMuseumColumn.setCellValueFactory(new PropertyValueFactory<>("museumtype"));
        tf_searchNameMuseum.textProperty().addListener((observable, oldValue, newValue) -> filterMuseums(newValue));

        addButtonsToTable();
        loadMuseumData();
    }

    @FXML
    private void addNewMuseum(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("AddMuseumInformation.fxml"));
        Parent root = fxmlLoader.load();

        Stage newWindow = new Stage();
        newWindow.setTitle("Datos");
        newWindow.setScene(new Scene(root, 372, 659));
        newWindow.setResizable(false);
        newWindow.initOwner(App.getPrimaryStage());
        newWindow.show();
    }

    public void loadMuseumData() {
        try {
            originalMuseumList = MuseumService.getAllMuseums();
            ObservableList<Museum> museums = FXCollections.observableArrayList(originalMuseumList);
            tv_museumInformation.setItems(museums);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    @FXML
    private void updateInformationMuseum(ActionEvent event) {
        loadMuseumData();
    }

    private void addButtonsToTable() {
        tv_actionsButtons.setCellFactory(column -> new javafx.scene.control.TableCell<>() {
            private final JFXButton btnEdit = new JFXButton("Editar");
            private final JFXButton btnDelete = new JFXButton("Eliminar");

            {
                btnEdit.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-cursor: hand;");
                btnEdit.setOnAction(event -> {
                    Museum museum = getTableView().getItems().get(getIndex());
                    try {
                        FXMLLoader loader = new FXMLLoader(App.class.getResource("AddMuseumInformation.fxml"));
                        Parent root = loader.load();

                        AddMuseumInformationController controller = loader.getController();
                        controller.setMuseumToEdit(museum);

                        Stage stage = new Stage();
                        stage.setTitle("Editar Museo");
                        stage.setScene(new Scene(root, 372, 659));
                        stage.setResizable(false);
                        stage.initOwner(App.getPrimaryStage());
                        stage.setOnHidden(e -> loadMuseumData());
                        stage.show();

                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                });

                btnDelete.setStyle("-fx-background-color: #f44336; -fx-text-fill: white; -fx-cursor: hand;");
                btnDelete.setOnAction(event -> {
                    Museum museum = getTableView().getItems().get(getIndex());
                    try {
                        MuseumService.deleteMuseum(museum.getMuseumid());
                        loadMuseumData();
                    } catch (Exception ex) {
                        ex.printStackTrace();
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

    private void filterMuseums(String filter) {
        if (filter == null || filter.isEmpty()) {
            tv_museumInformation.setItems(FXCollections.observableArrayList(originalMuseumList));
            return;
        }

        String lowerFilter = filter.toLowerCase();

        List<Museum> filtered = originalMuseumList.stream()
                .filter(museum -> (museum.getMuseumname() != null && museum.getMuseumname().toLowerCase().contains(lowerFilter))
                || (museum.getMuseumdirectorname() != null && museum.getMuseumdirectorname().toLowerCase().contains(lowerFilter))
                || (museum.getMuseumubication() != null && museum.getMuseumubication().toLowerCase().contains(lowerFilter))
                || (museum.getMuseumtype() != null && museum.getMuseumtype().toLowerCase().contains(lowerFilter))
                || (museum.getMuseumwebsite() != null && museum.getMuseumwebsite().toLowerCase().contains(lowerFilter)))
                .collect(java.util.stream.Collectors.toList());

        tv_museumInformation.setItems(FXCollections.observableArrayList(filtered));
    }
}
