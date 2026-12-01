package org.example;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLParameters;
import java.io.*;
import java.lang.reflect.Type;
import java.net.*;
import java.net.http.*;
import java.time.Duration;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

public class API {
    private static final String BASE_URI = "https://pokeapi.co/api/v2/";
    private static final HttpClient CLIENT = HttpClient.newHttpClient();

    public static Pokemon getPokemonByName(String name) {
        try {
            HttpRequest req = HttpRequest.newBuilder()
                    .GET()
                    .uri(new URI(BASE_URI + "pokemon/" + name))
                    .build();
            HttpResponse<String> response = CLIENT.send(req, HttpResponse.BodyHandlers.ofString());
            return new GsonBuilder().create()
                    .fromJson(response.body(), Pokemon.class);
        } catch (URISyntaxException | IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static Pokemon getPokemonById(int ID) {
        try {
            HttpRequest req = HttpRequest.newBuilder()
                    .GET()
                    .uri(new URI(BASE_URI + "pokemon/" + ID))
                    .build();
            HttpResponse<String> response = CLIENT.send(req, HttpResponse.BodyHandlers.ofString());
            return new GsonBuilder()
                    .create().fromJson(response.body(), Pokemon.class);
        } catch (URISyntaxException | InterruptedException | IOException e) {
            throw new RuntimeException(e);
        }
    }
}
