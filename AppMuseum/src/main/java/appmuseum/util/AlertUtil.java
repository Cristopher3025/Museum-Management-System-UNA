
package appmuseum.util;

import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;


public class AlertUtil {
    public static void showInfo(String title, String message) {
        showAlert(Alert.AlertType.INFORMATION, title, message);
    }

    public static void showError(String title, String message) {
        showAlert(Alert.AlertType.ERROR, title, message);
    }

    public static void showWarning(String title, String message) {
        showAlert(Alert.AlertType.WARNING, title, message);
    }

    public static boolean showConfirmation(String title, String message) {
        final boolean[] result = {false};
        Runnable dialogTask = () -> {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle(title);
            alert.setHeaderText(null);
            alert.setContentText(message);
            result[0] = alert.showAndWait().filter(response -> response == ButtonType.OK).isPresent();
        };

        if (Platform.isFxApplicationThread()) {
            dialogTask.run();
        } else {
            Platform.runLater(dialogTask);
        }

        return result[0]; 
    }

    private static void showAlert(Alert.AlertType type, String title, String message) {
        Runnable dialogTask = () -> {
            Alert alert = new Alert(type);
            alert.setTitle(title);
            alert.setHeaderText(null);
            alert.setContentText(message);
            alert.showAndWait();
        };

        if (Platform.isFxApplicationThread()) {
            dialogTask.run();
        } else {
            Platform.runLater(dialogTask);
        }
    }
}
