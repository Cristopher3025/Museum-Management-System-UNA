package appmuseum.services;

import appmuseum.client.Cards;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;
import java.util.List;

/**
 * Servicio para conectarse con el endpoint REST /api/cards del servidor.
 * Permite listar, agregar, editar y eliminar tarjetas.
 */
public class CardsService {

    private static final String BASE_URL = "http://localhost:8080/api/cards";
    private static final Gson gson = new Gson();

    // ------------------------------------------------------------------------
    // 🔹 1. Obtener todas las tarjetas
    // ------------------------------------------------------------------------
    public static List<Cards> getAllCards() throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        Type listType = new TypeToken<List<Cards>>(){}.getType();
        return gson.fromJson(response.body(), listType);
    }

    // ------------------------------------------------------------------------
    // 🔹 2. Agregar una nueva tarjeta
    // ------------------------------------------------------------------------
    public static void addCard(Cards card) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        String json = gson.toJson(card);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .header("Content-Type", "application/json")
                .POST(BodyPublishers.ofString(json))
                .build();

        client.send(request, HttpResponse.BodyHandlers.ofString());
    }

    // ------------------------------------------------------------------------
    // 🔹 3. Actualizar una tarjeta existente
    // ------------------------------------------------------------------------
    public static void updateCard(Cards card) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        String json = gson.toJson(card);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/" + card.getCardid()))
                .header("Content-Type", "application/json")
                .PUT(BodyPublishers.ofString(json))
                .build();

        client.send(request, HttpResponse.BodyHandlers.ofString());
    }

    // ------------------------------------------------------------------------
    // 🔹 4. Eliminar una tarjeta por ID
    // ------------------------------------------------------------------------
    public static void deleteCard(Long id) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/" + id))
                .DELETE()
                .build();

        client.send(request, HttpResponse.BodyHandlers.ofString());
    }
}
