package appmuseum.services;

import appmuseum.client.Reviewsrooms;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class ReviewsroomsService {

    private static final String BASE_URL = "http://localhost:8080/api/reviewsrooms";
    private static final Gson gson = new Gson();

    public static List<Reviewsrooms> getAllReviewRooms() throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        Type listType = new TypeToken<List<Reviewsrooms>>() {
        }.getType();
        return gson.fromJson(response.body(), listType);
    }

    public static void addReviewRoom(Reviewsrooms review) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        String json = gson.toJson(review);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .header("Content-Type", "application/json")
                .build();

        client.send(request, HttpResponse.BodyHandlers.ofString());
    }

    public static void updateReviewRooms(Reviewsrooms review) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        String json = gson.toJson(review);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/" + review.getReviewromid()))
                .PUT(HttpRequest.BodyPublishers.ofString(json))
                .header("Content-Type", "application/json")
                .build();

        client.send(request, HttpResponse.BodyHandlers.ofString());
    }

    public static void deleteReviewRooms(Long id) throws Exception {
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/" + id))
                .DELETE()
                .build();

        client.send(request, HttpResponse.BodyHandlers.ofString());
    }
}
