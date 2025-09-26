package co.edu.unbosque.service;

import java.io.IOException;

import java.net.URI;

import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;


import co.edu.unbosque.model.TemaDTO;


import com.google.gson.Gson;

/**
 * Servicio encargado de realizar operaciones HTTP (CRUD) contra el backend
 * para la entidad {@link TemaDTO}.
 * <p>
 * Utiliza {@link HttpClient} para las peticiones REST y {@link Gson} para la
 * (de)serialización de objetos JSON.
 * </p>
 */
public class TemaService {
	
	/** Cliente HTTP reutilizable para todas las peticiones. */
	private static final HttpClient httpClient = HttpClient.newBuilder()
            .version(HttpClient.Version.HTTP_1_1)
            .connectTimeout(Duration.ofSeconds(5))
            .build();

	/**
     * Envía una petición POST para crear un nuevo tema en el backend.
     *
     * @param url  la URL del endpoint
     * @param json el objeto {@link TemaDTO} en formato JSON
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
     * Realiza una petición GET para obtener un tema por su ID.
     *
     * @param url la URL del endpoint con el ID
     * @return el {@link TemaDTO} encontrado, o {@code null} si no existe
     */
    public static TemaDTO doGetById(String url) {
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
            return g.fromJson(response.body(), TemaDTO.class);
        }
        return null;
    }

    /**
     * Realiza una petición GET para obtener todos los temas disponibles.
     *
     * @param url la URL del endpoint
     * @return lista de {@link TemaDTO}, o una lista vacía en caso de error
     */
    public static ArrayList<TemaDTO> doGetAll(String url) {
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
        TemaDTO[] temps = g.fromJson(json, TemaDTO[].class);
        return new ArrayList<>(Arrays.asList(temps));
    }

    /**
     * Envía una petición PUT para actualizar un tema existente.
     *
     * @param url  la URL del endpoint con el ID del tema
     * @param json el objeto {@link TemaDTO} en formato JSON con los cambios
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
     * Envía una petición DELETE para eliminar un tema por ID.
     *
     * @param url la URL del endpoint con el ID del tema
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
