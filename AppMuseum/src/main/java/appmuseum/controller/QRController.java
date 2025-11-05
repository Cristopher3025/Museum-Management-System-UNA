package appmuseum.controller;

import appmuseum.client.Ticket;
import appmuseum.util.QRFileSaver;
import appmuseum.util.QRGenerator;
import com.google.zxing.WriterException;
import java.awt.image.BufferedImage;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.embed.swing.SwingFXUtils;
import javafx.stage.Stage;

public class QRController implements Initializable {

    @FXML
    private ImageView iv_qr;

    private BufferedImage qrImage;

    @Override
    public void initialize(URL url, ResourceBundle rb) {

    }

    public void setTicket(Ticket ticket) {
        String qrText = String.format(
                "Codigo: %s\nNombre cliente: %s\nMuseo: %s\nSala: %s\nDias a visitar: %s\nFecha de emision: %s\nPrecio total: %s\nCommision cobrada: %s",
                ticket.getCodeqr(),
                ticket.getCustomername(),
                ticket.getMuseumid().getMuseumname(),
                ticket.getRoomid().getRoomname(),
                ticket.getDatevisit(),
                ticket.getDatetovisit(),
                ticket.getPricetotalticket(),
                ticket.getComisioncalculatecard()
        );

        try {
            qrImage = QRGenerator.generateQRImage(qrText, 200, 200);
            Image fxImage = SwingFXUtils.toFXImage(qrImage, null);
            iv_qr.setImage(fxImage);
        } catch (WriterException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void saveQR(ActionEvent event) {
        Image qrImage = iv_qr.getImage();
        QRFileSaver.saveImage((Stage) iv_qr.getScene().getWindow(), qrImage);
    }

}
