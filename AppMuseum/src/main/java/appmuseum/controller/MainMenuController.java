package appmuseum.controller;

import com.jfoenix.controls.JFXButton;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;

public class MainMenuController implements Initializable {

    @FXML
    private AnchorPane apn_main;
    @FXML
    private JFXButton btn_showMuseum;
    @FXML
    private JFXButton btn_showRooms;
    @FXML
    private JFXButton btn_showCollections;
    @FXML
    private JFXButton btn_showSpecies;
    @FXML
    private JFXButton btn_showThemes;
    @FXML
    private JFXButton btn_showPrices;
    @FXML
    private JFXButton btn_showCommissions;
    @FXML
    private JFXButton btn_entryAuthorization;
    @FXML
    private JFXButton btn_showTicketsSales;
    @FXML
    private JFXButton btn_rateEntry;
    @FXML
    private JFXButton btn_reportCommissions;
    @FXML
    private JFXButton btn_roomEvaluation;

    @FXML
    private void showMuseum(ActionEvent event) throws IOException {
        AnchorPane anchorPane = FXMLLoader.load(getClass().getResource("MuseumInformation.fxml"));
        apn_main.getChildren().setAll(anchorPane);
    }

    @FXML
    private void showRooms(ActionEvent event) throws IOException {
        AnchorPane anchorPane = FXMLLoader.load(getClass().getResource("RoomsInformation.fxml"));
        apn_main.getChildren().setAll(anchorPane);
    }

    @FXML
    private void showCollections(ActionEvent event) throws IOException {
        AnchorPane anchorPane = FXMLLoader.load(getClass().getResource("CollectionInformation.fxml"));
        apn_main.getChildren().setAll(anchorPane);
    }

    @FXML
    private void showSpecies(ActionEvent event) throws IOException {
        AnchorPane anchorPane = FXMLLoader.load(getClass().getResource("SpeciesInformation.fxml"));
        apn_main.getChildren().setAll(anchorPane);
    }

    @FXML
    private void showThemes(ActionEvent event) throws IOException {
        AnchorPane anchorPane = FXMLLoader.load(getClass().getResource("ThemesInformation.fxml"));
        apn_main.getChildren().setAll(anchorPane);
    }

    @FXML
    private void showPrices(ActionEvent event) throws IOException {
        AnchorPane anchorPane = FXMLLoader.load(getClass().getResource("PricesInformation.fxml"));
        apn_main.getChildren().setAll(anchorPane);
    }

    @FXML
    private void showCommissions(ActionEvent event) throws IOException {
        AnchorPane anchorPane = FXMLLoader.load(getClass().getResource("CardInformation.fxml"));
        apn_main.getChildren().setAll(anchorPane);
    }

    @FXML
    private void showEntryAuthorization(ActionEvent event) throws IOException {
        AnchorPane anchorPane = FXMLLoader.load(getClass().getResource("ValidateQR.fxml"));
        apn_main.getChildren().setAll(anchorPane);
    }

    @FXML
    private void showTicketSales(ActionEvent event) throws IOException {
        AnchorPane anchorPane = FXMLLoader.load(getClass().getResource("SaleTickets.fxml"));
        apn_main.getChildren().setAll(anchorPane);
    }

    @FXML
    private void showrateEntry(ActionEvent event) throws IOException {
        AnchorPane anchorPane = FXMLLoader.load(getClass().getResource("RateRooms.fxml"));
        apn_main.getChildren().setAll(anchorPane);
    }

    @FXML
    private void showReportCommissions(ActionEvent event) throws IOException {
        AnchorPane anchorPane = FXMLLoader.load(getClass().getResource("ReportComissionsInformation.fxml"));
        apn_main.getChildren().setAll(anchorPane);
    }

    @FXML
    private void showRoomEvaluation(ActionEvent event) throws IOException {
        AnchorPane anchorPane = FXMLLoader.load(getClass().getResource("RoomEvaluationInformation.fxml"));
        apn_main.getChildren().setAll(anchorPane);
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {

    }

}
