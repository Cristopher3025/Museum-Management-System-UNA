package appmuseum.controller;

import appmuseum.client.Roomentryprices;
import appmuseum.services.RoomentrypricesService;
import com.jfoenix.controls.JFXButton;
import io.github.palexdev.materialfx.controls.MFXTextField;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import java.util.stream.Collectors;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class PricesInformationController implements Initializable {

    @FXML
    private TableView<Roomentryprices> tv_pricesInformation;
    @FXML
    private TableColumn<Roomentryprices, Void> tv_actionsButtons;
    @FXML
    private MFXTextField tf_searchNameCollection;
    @FXML
    private JFXButton btn_addNewPrice;
    @FXML
    private TableColumn<Roomentryprices, String> tv_DaysColumn;
    @FXML
    private TableColumn<Roomentryprices, Long> tv_RommPricesDaysColumn;
    @FXML
    private TableColumn<Roomentryprices, String> tv_roomColumn;

    private List<Roomentryprices> originalPricesList;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        tv_DaysColumn.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("dayofweek"));
        tv_RommPricesDaysColumn.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("priceroom"));
        tv_roomColumn.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("fkRoomId"));

        tf_searchNameCollection.textProperty().addListener((observable, oldValue, newValue) -> filterPrices(newValue));

        loadPricesData();
        addButtonsToTable();
    }

    @FXML
    private void addNewDayPricesForRoom(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("AddPricesInformation.fxml"));
        Parent root = fxmlLoader.load();

        Stage newWindow = new Stage();
        newWindow.setTitle("Datos");
        newWindow.setScene(new Scene(root, 372, 659));
        newWindow.setResizable(false);
        newWindow.initOwner(App.getPrimaryStage());
        newWindow.show();
    }

    private void loadPricesData() {
        try {
            originalPricesList = RoomentrypricesService.getAllRoomsPrices();
            ObservableList<Roomentryprices> roomEntryPrices = FXCollections.observableArrayList(originalPricesList);
            tv_pricesInformation.setItems(roomEntryPrices);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void addButtonsToTable() {
        tv_actionsButtons.setCellFactory(column -> new TableCell<>() {

            private final JFXButton btnDelete = new JFXButton("Eliminar");

            {
                btnDelete.setStyle("-fx-background-color: #f44336; -fx-text-fill: white; -fx-cursor: hand;");
                btnDelete.setOnAction(event -> {
                    Roomentryprices price = getTableView().getItems().get(getIndex());
                    try {
                        RoomentrypricesService.deleteRoomPrice(price.getRoomentrypriceid());
                        loadPricesData();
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
                    AnchorPane pane = new AnchorPane(btnDelete);
                    AnchorPane.setLeftAnchor(btnDelete, 70.0);
                    setGraphic(pane);
                }
            }
        });
    }

    private void filterPrices(String filter) {
        if (filter == null || filter.isEmpty()) {
            tv_pricesInformation.setItems(FXCollections.observableArrayList(originalPricesList));
            return;
        }

        String lowerFilter = filter.toLowerCase();

        List<Roomentryprices> filtered = originalPricesList.stream()
                .filter(p
                        -> (p.getDayofweek() != null && p.getDayofweek().toLowerCase().contains(lowerFilter))
                || (p.getPriceroom() != null && String.valueOf(p.getPriceroom()).contains(lowerFilter))
                || (p.getFkRoomId() != null && p.getFkRoomId().toString().toLowerCase().contains(lowerFilter))
                )
                .collect(Collectors.toList());

        tv_pricesInformation.setItems(FXCollections.observableArrayList(filtered));
    }
}
