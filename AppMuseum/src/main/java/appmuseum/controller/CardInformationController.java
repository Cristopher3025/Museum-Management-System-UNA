package appmuseum.controller;

import appmuseum.client.Cards;
import appmuseum.services.CardsService;
import appmuseum.util.AlertUtil;
import com.jfoenix.controls.JFXButton;
import io.github.palexdev.materialfx.controls.MFXTextField;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author Justin PC
 */
public class CardInformationController implements Initializable {

    @FXML
    private AnchorPane tf_searchMuseum;
    @FXML
    private TableColumn<Cards, BigDecimal> tv_comisionColumn;
    @FXML
    private TableColumn<Cards, Void> tv_actionsButtons;
    @FXML
    private MFXTextField tf_searchCard;
    @FXML
    private JFXButton btn_addNewCard;
    @FXML
    private JFXButton btn_updateCardInformation;
    @FXML
    private TableColumn<Cards, String> tv_cardNameColumn;
    @FXML
    private TableColumn<Cards, String> tv_cardTypeColumn;
    @FXML
    private TableView<Cards> tv_cardInformation;
    private ObservableList<Cards> originalCardList;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        tv_cardNameColumn.setCellValueFactory(new PropertyValueFactory<>("cardname"));
        tv_cardTypeColumn.setCellValueFactory(new PropertyValueFactory<>("cardtype"));
        tv_comisionColumn.setCellValueFactory(new PropertyValueFactory<>("cardcomision"));
        tf_searchCard.textProperty().addListener((observable, oldValue, newValue) -> {
            filterCardList(newValue);
        });

        try {
            loadCardData();
        } catch (Exception ex) {
            Logger.getLogger(CardInformationController.class.getName()).log(Level.SEVERE, null, ex);
        }
        addActionButtonsToTable();
    }

    @FXML
    private void addNewCard(ActionEvent event) throws IOException, Exception {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("AddCardInformation.fxml"));
            Parent root = fxmlLoader.load();

            Stage newWindow = new Stage();
            newWindow.setTitle("Agregar Tarjeta");
            newWindow.setScene(new Scene(root, 372, 659));
            newWindow.setResizable(false);
            newWindow.initOwner(App.getPrimaryStage());
            newWindow.initModality(Modality.WINDOW_MODAL);
            newWindow.showAndWait();

            loadCardData();
        } catch (IOException e) {
            e.printStackTrace();
            AlertUtil.showError("Error", "No se pudo abrir la ventana para agregar tarjeta.");
        }
    }

    private void loadCardData() throws Exception {
        CardsService cardService = new CardsService();
        originalCardList = FXCollections.observableArrayList(CardsService.getAllCards());
        tv_cardInformation.setItems(originalCardList);
    }

    @FXML
    private void updateCardInformation(ActionEvent event) throws Exception {
        loadCardData();
    }

    private void addActionButtonsToTable() {
        tv_actionsButtons.setCellFactory(column -> new TableCell<>() {

            private final JFXButton btnEdit = new JFXButton("Editar");
            private final JFXButton btnDelete = new JFXButton("Eliminar");

            {
                btnEdit.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-cursor: hand;");
                btnDelete.setStyle("-fx-background-color: #f44336; -fx-text-fill: white; -fx-cursor: hand;");

                btnEdit.setOnAction(event -> {
                    Cards card = getTableView().getItems().get(getIndex());
                    try {
                        FXMLLoader loader = new FXMLLoader(App.class.getResource("AddCardInformation.fxml"));
                        Parent root = loader.load();

                        AddCardInformationController controller = loader.getController();
                        controller.setCardToEdit(card);

                        Stage stage = new Stage();
                        stage.setTitle("Editar Tarjeta");
                        stage.setScene(new Scene(root, 372, 659));
                        stage.setResizable(false);
                        stage.initOwner(App.getPrimaryStage());

                        stage.setOnHidden(e -> {
                            try {
                                loadCardData();
                            } catch (Exception ex) {
                                Logger.getLogger(CardInformationController.class.getName()).log(Level.SEVERE, null, ex);
                            }
                        });

                        stage.show();

                    } catch (IOException e) {
                        e.printStackTrace();
                        AlertUtil.showError("Error", "No se pudo abrir la ventana para editar tarjeta.");
                    }
                });

                btnDelete.setOnAction(event -> {
                    Cards selectedCard = getTableView().getItems().get(getIndex());
                    Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                    alert.setTitle("Confirmar eliminación");
                    alert.setHeaderText(null);
                    alert.setContentText("¿Está seguro que desea eliminar la tarjeta: " + selectedCard.getCardname() + "?");

                    Optional<ButtonType> result = alert.showAndWait();
                    if (result.isPresent() && result.get() == ButtonType.OK) {

                        try {
                            CardsService.deleteCard(selectedCard.getCardid());

                        } catch (Exception ex) {
                            Logger.getLogger(CardInformationController.class.getName()).log(Level.SEVERE, null, ex);
                        }

                        try {
                            loadCardData();
                        } catch (Exception ex) {
                            Logger.getLogger(CardInformationController.class.getName()).log(Level.SEVERE, null, ex);
                        }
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

    private void filterCardList(String filter) {
        if (filter == null || filter.isEmpty()) {
            tv_cardInformation.setItems(originalCardList);
            return;
        }

        ObservableList<Cards> filteredList = FXCollections.observableArrayList();

        String lowerCaseFilter = filter.toLowerCase();

        for (Cards card : originalCardList) {
            if (card.getCardname().toLowerCase().contains(lowerCaseFilter)) {
                filteredList.add(card);
            }
        }

        tv_cardInformation.setItems(filteredList);
    }

}
