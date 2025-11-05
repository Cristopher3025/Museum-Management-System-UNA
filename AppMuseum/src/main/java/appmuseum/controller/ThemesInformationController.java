package appmuseum.controller;

import appmuseum.client.Themes;
import appmuseum.services.ThemesService;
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

public class ThemesInformationController implements Initializable {

    @FXML
    private TableView<Themes> tv_themeInformation;
    @FXML
    private TableColumn<Themes, String> tv_nametHEMEColumn;
    @FXML
    private TableColumn<Themes, String> tv_charateristicThemeColumn;
    @FXML
    private TableColumn<Themes, String> tv_eraThemeColumn;
    @FXML
    private TableColumn<Themes, String> tv_roomColumn;
    @FXML
    private TableColumn<Themes, Void> tv_actionsButtons;
    @FXML
    private MFXTextField tf_searchNameThemes;
    @FXML
    private JFXButton btn_addNewTheme;
    @FXML
    private JFXButton btn_updateThemeInformation;

    private List<Themes> originalThemesList;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        tv_nametHEMEColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getThemename()));
        tv_charateristicThemeColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getCharacteristictheme()));
        tv_eraThemeColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getEratheme()));
        tv_roomColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getRoomid().getRoomname()));

        tf_searchNameThemes.textProperty().addListener((observable, oldValue, newValue) -> filterThemes(newValue));

        loadThemes();
        addButtonsToTable();
    }

    @FXML
    private void addNewTheme(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("AddThemeInformation.fxml"));
        Parent root = fxmlLoader.load();

        Stage newWindow = new Stage();
        newWindow.setTitle("Agregar Tema");
        newWindow.setScene(new Scene(root, 372, 659));
        newWindow.setResizable(false);
        newWindow.initOwner(App.getPrimaryStage());
        newWindow.show();
    }

    private void loadThemes() {
        try {
            originalThemesList = ThemesService.getAllThemes();
            tv_themeInformation.getItems().setAll(originalThemesList);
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
                    Themes theme = getTableView().getItems().get(getIndex());
                    try {
                        FXMLLoader loader = new FXMLLoader(App.class.getResource("AddThemeInformation.fxml"));
                        Parent root = loader.load();

                        AddThemeInformationController controller = loader.getController();
                        controller.setThemeToEdit(theme);

                        Stage stage = new Stage();
                        stage.setTitle("Editar Tema");
                        stage.setScene(new Scene(root, 372, 659));
                        stage.setResizable(false);
                        stage.initOwner(App.getPrimaryStage());
                        stage.setOnHidden(e -> loadThemes());
                        stage.show();

                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                });

                btnDelete.setStyle("-fx-background-color: #f44336; -fx-text-fill: white; -fx-cursor: hand;");
                btnDelete.setOnAction(event -> {
                    Themes theme = getTableView().getItems().get(getIndex());
                    try {
                        ThemesService.deleteThemes(theme.getThemeid());
                        loadThemes();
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

    private void filterThemes(String filter) {
        if (filter == null || filter.isEmpty()) {
            tv_themeInformation.getItems().setAll(originalThemesList);
            return;
        }

        String lowerFilter = filter.toLowerCase();

        List<Themes> filtered = originalThemesList.stream()
                .filter(theme -> theme.getThemename() != null && theme.getThemename().toLowerCase().contains(lowerFilter))
                .collect(Collectors.toList());

        tv_themeInformation.getItems().setAll(filtered);
    }
}
