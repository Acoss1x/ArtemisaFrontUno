package co.edu.unbosque.service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;

import com.google.gson.*;

import co.edu.unbosque.model.EventoDTO;

/**
 * Servicio encargado de realizar operaciones HTTP (CRUD) contra el backend
 * para la entidad {@link EventoDTO}. 
 * <p>
 * Utiliza {@link HttpClient} para consumir los endpoints REST y {@link Gson}
 * con adaptadores personalizados para manejar conversiones de {@link LocalDateTime}.
 * </p>
 */
public class EventoService {
	 /** Cliente HTTP configurado para las peticiones. */
    private static final HttpClient httpClient = HttpClient.newBuilder()
            .version(HttpClient.Version.HTTP_1_1)
            .connectTimeout(Duration.ofSeconds(5))
            .build();
    /** Formateador de fechas en formato ISO estándar. */
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_DATE_TIME;
    /** Instancia de Gson configurada con (de)serializadores para LocalDateTime. */
    private static final Gson gson = new GsonBuilder()
            .registerTypeAdapter(LocalDateTime.class, new JsonDeserializer<LocalDateTime>() {
                @Override
                public LocalDateTime deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context)
                        throws JsonParseException {
                    return LocalDateTime.parse(json.getAsString(), FORMATTER);
                }
            })
            .registerTypeAdapter(LocalDateTime.class, new JsonSerializer<LocalDateTime>() {
                @Override
                public JsonElement serialize(LocalDateTime src, Type typeOfSrc, JsonSerializationContext context) {
                    return new JsonPrimitive(FORMATTER.format(src));
                }
            })
            .create();
    /**
     * Envía una petición HTTP POST al backend para crear un nuevo evento.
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
        
   

        try {
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            return response.statusCode() + "\n" + response.body();
        } catch (InterruptedException | IOException e) {
            e.printStackTrace();
            return "500\nError en doPost";
        }
    }
    /**
     * Realiza una petición GET para obtener un evento por su ID.
     *
     * @param url la URL del endpoint con el ID del evento
     * @return el {@link EventoDTO} si se encuentra, o {@code null} si no existe
     */
    public static EventoDTO doGetById(String url) {
        HttpRequest request = HttpRequest.newBuilder()
                .GET()
                .uri(URI.create(url))
                .setHeader("User-Agent", "Java 11 HttpClient Bot")
                .header("Content-Type", "application/json")
                .build();

        try {
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == 200) {
                return gson.fromJson(response.body(), EventoDTO.class);
            }
        } catch (InterruptedException | IOException e) {
            e.printStackTrace();
        }
        return null;
    }
    /**
     * Realiza una petición GET para obtener todos los eventos registrados.
     *
     * @param url la URL del endpoint
     * @return lista de {@link EventoDTO}, o lista vacía si ocurre un error
     */
    public static ArrayList<EventoDTO> doGetAll(String url) {
        HttpRequest request = HttpRequest.newBuilder()
                .GET()
                .uri(URI.create(url))
                .setHeader("User-Agent", "Java 11 HttpClient Bot")
                .header("Content-Type", "application/json")
                .build();

        try {
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            String json = response.body();
            EventoDTO[] temps = gson.fromJson(json, EventoDTO[].class); // <-- usar gson
            return new ArrayList<>(Arrays.asList(temps));
        } catch (InterruptedException | IOException e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }
    /**
     * Envía una petición PUT para actualizar un evento.
     *
     * @param url  la URL del endpoint con el ID del evento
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

        try {
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            return response.statusCode() + "\n" + response.body();
        } catch (InterruptedException | IOException e) {
            e.printStackTrace();
            return "500\nError en doPut";
        }
    }
    /**
     * Envía una petición DELETE para eliminar un evento.
     *
     * @param url la URL del endpoint con el ID del evento
     * @return la respuesta con código HTTP y cuerpo separado por salto de línea
     */
    public static String doDelete(String url) {
        HttpRequest request = HttpRequest.newBuilder()
                .DELETE()
                .uri(URI.create(url))
                .setHeader("User-Agent", "Java 11 HttpClient Bot")
                .build();

        try {
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            return response.statusCode() + "\n" + response.body();
        } catch (InterruptedException | IOException e) {
            e.printStackTrace();
            return "500\nError en doDelete";
        }
    }
    /**
     * Devuelve la instancia de {@link Gson} configurada para (de)serializar eventos.
     *
     * @return objeto {@link Gson}
     */
    public static Gson getGson() {
        return gson;
    }
}

