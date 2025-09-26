package co.edu.unbosque.model;

import java.time.LocalDateTime;

/**
 * Objeto de transferencia de datos (DTO) para representar un evento.
 * <p>
 * Se utiliza para transportar la información de un evento entre las capas
 * de la aplicación sin exponer directamente la entidad de persistencia.
 * </p>
 */
public class EventoDTO {
	
	/**
     * Identificador único del evento.
     */
	private Long id;
	 /**
     * Título descriptivo del evento.
     */
	private String titulo;
	/**
     * Descripción detallada del evento.
     */
	private String descripcion;
	/**
     * Fecha y hora de inicio del evento.
     */
	private LocalDateTime fechaInicio;

    /**
     * Enlace asociado al evento (ej. URL de transmisión o recurso externo).
     */
	private String url;
	
	/**
     * Constructor por defecto.
     */
	public EventoDTO() {
	}

	/**
     * Constructor con parámetros.
     *
     * @param titulo título del evento.
     * @param descripcion descripción del evento.
     * @param fechaInicio fecha y hora de inicio del evento.
     * @param url enlace asociado al evento.
     */
	public EventoDTO(String titulo, String descripcion, LocalDateTime fechaInicio, String url) {
		super();
		this.titulo = titulo;
		this.descripcion = descripcion;
		this.fechaInicio = fechaInicio;
		this.url = url;
	}

	/**
     * Obtiene el identificador del evento.
     *
     * @return id del evento.
     */
	public Long getId() {
		return id;
	}

    /**
     * Asigna el identificador del evento.
     *
     * @param id nuevo identificador.
     */
	public void setId(Long id) {
		this.id = id;
	}

    /**
     * Obtiene el título del evento.
     *
     * @return título del evento.
     */
	public String getTitulo() {
		return titulo;
	}

    /**
     * Asigna el título del evento.
     *
     * @param titulo nuevo título.
     */
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

    /**
     * Obtiene la descripción del evento.
     *
     * @return descripción del evento.
     */
	public String getDescripcion() {
		return descripcion;
	}

    /**
     * Asigna la descripción del evento.
     *
     * @param descripcion nueva descripción.
     */
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

    /**
     * Obtiene la fecha y hora de inicio del evento.
     *
     * @return fecha y hora de inicio.
     */
	public LocalDateTime getFechaInicio() {
		return fechaInicio;
	}

    /**
     * Asigna la fecha y hora de inicio del evento.
     *
     * @param fechaInicio nueva fecha y hora de inicio.
     */
	public void setFechaInicio(LocalDateTime fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

    /**
     * Obtiene la URL asociada al evento.
     *
     * @return URL del evento.
     */
	public String getUrl() {
		return url;
	}

    /**
     * Asigna la URL asociada al evento.
     *
     * @param url nueva URL.
     */
	public void setUrl(String url) {
		this.url = url;
	}
}

