package appmuseum.services;

import appmuseum.client.Roomentryprices;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class RoomentrypricesService {

    private static final String BASE_URL = "http://localhost:8080/api/prices";
    private static final Gson gson = new Gson();

    public static List<Roomentryprices> getAllRoomsPrices() throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        Type listType = new TypeToken<List<Roomentryprices>>() {
        }.getType();
        return gson.fromJson(response.body(), listType);
    }

    public static void addRoomsPrices(Roomentryprices roomEntryPrices) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        String json = gson.toJson(roomEntryPrices);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .header("Content-Type", "application/json")
                .build();

        client.send(request, HttpResponse.BodyHandlers.ofString());
    }

    public static void updateRoomsPrices(Roomentryprices roomEntryPrices) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        String json = gson.toJson(roomEntryPrices);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/" + roomEntryPrices.getRoomentrypriceid()))
                .PUT(HttpRequest.BodyPublishers.ofString(json))
                .header("Content-Type", "application/json")
                .build();

        client.send(request, HttpResponse.BodyHandlers.ofString());
    }

    public static void deleteRoomPrice(Long id) throws Exception {
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/" + id))
                .DELETE()
                .build();

        client.send(request, HttpResponse.BodyHandlers.ofString());
    }
}
