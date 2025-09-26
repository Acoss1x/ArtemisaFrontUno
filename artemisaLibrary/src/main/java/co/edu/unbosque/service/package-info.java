/**
 * Contiene las clases de servicios HTTP utilizadas por el frontend para 
 * consumir los endpoints REST expuestos por el backend.
 * <p>
 * Cada clase en este paquete implementa la lógica de conexión usando 
 * {@link java.net.http.HttpClient} y convierte las respuestas JSON 
 * a objetos DTO mediante {@link com.google.gson.Gson}.
 * </p>
 * 
 * <ul>
 *   <li>{@code EventoService}: consumo de endpoints para eventos.</li>
 *   <li>{@code LibroService}: consumo de endpoints para libros.</li>
 *   <li>{@code LinkValiosoService}: consumo de endpoints para enlaces valiosos.</li>
 *   <li>{@code ProblemaService}: consumo de endpoints para problemas de programación.</li>
 *   <li>{@code TemaService}: consumo de endpoints para temas.</li>
 *   <li>{@code UsuarioService}: consumo de endpoints para usuarios y login.</li>
 * </ul>
 */
package co.edu.unbosque.service;