package appmuseum.util;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.LuminanceSource;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.Result;
import com.google.zxing.client.j2se.BufferedImageLuminanceSource;
import com.google.zxing.common.HybridBinarizer;
import javafx.embed.swing.SwingFXUtils;
import javafx.scene.image.Image;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class QRFileSaver {

    public static void saveImage(Stage ownerStage, Image fxImage) {
        BufferedImage bufferedImage = SwingFXUtils.fromFXImage(fxImage, null);
        saveBufferedImage(ownerStage, bufferedImage);
    }

    public static void saveBufferedImage(Stage ownerStage, BufferedImage bufferedImage) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Guardar QR como imagen");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Imagen PNG", "*.png")
        );
        fileChooser.setInitialFileName("ticket-qr.png");

        File file = fileChooser.showSaveDialog(ownerStage);
        if (file != null) {
            try {
                ImageIO.write(bufferedImage, "png", file);
                System.out.println("QR guardado en: " + file.getAbsolutePath());
            } catch (IOException e) {
                e.printStackTrace();
                System.out.println("Error al guardar la imagen QR.");
            }
        }
    }

    public static String decodeQRCode(File qrCodeimage) throws Exception {
        BufferedImage bufferedImage = ImageIO.read(qrCodeimage);
        LuminanceSource source = new BufferedImageLuminanceSource(bufferedImage);
        BinaryBitmap bitmap = new BinaryBitmap(new HybridBinarizer(source));
        Result result = new MultiFormatReader().decode(bitmap);
        return result.getText();
    }
}
