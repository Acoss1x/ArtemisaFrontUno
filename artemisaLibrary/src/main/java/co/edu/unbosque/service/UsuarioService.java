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

import co.edu.unbosque.model.UsuarioDTO;

/**
 * Servicio encargado de consumir los endpoints REST relacionados con
 * {@link UsuarioDTO}.
 * <p>
 * Permite realizar operaciones CRUD a través de peticiones HTTP usando
 * {@link HttpClient} y maneja la serialización/deserialización con {@link Gson}.
 * </p>
 */
public class UsuarioService {
	/** Cliente HTTP reutilizable para todas las operaciones. */
    private static final HttpClient httpClient = HttpClient.newBuilder()
            .version(HttpClient.Version.HTTP_1_1)
            .connectTimeout(Duration.ofSeconds(5))
            .build();
    /**
     * Envía una petición POST para crear un usuario o realizar login en el backend.
     *
     * @param url  la URL del endpoint
     * @param json objeto {@link UsuarioDTO} en formato JSON
     * @return el cuerpo de la respuesta en caso de éxito
     * @throws RuntimeException si ocurre un error de red o un código HTTP no exitoso
     */
    public static String doPost(String url, String json) {
    	HttpRequest request = HttpRequest.newBuilder()
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .uri(URI.create(url))
                .header("User-Agent", "Java 11 HttpClient Bot")
                .header("Content-Type", "application/json")
                .build();

        try {
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

         
            if (response.statusCode() >= 200 && response.statusCode() < 300) {
                return response.body(); 
            } else {
                throw new RuntimeException("Error HTTP " + response.statusCode() + ": " + response.body());
            }
        } catch (InterruptedException | IOException e) {
            throw new RuntimeException("Error en POST: " + e.getMessage(), e);
        }
    }

    /**
     * Realiza una petición GET para obtener todos los usuarios.
     *
     * @param url la URL del endpoint
     * @return lista de {@link UsuarioDTO}, o una lista vacía en caso de error
     */
    public static ArrayList<UsuarioDTO> doGetAll(String url) {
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
        UsuarioDTO[] usuarios = g.fromJson(json, UsuarioDTO[].class);
        return new ArrayList<>(Arrays.asList(usuarios));
    }

    /**
     * Realiza una petición GET para obtener un usuario por ID.
     *
     * @param url la URL del endpoint con el ID
     * @return el {@link UsuarioDTO} encontrado, o {@code null} si no existe
     */
    public static UsuarioDTO doGetById(String url) {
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
            return g.fromJson(response.body(), UsuarioDTO.class);
        }
        return null;
    }
    /**
     * Envía una petición PUT para actualizar un usuario.
     *
     * @param url  la URL del endpoint con el ID del usuario
     * @param json objeto {@link UsuarioDTO} en formato JSON con los cambios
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
     * Envía una petición DELETE para eliminar un usuario.
     *
     * @param url la URL del endpoint con el ID del usuario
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

