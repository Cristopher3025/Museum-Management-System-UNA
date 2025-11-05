package appmuseum.controller;

import appmuseum.client.Ticket;
import appmuseum.client.Validationticket;
import appmuseum.services.TicketService;
import appmuseum.services.ValidationticketService;
import appmuseum.util.AlertUtil;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.LuminanceSource;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.client.j2se.BufferedImageLuminanceSource;
import com.google.zxing.common.HybridBinarizer;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;
import javafx.embed.swing.SwingFXUtils;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javax.imageio.ImageIO;

/**
 * FXML Controller class
 *
 * @author Justin PC
 */
public class ValidateQRController implements Initializable {

    @FXML
    private ImageView img_qrPreview;
    @FXML
    private TextArea txt_decodedQR;
    private BufferedImage bufferedImage;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }

    @FXML
    private void loadQR(ActionEvent event) throws IOException {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Seleccionar QR");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Imágenes", "*.png", "*.jpg", "*.jpeg")
        );
        File selectedFile = fileChooser.showOpenDialog(new Stage());

        if (selectedFile != null) {
            bufferedImage = ImageIO.read(selectedFile);
            Image fxImage = SwingFXUtils.toFXImage(bufferedImage, null);
            img_qrPreview.setImage(fxImage);
        }
    }

    @FXML
    private void validateQR(ActionEvent event) {
        if (bufferedImage == null) {
            AlertUtil.showWarning("Error", "Debe cargar un QR primero");
            return;
        }

        try {

            LuminanceSource source = new BufferedImageLuminanceSource(bufferedImage);
            BinaryBitmap bitmap = new BinaryBitmap(new HybridBinarizer(source));
            Result result = new MultiFormatReader().decode(bitmap);
            String qrContent = result.getText();

            String extractedCode = null;
            for (String line : qrContent.split("\n")) {
                if (line.startsWith("Codigo:")) {
                    extractedCode = line.replace("Codigo:", "").trim();
                    break;
                }
            }

            if (extractedCode == null || extractedCode.isEmpty()) {
                txt_decodedQR.setText("No se pudo extraer el código del QR.");
                return;
            }

            Ticket ticket = TicketService.findTicketByQR(extractedCode);
            if (ticket == null) {
                AlertUtil.showError("Error", "Ticket no encontrado.");
                return;
            }

            List<Validationticket> validations = ValidationticketService.getAllValidationTickets();
            boolean alreadyValidated = validations.stream()
                    .anyMatch(v
                            -> v.getTicketid() != null
                    && v.getTicketid().getTicketid().equals(ticket.getTicketid())
                    );

            if (alreadyValidated) {
                txt_decodedQR.setText(
                        "⚠️ Este ticket ya fue validado previamente.\n\n"
                        + "Código: " + ticket.getCodeqr() + "\n"
                        + "Cliente: " + ticket.getCustomername() + "\n"
                        + "Museo: " + ticket.getMuseumid().getMuseumname() + "\n"
                        + "Sala: " + ticket.getRoomid().getRoomname() + "\n"
                        + "Fecha: " + ticket.getDatetovisit()
                );
            } else {
                Validationticket v = new Validationticket();
                v.setTicketid(ticket);
                v.setRoomid(ticket.getRoomid());
                v.setValidation("AUTHORIZED");
                v.setDatevalidationticket(new Date());

                ValidationticketService.addValidationTickets(v);

                txt_decodedQR.setText(
                        "Ticket validado exitosamente.\n\n"
                        + "Código: " + ticket.getCodeqr() + "\n"
                        + "Cliente: " + ticket.getCustomername() + "\n"
                        + "Museo: " + ticket.getMuseumid().getMuseumname() + "\n"
                        + "Sala: " + ticket.getRoomid().getRoomname() + "\n"
                        + "Fecha: " + ticket.getDatetovisit()
                );
            }

        } catch (NotFoundException e) {
            AlertUtil.showError("Error", "No se encontró un código QR en la imagen.");
        } catch (Exception ex) {
            AlertUtil.showError("Error", "Error durante la validación");
            ex.printStackTrace();
        }
    }

}
