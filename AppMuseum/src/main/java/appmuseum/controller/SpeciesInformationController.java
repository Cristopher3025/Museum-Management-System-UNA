package appmuseum.controller;

import appmuseum.client.Species;
import appmuseum.services.SpeciesService;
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

public class SpeciesInformationController implements Initializable {

    @FXML
    private TableView<Species> tv_speciesInformation;
    @FXML
    private TableColumn<Species, String> tv_nameSpecieScientificColumn;
    @FXML
    private TableColumn<Species, String> tv_nameComunColumn;
    @FXML
    private TableColumn<Species, java.sql.Date> tv_dateExtinctionColumn;
    @FXML
    private TableColumn<Species, String> tv_eraSpecieColumn;
    @FXML
    private TableColumn<Species, Number> tv_weightSpecieColumn;
    @FXML
    private TableColumn<Species, Number> tv_sizeSpecieColumn;
    @FXML
    private TableColumn<Species, String> tv_characteristicsSpecieColumn;
    @FXML
    private MFXTextField tf_searchSpecie;
    @FXML
    private JFXButton btn_addNewSpecie;
    @FXML
    private AnchorPane tf_searchMuseum;
    @FXML
    private TableColumn<Species, Void> tv_actionsButtons;

    private SpeciesService speciesService = new SpeciesService();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        tv_nameSpecieScientificColumn.setCellValueFactory(new PropertyValueFactory<>("namescientificspecie"));
        tv_nameComunColumn.setCellValueFactory(new PropertyValueFactory<>("namecommonspecie"));
        tv_dateExtinctionColumn.setCellValueFactory(new PropertyValueFactory<>("dateextinctionspecie"));
        tv_eraSpecieColumn.setCellValueFactory(new PropertyValueFactory<>("eraspecie"));
        tv_weightSpecieColumn.setCellValueFactory(new PropertyValueFactory<>("speciewight"));
        tv_sizeSpecieColumn.setCellValueFactory(new PropertyValueFactory<>("speciesize"));
        tv_characteristicsSpecieColumn.setCellValueFactory(new PropertyValueFactory<>("speciecharacteristic"));

        loadSpeciesData();
        addButtonsToTable();
    }

    @FXML
    private void addNewsSpecies(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("AddSpeciesInformation.fxml"));
        Parent root = fxmlLoader.load();

        Stage newWindow = new Stage();
        newWindow.setTitle("Ingresar datos especies");
        newWindow.setScene(new Scene(root, 382, 618));
        newWindow.setResizable(false);
        newWindow.initOwner(App.getPrimaryStage());
        newWindow.show();
    }

    private void loadSpeciesData() {
        try {
            List<Species> speciesList = speciesService.getAllSpecies(); // Usar directamente el servicio
            ObservableList<Species> observableSpecies = FXCollections.observableArrayList(speciesList);
            tv_speciesInformation.setItems(observableSpecies);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void addButtonsToTable() {
        tv_actionsButtons.setCellFactory(column -> new javafx.scene.control.TableCell<>() {
            private final JFXButton btnEdit = new JFXButton("Editar");
            private final JFXButton btnDelete = new JFXButton("Eliminar");

            {
                btnEdit.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-cursor: hand;");
                btnEdit.setOnAction(event -> {
                    Species species = getTableView().getItems().get(getIndex());
                    try {
                        FXMLLoader loader = new FXMLLoader(App.class.getResource("AddSpeciesInformation.fxml"));
                        Parent root = loader.load();

                        AddSpeciesInformationController controller = loader.getController();
                        controller.setSpeciesToEdit(species);

                        Stage stage = new Stage();
                        stage.setTitle("Editar Especie");
                        stage.setScene(new Scene(root, 372, 659));
                        stage.setResizable(false);
                        stage.initOwner(App.getPrimaryStage());
                        stage.setOnHidden(e -> loadSpeciesData());
                        stage.show();

                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                });

                btnDelete.setStyle("-fx-background-color: #f44336; -fx-text-fill: white; -fx-cursor: hand;");
                btnDelete.setOnAction(event -> {
                    Species species = getTableView().getItems().get(getIndex());
                    try {
                        SpeciesService.deleteSpecie(species.getSpecieid());
                        loadSpeciesData();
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
}
