package co.edu.unbosque.model;

/**
 * Objeto de transferencia de datos (DTO) para representar un libro.
 * <p>
 * Se utiliza para transportar la información de un libro entre las capas
 * de la aplicación sin exponer directamente la entidad de persistencia.
 * </p>
 */
public class LibroDTO {
	
	/**
     * Identificador único del libro.
     */
	private Long id;
	/**
     * Título del libro.
     */
	private String titulo;
	/**
     * Autor del libro.
     */
	private String autor;
	/**
     * Año de publicación del libro.
     */
	private int anio;
	/**
     * URL de la imagen de portada del libro.
     */
	private String imagenPortada;
	/**
     * Descripción o resumen del libro.
     */
	private String descripcion;
	/**
     * Enlace online para acceder al libro (ej. PDF o sitio web).
     */
	private String enlaceOnline;
	/**
     * Constructor por defecto.
     */
	public LibroDTO() {
		// TODO Auto-generated constructor stub
	}
	/**
     * Constructor con parámetros.
     *
     * @param titulo título del libro.
     * @param autor autor del libro.
     * @param anio año de publicación.
     * @param imagenPortada enlace a la portada del libro.
     * @param descripcion descripción del libro.
     * @param enlaceOnline enlace online del libro.
     */
	public LibroDTO(String titulo, String autor, int anio, String imagenPortada, String descripcion,
			String enlaceOnline) {
		super();
		this.titulo = titulo;
		this.autor = autor;
		this.anio = anio;
		this.imagenPortada = imagenPortada;
		this.descripcion = descripcion;

		this.enlaceOnline = enlaceOnline;
	}

	/**
     * Obtiene el identificador del libro.
     *
     * @return id del libro.
     */
	public Long getId() {
		return id;
	}

    /**
     * Asigna el identificador del libro.
     *
     * @param id nuevo identificador.
     */
	public void setId(Long id) {
		this.id = id;
	}

    /**
     * Obtiene el título del libro.
     *
     * @return título del libro.
     */
	public String getTitulo() {
		return titulo;
	}

    /**
     * Asigna el título del libro.
     *
     * @param titulo nuevo título.
     */
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

    /**
     * Obtiene el autor del libro.
     *
     * @return autor del libro.
     */
	public String getAutor() {
		return autor;
	}

    /**
     * Asigna el autor del libro.
     *
     * @param autor nuevo autor.
     */
	public void setAutor(String autor) {
		this.autor = autor;
	}

    /**
     * Obtiene el año de publicación.
     *
     * @return año de publicación.
     */
	public int getAnio() {
		return anio;
	}

    /**
     * Asigna el año de publicación.
     *
     * @param anio nuevo año de publicación.
     */
	public void setAnio(int anio) {
		this.anio = anio;
	}

    /**
     * Obtiene la URL de la imagen de portada.
     *
     * @return imagen de portada.
     */
	public String getImagenPortada() {
		return imagenPortada;
	}

    /**
     * Asigna la URL de la imagen de portada.
     *
     * @param imagenPortada nueva URL de la portada.
     */
	public void setImagenPortada(String imagenPortada) {
		this.imagenPortada = imagenPortada;
	}

    /**
     * Obtiene la descripción del libro.
     *
     * @return descripción del libro.
     */
	public String getDescripcion() {
		return descripcion;
	}

    /**
     * Asigna la descripción del libro.
     *
     * @param descripcion nueva descripción.
     */
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

    /**
     * Obtiene el enlace online del libro.
     *
     * @return enlace online.
     */
	public String getEnlaceOnline() {
		return enlaceOnline;
	}

    /**
     * Asigna el enlace online del libro.
     *
     * @param enlaceOnline nuevo enlace.
     */
	public void setEnlaceOnline(String enlaceOnline) {
		this.enlaceOnline = enlaceOnline;
	}

}