/**
 * Contiene las clases DTO (Data Transfer Object) utilizadas para transportar datos 
 * entre el frontend (JSF) y el backend (Spring Boot).
 * <p>
 * Estos DTO encapsulan la información de las entidades principales de la aplicación, 
 * evitando exponer directamente las entidades JPA en la comunicación. 
 * Se usan junto con Gson para la serialización/deserialización JSON.
 * </p>
 * 
 * <ul>
 *   <li>{@code EventoDTO}: representación de un evento.</li>
 *   <li>{@code LibroDTO}: representación de un libro.</li>
 *   <li>{@code LinkValiosoDTO}: representación de un enlace valioso.</li>
 *   <li>{@code ProblemaDTO}: representación de un problema de programación.</li>
 *   <li>{@code TemaDTO}: representación de un tema de algoritmos.</li>
 *   <li>{@code UsuarioDTO}: representación de un usuario del sistema.</li>
 * </ul>
 */
package co.edu.unbosque.model;