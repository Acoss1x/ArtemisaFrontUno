package co.edu.unbosque.service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import com.google.gson.Gson;

import co.edu.unbosque.model.LinkValiosoDTO;


/**
 * Servicio encargado de realizar operaciones HTTP (CRUD) contra el backend
 * para la entidad {@link LinkValiosoDTO}.
 * <p>
 * Utiliza {@link HttpClient} para comunicarse con los endpoints REST y
 * {@link Gson} para (de)serializar los objetos.
 * </p>
 */
public class LinkValiosoService {

	/** Cliente HTTP configurado para las peticiones. */
    private static final HttpClient httpClient = HttpClient.newBuilder()
            .version(HttpClient.Version.HTTP_1_1)
            .connectTimeout(Duration.ofSeconds(5))
            .build();

    /**
     * Realiza una petición GET para obtener todos los links valiosos.
     *
     * @param url la URL del endpoint
     * @return lista de {@link LinkValiosoDTO}, o {@code null} si ocurre un error
     */
    public static List<LinkValiosoDTO> doGetAll(String url) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .header("Content-Type", "application/json")
                    .build();
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            LinkValiosoDTO[] array = new Gson().fromJson(response.body(), LinkValiosoDTO[].class);
            return Arrays.asList(array);
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Realiza una petición GET para obtener un link valioso por su ID.
     *
     * @param url la URL del endpoint con el ID
     * @return el {@link LinkValiosoDTO} si existe, o {@code null} si ocurre un error
     */
    public static LinkValiosoDTO doGetById(String url) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .header("Content-Type", "application/json")
                    .build();
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            return new Gson().fromJson(response.body(), LinkValiosoDTO.class);
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Envía una petición POST para crear un nuevo link valioso.
     *
     * @param url  la URL del endpoint
     * @param link el objeto {@link LinkValiosoDTO} a enviar
     * @return la respuesta con código HTTP y cuerpo
     */
    public static String doPost(String url, LinkValiosoDTO link) {
        try {
            String json = new Gson().toJson(link);
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .header("Content-Type", "application/json")
                    .build();
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            return response.statusCode() + " " + response.body();
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            return "500 Error interno";
        }
    }

    /**
     * Envía una petición PUT para actualizar un link valioso existente.
     *
     * @param url  la URL del endpoint con el ID
     * @param link el objeto {@link LinkValiosoDTO} con los datos actualizados
     * @return la respuesta con código HTTP y cuerpo
     */
    public static String doPut(String url, LinkValiosoDTO link) {
        try {
            String json = new Gson().toJson(link);
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .PUT(HttpRequest.BodyPublishers.ofString(json))
                    .header("Content-Type", "application/json")
                    .build();
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            return response.statusCode() + " " + response.body();
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            return "500 Error interno";
        }
    }

    /**
     * Envía una petición DELETE para eliminar un link valioso por su ID.
     *
     * @param url la URL del endpoint con el ID
     * @return la respuesta con código HTTP y cuerpo
     */
    public static String doDelete(String url) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .DELETE()
                    .header("Content-Type", "application/json")
                    .build();
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            return response.statusCode() + " " + response.body();
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            return "500 Error interno";
        }
    }
}

