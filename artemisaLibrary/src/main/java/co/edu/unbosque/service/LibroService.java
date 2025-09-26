package co.edu.unbosque.service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;

import com.google.gson.Gson;

import co.edu.unbosque.model.LibroDTO;

/**
 * Servicio encargado de realizar operaciones HTTP (CRUD) contra el backend
 * para la entidad {@link LibroDTO}.
 * <p>
 * Utiliza {@link HttpClient} para consumir los endpoints REST y {@link Gson}
 * para (de)serializar objetos de tipo {@link LibroDTO}.
 * </p>
 */
public class LibroService {
	/** Cliente HTTP configurado para las peticiones. */
    private static final HttpClient httpClient = HttpClient.newBuilder()
            .version(HttpClient.Version.HTTP_1_1)
            .connectTimeout(Duration.ofSeconds(5))
            .build();
    /**
     * Envía una petición HTTP POST al backend para crear un nuevo libro.
     *
     * @param url  la URL del endpoint
     * @param json el cuerpo en formato JSON a enviar
     * @return la respuesta con código HTTP y cuerpo separado por salto de línea
     */
    public static String doPost(String url, String json) {
        HttpRequest request = HttpRequest.newBuilder()
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .uri(URI.create(url))
                .setHeader("User-Agent", "Java 11 HttpClient Bot")
                .header("Content-Type", "application/json")
                .build();

        HttpResponse<String> response = null;
        try {
            response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (InterruptedException | IOException e) {
            e.printStackTrace();
        }
        return response.statusCode() + "\n" + response.body();
    }
    /**
     * Realiza una petición GET para obtener un libro por su ID.
     *
     * @param url la URL del endpoint con el ID del libro
     * @return el {@link LibroDTO} si se encuentra, o {@code null} si no existe
     */
    public static LibroDTO doGetById(String url) {
        HttpRequest request = HttpRequest.newBuilder()
                .GET()
                .uri(URI.create(url))
                .setHeader("User-Agent", "Java 11 HttpClient Bot")
                .header("Content-Type", "application/json")
                .build();

        HttpResponse<String> response = null;
        try {
            response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (InterruptedException | IOException e) {
            e.printStackTrace();
        }
        if (response.statusCode() == 200) {
            Gson g = new Gson();
            return g.fromJson(response.body(), LibroDTO.class);
        }
        return null;
    }
    /**
     * Realiza una petición GET para obtener todos los libros registrados.
     *
     * @param url la URL del endpoint
     * @return lista de {@link LibroDTO}, o lista vacía si ocurre un error
     */
    public static ArrayList<LibroDTO> doGetAll(String url) {
        HttpRequest request = HttpRequest.newBuilder()
                .GET()
                .uri(URI.create(url))
                .setHeader("User-Agent", "Java 11 HttpClient Bot")
                .header("Content-Type", "application/json")
                .build();

        HttpResponse<String> response = null;
        try {
            response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (InterruptedException | IOException e) {
            e.printStackTrace();
        }
        String json = response.body();
        Gson g = new Gson();
        LibroDTO[] temps = g.fromJson(json, LibroDTO[].class);
        return new ArrayList<>(Arrays.asList(temps));
    }
    /**
     * Envía una petición PUT para actualizar un libro.
     *
     * @param url  la URL del endpoint con el ID del libro
     * @param json el cuerpo en formato JSON con los cambios
     * @return la respuesta con código HTTP y cuerpo separado por salto de línea
     */
    public static String doPut(String url, String json) {
        HttpRequest request = HttpRequest.newBuilder()
                .PUT(HttpRequest.BodyPublishers.ofString(json))
                .uri(URI.create(url))
                .setHeader("User-Agent", "Java 11 HttpClient Bot")
                .header("Content-Type", "application/json")
                .build();

        HttpResponse<String> response = null;
        try {
            response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (InterruptedException | IOException e) {
            e.printStackTrace();
        }
        return response.statusCode() + "\n" + response.body();
    }

    /**
     * Envía una petición DELETE para eliminar un libro.
     *
     * @param url la URL del endpoint con el ID del libro
     * @return la respuesta con código HTTP y cuerpo separado por salto de línea
     */
    public static String doDelete(String url) {
        HttpRequest request = HttpRequest.newBuilder()
                .DELETE()
                .uri(URI.create(url))
                .setHeader("User-Agent", "Java 11 HttpClient Bot")
                .build();

        HttpResponse<String> response = null;
        try {
            response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (InterruptedException | IOException e) {
            e.printStackTrace();
        }
        return response.statusCode() + "\n" + response.body();
    }
}

