package appmuseum.services;

import appmuseum.client.Ticketrooms;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class TicketroomsService {

    private static final String BASE_URL = "http://localhost:8080/api/ticketsrooms";
    private static final Gson gson = new Gson();

    public static List<Ticketrooms> getAllTicketsRooms() throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        Type listType = new TypeToken<List<Ticketrooms>>() {
        }.getType();
        return gson.fromJson(response.body(), listType);
    }

    public static void addTicketsRooms(Ticketrooms ticketsRooms) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        String json = gson.toJson(ticketsRooms);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .header("Content-Type", "application/json")
                .build();

        client.send(request, HttpResponse.BodyHandlers.ofString());
    }

    public static void updateTicketsRooms(Ticketrooms ticketsRooms) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        String json = gson.toJson(ticketsRooms);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/" + ticketsRooms.getTicketroomid()))
                .PUT(HttpRequest.BodyPublishers.ofString(json))
                .header("Content-Type", "application/json")
                .build();

        client.send(request, HttpResponse.BodyHandlers.ofString());
    }

    public static void deleteTicketsRooms(Long id) throws Exception {
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/" + id))
                .DELETE()
                .build();

        client.send(request, HttpResponse.BodyHandlers.ofString());
    }
}
