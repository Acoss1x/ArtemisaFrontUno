package co.edu.unbosque.model;

/**
 * Objeto de transferencia de datos (DTO) para representar un link valioso.
 * <p>
 * Se utiliza para transportar información de recursos o enlaces relevantes
 * entre las capas de la aplicación sin exponer directamente la entidad.
 * </p>
 */
public class LinkValiosoDTO {

	/**
     * Identificador único del link.
     */
    private Long id;

    /**
     * Título del recurso o enlace.
     */
    private String titulo;

    /**
     * Descripción del recurso o enlace.
     */
    private String descripcion;

    /**
     * Dirección URL del recurso.
     */
    private String url;

    /**
     * Imagen representativa del recurso.
     */
    private String imagen;
	
    /**
     * Constructor por defecto.
     */
	public LinkValiosoDTO() {
		// TODO Auto-generated constructor stub
	}

	/**
     * Constructor con parámetros.
     *
     * @param titulo título del recurso.
     * @param descripcion descripción del recurso.
     * @param url dirección URL del recurso.
     * @param imagen imagen representativa del recurso.
     */
	public LinkValiosoDTO(String titulo, String descripcion, String url, String imagen) {
		super();
		this.titulo = titulo;
		this.descripcion = descripcion;
		this.url = url;
		this.imagen = imagen;
	}

	/**
     * Obtiene el identificador del link.
     *
     * @return id del link.
     */
    public Long getId() {
        return id;
    }

    /**
     * Asigna el identificador del link.
     *
     * @param id nuevo identificador.
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Obtiene el título del recurso.
     *
     * @return título del recurso.
     */
    public String getTitulo() {
        return titulo;
    }

    /**
     * Asigna el título del recurso.
     *
     * @param titulo nuevo título.
     */
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    /**
     * Obtiene la descripción del recurso.
     *
     * @return descripción del recurso.
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Asigna la descripción del recurso.
     *
     * @param descripcion nueva descripción.
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Obtiene la URL del recurso.
     *
     * @return dirección URL.
     */
    public String getUrl() {
        return url;
    }

    /**
     * Asigna la URL del recurso.
     *
     * @param url nueva URL.
     */
    public void setUrl(String url) {
        this.url = url;
    }

    /**
     * Obtiene la imagen asociada al recurso.
     *
     * @return imagen representativa.
     */
    public String getImagen() {
        return imagen;
    }

    /**
     * Asigna la imagen asociada al recurso.
     *
     * @param imagen nueva imagen.
     */
    public void setImagen(String imagen) {
        this.imagen = imagen;
    }
}

