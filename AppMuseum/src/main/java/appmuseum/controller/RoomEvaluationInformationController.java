package appmuseum.controller;

import appmuseum.client.Reviewsrooms;
import appmuseum.client.Room;
import appmuseum.services.ReviewsroomsService;
import java.net.URL;
import java.util.*;
import java.util.stream.Collectors;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextArea;

public class RoomEvaluationInformationController implements Initializable {

    @FXML
    private TextArea ta_roomRatings;

    @Override
    public void initialize(URL url, ResourceBundle rb) {

    }

    @FXML
    private void showTopAndBottomRooms(ActionEvent event) {
        try {
            List<Reviewsrooms> allReviews = ReviewsroomsService.getAllReviewRooms();

            Map<Room, Double> roomAverageMap = allReviews.stream()
                    .collect(Collectors.groupingBy(
                            Reviewsrooms::getRoomid,
                            Collectors.averagingDouble(r -> r.getReview())
                    ));

            List<Map.Entry<Room, Double>> sortedDesc = roomAverageMap.entrySet().stream()
                    .sorted(Map.Entry.<Room, Double>comparingByValue().reversed())
                    .collect(Collectors.toList());

            List<Map.Entry<Room, Double>> sortedAsc = roomAverageMap.entrySet().stream()
                    .sorted(Map.Entry.comparingByValue())
                    .collect(Collectors.toList());

            StringBuilder sb = new StringBuilder();

            sb.append("Mejores 3 Salas (promedio > 4):\n");
            sortedDesc.stream()
                    .filter(e -> e.getValue() > 4.0)
                    .limit(3)
                    .forEach(e -> sb.append("• ").append(e.getKey().getRoomname())
                    .append(" - Promedio: ").append(String.format("%.2f", e.getValue()))
                    .append("⭐ - ").append(clasificarSala(e.getValue())).append("\n"));

            sb.append("\nPeores 10 Salas (promedio < 3):\n");
            sortedAsc.stream()
                    .filter(e -> e.getValue() < 3.0)
                    .limit(10)
                    .forEach(e -> sb.append("• ").append(e.getKey().getRoomname())
                    .append(" - Promedio: ").append(String.format("%.2f", e.getValue()))
                    .append("⭐ - ").append(clasificarSala(e.getValue())).append("\n"));

            ta_roomRatings.setText(sb.toString());

        } catch (Exception ex) {
            ex.printStackTrace();
            ta_roomRatings.setText("Error al obtener las valoraciones de salas.");
        }
    }

    private String clasificarSala(Double promedio) {
        if (promedio > 4.0) {
            return "Buena";
        } else if (promedio < 3.0) {
            return "Mala";
        } else {
            return "Media";
        }
    }
}
