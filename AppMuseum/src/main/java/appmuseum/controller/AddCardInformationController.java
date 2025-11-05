package appmuseum.controller;

import appmuseum.client.Cards;
import appmuseum.services.CardsService;
import appmuseum.util.AlertUtil;
import com.jfoenix.controls.JFXTextField;
import io.github.palexdev.materialfx.controls.MFXComboBox;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.stage.Stage;

public class AddCardInformationController implements Initializable {

    @FXML
    private JFXTextField tf_cardName;
    @FXML
    private MFXComboBox<String> cb_typeCard;
    @FXML
    private JFXTextField tf_cardComition;
    private Cards cardToEdit;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cb_typeCard.getItems().addAll("CRÉDITO", "DÉBITO");
    }

    @FXML
    private void saveCardInformation(ActionEvent event) throws Exception {
        String cardName = tf_cardName.getText().trim();
        String cardComission = tf_cardComition.getText().trim();
        String selectedType = cb_typeCard.getSelectionModel().getSelectedItem();

        if (cardName.isEmpty() || cardComission.isEmpty() || selectedType == null || selectedType.isEmpty()) {

            AlertUtil.showConfirmation("Error", "Campos incompletos por favor completa todos los campos.");
            return;
        }
        double parseCardComission = Double.parseDouble(cardComission);
        try {
            if (parseCardComission < 0) {
                AlertUtil.showConfirmation("Error", "La comisión no puede ser negativa.");
                return;
            }
        } catch (NumberFormatException e) {

            AlertUtil.showConfirmation("Error", "La comisión debe ser un número válido.");
            return;
        }

        Cards cards = new Cards(cardName, selectedType, parseCardComission);

        if (cardToEdit == null) {
            CardsService.addCard(cards);

            AlertUtil.showConfirmation("Error", "Tarjeta guardada correctamente.");
        } else {
            cards.setCardid(cardToEdit.getCardid());
            CardsService.updateCard(cards);

            AlertUtil.showConfirmation("Error", "Tarjeta actualizada correctamente.");
        }

        closeWindow();
    }

    private void closeWindow() {
        Stage stage = (Stage) tf_cardName.getScene().getWindow();
        stage.close();
    }

    public void setCardToEdit(Cards card) {
        this.cardToEdit = card;

        tf_cardName.setText(card.getCardname());
        cb_typeCard.getSelectionModel().select(card.getCardtype());
        tf_cardComition.setText(String.valueOf(card.getCardcomision()));

    }

}
