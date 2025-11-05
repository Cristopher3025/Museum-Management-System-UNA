package appmuseum.services;

import appmuseum.client.Cards;
import appmuseum.client.Ticket;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Date;
import java.util.List;

public class TicketService {

    private static final String BASE_URL = "http://localhost:8080/api/tickets";
    private static final Gson gson = new GsonBuilder()
            .setDateFormat("yyyy-MM-dd")
            .create();

    public static List<Ticket> getAllTickets() throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        Type listType = new TypeToken<List<Ticket>>() {
        }.getType();
        return gson.fromJson(response.body(), listType);
    }

    public static void addTickets(Ticket tickets) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        String json = gson.toJson(tickets);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .header("Content-Type", "application/json")
                .build();

        client.send(request, HttpResponse.BodyHandlers.ofString());
    }

    public static void updateTickets(Ticket tickets) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        String json = gson.toJson(tickets);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/" + tickets.getTicketid()))
                .PUT(HttpRequest.BodyPublishers.ofString(json))
                .header("Content-Type", "application/json")
                .build();

        client.send(request, HttpResponse.BodyHandlers.ofString());
    }

    public static void deleteTickets(Long id) throws Exception {
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/" + id))
                .DELETE()
                .build();

        client.send(request, HttpResponse.BodyHandlers.ofString());
    }

    public static BigDecimal getSumCommissionByDateAndCard(Date startDate, Date endDate, Cards selectedCard) throws Exception {
        HttpClient client = HttpClient.newHttpClient();

        String start = new java.sql.Date(startDate.getTime()).toString();
        String end = new java.sql.Date(endDate.getTime()).toString();
        Long cardId = selectedCard.getCardid();

        String url = String.format("http://localhost:8080/api/tickets/commission-sum?start=%s&end=%s&cardId=%d", start, end, cardId);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        String body = response.body();

        try {
            return new BigDecimal(body);
        } catch (NumberFormatException e) {
            return BigDecimal.ZERO;
        }

    }

    public static Ticket findTicketByQR(String code) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/byQR/" + code))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() == 200) {
            return gson.fromJson(response.body(), Ticket.class);
        }
        return null;
    }

}
