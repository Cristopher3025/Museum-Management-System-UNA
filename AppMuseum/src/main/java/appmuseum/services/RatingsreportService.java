package appmuseum.services;

import appmuseum.client.Ratingsreport;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class RatingsreportService {

    private static final String BASE_URL = "http://localhost:8080/api/ratingsreport";
    private static final Gson gson = new Gson();

    public static List<Ratingsreport> getAllRatingsReport() throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        Type listType = new TypeToken<List<Ratingsreport>>() {
        }.getType();
        return gson.fromJson(response.body(), listType);
    }

    public static void addRatingsReport(Ratingsreport rating) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        String json = gson.toJson(rating);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .header("Content-Type", "application/json")
                .build();

        client.send(request, HttpResponse.BodyHandlers.ofString());
    }

    public static void updateRatingsReport(Ratingsreport rating) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        String json = gson.toJson(rating);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/" + rating.getRatingreportid()))
                .PUT(HttpRequest.BodyPublishers.ofString(json))
                .header("Content-Type", "application/json")
                .build();

        client.send(request, HttpResponse.BodyHandlers.ofString());
    }

    public static void deleteRatingsReport(Long id) throws Exception {
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/" + id))
                .DELETE()
                .build();

        client.send(request, HttpResponse.BodyHandlers.ofString());
    }
}
