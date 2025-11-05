package appmuseum.controller;

import appmuseum.client.Cards;
import appmuseum.client.Museum;
import appmuseum.client.Room;
import appmuseum.client.Roomentryprices;
import appmuseum.client.Ticket;
import appmuseum.services.CardsService;
import appmuseum.services.MuseumService;
import appmuseum.services.RoomService;
import appmuseum.services.RoomentrypricesService;
import appmuseum.services.TicketService;
import appmuseum.util.AlertUtil;
import com.jfoenix.controls.JFXComboBox;
import com.jfoenix.controls.JFXTextField;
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
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import io.github.palexdev.materialfx.controls.MFXCheckbox;
import io.github.palexdev.materialfx.controls.MFXDatePicker;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Date;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.control.TableCell;
import java.util.UUID;

/**
 * FXML Controller class
 *
 * @author Justin PC
 */
public class SaleTicketsController implements Initializable {

    @FXML
    private Label lbl_paymentTotal;
    @FXML
    private Label lbl_subTotal;
    @FXML
    private Label lbl_iva;
    @FXML
    private Label lbl_comition;
    @FXML
    private JFXTextField tf_customerName;
    @FXML
    private JFXComboBox<Cards> cb_cardAvailable;
    @FXML
    private JFXComboBox<Museum> cb_museumAvailable;
    @FXML
    private TableView<Ticket> tv_saleInformation;
    @FXML
    private TableColumn<Ticket, String> tv_museumColumn;
    @FXML
    private TableColumn<Ticket, String> tv_daysColumn;
    @FXML
    private TableColumn<Ticket, String> tv_cardColumn;
    @FXML
    private TableColumn<Ticket, Long> tv_priceColumn;
    @FXML
    private JFXComboBox<Room> cb_roomAvailable;

    @FXML
    private TableView<Roomentryprices> tv_daysAvailable;
    @FXML
    private TableColumn<Roomentryprices, String> tv_daysToVisitColumn;
    @FXML
    private TableColumn<Roomentryprices, Void> tv_buttonsAction;

    private final ObservableList<Roomentryprices> daysSelected = FXCollections.observableArrayList();
    @FXML
    private TableColumn<Ticket, String> tv_dateColumn;
    @FXML
    private Label lbl_client;
    @FXML
    private TableColumn<Ticket, String> tv_roomColumn;
    @FXML
    private MFXDatePicker dp_dasteSelected;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        tv_daysToVisitColumn.setCellValueFactory(new PropertyValueFactory<>("dayofweek"));
        tv_museumColumn.setCellValueFactory(cellData -> {
            Museum museum = cellData.getValue().getMuseumid();
            return new SimpleStringProperty(museum != null ? museum.getMuseumname() : "");
        });

        tv_roomColumn.setCellValueFactory(cellData -> {
            Room room = cellData.getValue().getRoomid();
            return new SimpleStringProperty(room != null ? room.getRoomname() : "");
        });

        tv_cardColumn.setCellValueFactory(cellData -> {
            Cards card = cellData.getValue().getCardid();
            return new SimpleStringProperty(card != null ? card.getCardname() : "");
        });

        tv_daysColumn.setCellValueFactory(cellData
                -> new SimpleStringProperty(cellData.getValue().getDatevisit())
        );
        tv_dateColumn.setCellValueFactory(cellData
                -> new SimpleStringProperty(
                        cellData.getValue().getDatetovisit() != null
                        ? cellData.getValue().getDatetovisit().toString()
                        : ""
                )
        );

        tv_priceColumn.setCellValueFactory(new PropertyValueFactory<>("pricetotalticket"));

        loadRoomComboBox();
        loadMuseumComboBox();
        loadCardComboBox();
        loadDaysWeekData();
        addCheckboxesToTable();
    }

    private void addCheckboxesToTable() {
        tv_buttonsAction.setCellFactory(column -> new TableCell<Roomentryprices, Void>() {
            private final MFXCheckbox checkBox = new MFXCheckbox();

            {
                checkBox.setText("");
                checkBox.setPrefWidth(15);
                checkBox.setOnAction(event -> {
                    Roomentryprices item = getTableView().getItems().get(getIndex());
                    if (checkBox.isSelected()) {
                        daysSelected.add(item);

                    } else {
                        daysSelected.remove(item);

                    }
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(checkBox);
                    Roomentryprices currentItem = getTableView().getItems().get(getIndex());
                    checkBox.setSelected(daysSelected.contains(currentItem));
                }
            }
        });
    }

    @FXML
    private void saleTicket(ActionEvent event) throws IOException {

        for (Ticket ticket : tv_saleInformation.getItems()) {
            try {
                TicketService.addTickets(ticket);
            } catch (Exception e) {
                e.printStackTrace();
                AlertUtil.showWarning("ERROR", "No se pudo guardar el ticket en el servidor.");
                return;
            }
        }

        if (!tv_saleInformation.getItems().isEmpty()) {
            Ticket lastTicket = tv_saleInformation.getItems().get(tv_saleInformation.getItems().size() - 1);

            FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("QR.fxml"));
            Parent root = fxmlLoader.load();

            QRController controller = fxmlLoader.getController();
            controller.setTicket(lastTicket);

            Stage newWindow = new Stage();
            newWindow.setTitle("Datos");
            newWindow.setScene(new Scene(root, 300, 300));
            newWindow.setResizable(false);
            newWindow.initOwner(App.getPrimaryStage());
            newWindow.show();
        }
    }

    @FXML
    private void addSale(ActionEvent event) {
        String nameCustomer = tf_customerName.getText();
        if (!daysSelected.isEmpty()) {
            StringBuilder daysConcat = new StringBuilder();
            BigDecimal totalPrice = BigDecimal.ZERO;

            for (Roomentryprices rep : daysSelected) {
                daysConcat.append(rep.getDayofweek()).append(", ");
                if (rep.getPriceroom() != null) {
                    totalPrice = totalPrice.add(BigDecimal.valueOf(rep.getPriceroom()));
                }
            }
            if (daysConcat.length() > 2) {
                daysConcat.setLength(daysConcat.length() - 2);
            }

            Cards selectedCard = cb_cardAvailable.getValue();
            BigDecimal commissionPercentage = BigDecimal.valueOf(selectedCard != null ? selectedCard.getCardcomision() : 0.0);

            BigDecimal commissionRate = commissionPercentage.compareTo(BigDecimal.ONE) > 0
                    ? commissionPercentage.divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP)
                    : commissionPercentage;

            BigDecimal taxRate = BigDecimal.valueOf(0.13);

            BigDecimal totalWithExtras = totalPrice.multiply(BigDecimal.ONE.add(commissionRate).add(taxRate));

            Long totalWithExtrasLong = totalWithExtras.setScale(0, RoundingMode.HALF_UP).longValue();
            Long commissionLong = totalPrice.multiply(commissionRate).setScale(0, RoundingMode.HALF_UP).longValue();

            String generatedCode = UUID.randomUUID().toString();

            Date dateToVisit = null;
            if (dp_dasteSelected.getDate() != null) {
                dateToVisit = java.sql.Date.valueOf(dp_dasteSelected.getDate());
            }

            
            Ticket ticket = new Ticket(
                    daysConcat.toString(),
                    totalWithExtrasLong,
                    generatedCode,
                    commissionLong,
                    nameCustomer,
                    dateToVisit,
                    selectedCard,
                    cb_museumAvailable.getValue(),
                    cb_roomAvailable.getValue()
            );

            tv_saleInformation.getItems().add(ticket);

            lbl_client.setText("Cliente: " + nameCustomer);
            lbl_subTotal.setText("Subtotal: ₡" + totalPrice.toPlainString());
            lbl_comition.setText("Comisión: ₡" + commissionLong);
            lbl_iva.setText("IVA: ₡" + totalPrice.multiply(taxRate).setScale(0, RoundingMode.HALF_UP).longValue());
            lbl_paymentTotal.setText("Total: ₡" + totalWithExtrasLong);

            daysSelected.clear();
            tv_daysAvailable.refresh();
        }
    }

    private void loadRoomComboBox() {
        try {
            List<Room> rooms = RoomService.getAllRooms();
            cb_roomAvailable.getItems().clear();
            cb_roomAvailable.getItems().addAll(rooms);
        } catch (Exception e) {
            e.printStackTrace();
            AlertUtil.showWarning("ERROR", "No se pudieron cargar las salas desde el servidor.");
        }
    }

    private void loadMuseumComboBox() {
        try {
            List<Museum> museums = MuseumService.getAllMuseums();
            cb_museumAvailable.getItems().clear();
            cb_museumAvailable.getItems().addAll(museums);
        } catch (Exception e) {
            e.printStackTrace();
            AlertUtil.showWarning("ERROR", "No se pudieron cargar los museos desde el servidor.");
        }
    }

    private void loadCardComboBox() {
        try {

            List<Cards> cards = CardsService.getAllCards();

            cb_cardAvailable.getItems().clear();
            cb_cardAvailable.getItems().addAll(cards);

        } catch (Exception e) {
            e.printStackTrace();
            AlertUtil.showWarning("ERROR", "No se pudieron cargar las tarjetas desde el servidor.");
        }
    }

    private void loadDaysWeekData() {
        try {
            List<Roomentryprices> roomEntryPrices = RoomentrypricesService.getAllRoomsPrices();
            tv_daysAvailable.setItems(FXCollections.observableArrayList(roomEntryPrices));
        } catch (Exception e) {
            e.printStackTrace();
            AlertUtil.showWarning("ERROR", "No se pudieron cargar los precios desde el servidor.");
        }
    }

}
