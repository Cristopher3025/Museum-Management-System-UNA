package appmuseum.controller;

import appmuseum.client.Reviewsrooms;
import appmuseum.client.Room;
import appmuseum.client.Ticket;
import appmuseum.services.ReviewsroomsService;
import appmuseum.services.TicketService;
import appmuseum.util.AlertUtil;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.LuminanceSource;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.client.j2se.BufferedImageLuminanceSource;
import com.google.zxing.common.HybridBinarizer;
import io.github.palexdev.materialfx.controls.MFXButton;
import java.awt.image.BufferedImage;
import java.io.File;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import javax.imageio.ImageIO;

/**
 * FXML Controller class
 *
 * @author Justin PC
 */
public class RateRoomsController implements Initializable {

    @FXML
    private ImageView iv_qrTicket;
    @FXML
    private TextArea ta_ticketInformation;
    @FXML
    private TextArea ta_observationRoom;
    @FXML
    private MFXButton star1;
    @FXML
    private MFXButton star2;
    @FXML
    private MFXButton star3;
    @FXML
    private MFXButton star4;
    @FXML
    private MFXButton star5;

    private final int STAR_COUNT = 5;
    private MFXButton[] stars;
    private int rating = 0;

    private final String filledPath = "/Images/estrella_llena.png";
    private final String emptyPath = "/Images/estrella_vacia.png";

    private Ticket currentTicket;
    private Room currentRoom;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        stars = new MFXButton[]{star1, star2, star3, star4, star5};
        updateStars(0);

        for (int i = 0; i < STAR_COUNT; i++) {
            final int index = i + 1;
            stars[i].setOnAction(e -> {
                rating = index;
                updateStars(rating);
            });
        }
    }

    private void updateStars(int selectedRating) {
        for (int i = 0; i < STAR_COUNT; i++) {
            Image img = new Image(getClass().getResourceAsStream(i < selectedRating ? filledPath : emptyPath));
            ImageView icon = new ImageView(img);
            icon.setFitWidth(24);
            icon.setFitHeight(24);
            stars[i].setGraphic(icon);
        }
    }

    @FXML
    private void loadQR(ActionEvent event) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Seleccionar imagen QR");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Imágenes", "*.png", "*.jpg", "*.jpeg")
        );
        File selectedFile = fileChooser.showOpenDialog(ta_ticketInformation.getScene().getWindow());
        if (selectedFile != null) {
            try {
                BufferedImage bufferedImage = ImageIO.read(selectedFile);

                if (bufferedImage == null) {
                    AlertUtil.showError("Error", "No se pudo leer la imagen seleccionada.");
                    return;
                }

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
                    AlertUtil.showError("Error", "No se pudo extraer el código del QR.");
                    return;
                }

                try {
                    currentTicket = TicketService.findTicketByQR(extractedCode);
                } catch (Exception e) {
                    AlertUtil.showError("Error", "Error al consultar el ticket en el servidor.");
                    e.printStackTrace();
                    return;
                }

                if (currentTicket == null) {
                    AlertUtil.showError("Error", "Ticket no encontrado.");
                    return;
                }

                currentRoom = currentTicket.getRoomid();
                if (currentRoom == null || currentTicket.getMuseumid() == null) {
                    AlertUtil.showError("Error", "El ticket no tiene asignada sala o museo.");
                    return;
                }

                
                ta_ticketInformation.setText(
                        "Cliente: " + currentTicket.getCustomername() + "\n"
                        + "Museo: " + currentTicket.getMuseumid().getMuseumname() + "\n"
                        + "Sala: " + currentRoom.getRoomname() + "\n"
                        + "Fecha visita: " + currentTicket.getDatetovisit() + "\n"
                        + "Días: " + currentTicket.getDatevisit()
                );

            } catch (NotFoundException e) {
                AlertUtil.showError("Error", "No se encontró un código QR en la imagen.");
            } catch (Exception e) {
                AlertUtil.showError("Error", "Error al leer el QR:");
                e.printStackTrace();
            }
        }
    }

    @FXML
    private void addReview(ActionEvent event) {
        if (rating == 0) {
            AlertUtil.showWarning("Error", "Por favor seleccione una calificación antes de enviar.");
            return;
        }

        if (currentRoom == null || currentTicket == null) {
            AlertUtil.showWarning("Error", "Cargue primero un ticket válido mediante el QR.");
            return;
        }

        try {

            var reviews = ReviewsroomsService.getAllReviewRooms();
            boolean alreadyReviewed = reviews.stream()
                    .anyMatch(r -> r.getRoomid() != null
                    && r.getRoomid().getRoomid().equals(currentRoom.getRoomid()));

            if (alreadyReviewed) {
                AlertUtil.showWarning("Aviso", "Este ticket ya fue valorado para esta sala.");
                return;
            }

            String comentario = ta_observationRoom.getText();
            String fechaActual = java.time.LocalDate.now().toString();

            Reviewsrooms review = new Reviewsrooms(
                    Long.valueOf(rating),
                    comentario,
                    fechaActual,
                    currentRoom
            );

            ReviewsroomsService.addReviewRoom(review);
            AlertUtil.showInfo("Éxito", "Valoración registrada con " + rating + " estrellas.\nGracias por tu opinión.");
            ta_observationRoom.clear();
            updateStars(0);
            rating = 0;

        } catch (Exception e) {
            e.printStackTrace();
            AlertUtil.showError("Error", "No se pudo registrar la valoración. Intente nuevamente.");
        }
    }

}
