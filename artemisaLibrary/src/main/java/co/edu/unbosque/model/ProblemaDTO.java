package co.edu.unbosque.model;

public class ProblemaDTO {
	
	/**
     * Identificador único del problema.
     */
	private Long id;

    /**
     * Título o nombre del problema.
     */
	private String titulo;

    /**
     * Nivel de dificultad del problema (ej. escala numérica).
     */
	private int dificultad;

    /**
     * Tema principal asociado al problema (ej. grafos, recursión).
     */
	private String tema;

    /**
     * Juez en línea o fuente del problema (ej. UVA, Codeforces, LeetCode).
     */
	private String juez;

    /**
     * Enlace directo al problema en su plataforma original.
     */
	private String enlaceProblema;
	
	/**
     * Constructor por defecto.
     */
	public ProblemaDTO() {
		// TODO Auto-generated constructor stub
	}

	/**
     * Constructor con parámetros.
     *
     * @param dificultad nivel de dificultad del problema.
     * @param titulo título o nombre del problema.
     * @param tema tema principal del problema.
     * @param juez juez o plataforma asociada.
     * @param enlaceProblema enlace directo al problema.
     */
	public ProblemaDTO(int dificultad, String titulo, String tema, String juez, String enlaceProblema) {
		super();
		this.titulo = titulo;
		this.dificultad = dificultad;
		this.tema = tema;
		this.juez = juez;
		this.enlaceProblema = enlaceProblema;
	}

	
	/**
     * Obtiene el título del problema.
     *
     * @return título del problema.
     */
	public String getTitulo() {
		return titulo;
	}

    /**
     * Asigna el título del problema.
     *
     * @param titulo nuevo título.
     */
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

    /**
     * Obtiene el identificador del problema.
     *
     * @return id del problema.
     */
	public Long getId() {
		return id;
	}

    /**
     * Asigna el identificador del problema.
     *
     * @param id nuevo identificador.
     */
	public void setId(Long id) {
		this.id = id;
	}

    /**
     * Obtiene el nivel de dificultad.
     *
     * @return dificultad numérica.
     */
	public int getDificultad() {
		return dificultad;
	}

    /**
     * Asigna el nivel de dificultad.
     *
     * @param dificultad nuevo nivel.
     */
	public void setDificultad(int dificultad) {
		this.dificultad = dificultad;
	}

    /**
     * Obtiene el tema asociado al problema.
     *
     * @return tema del problema.
     */
	public String getTema() {
		return tema;
	}

    /**
     * Asigna el tema del problema.
     *
     * @param tema nuevo tema.
     */
	public void setTema(String tema) {
		this.tema = tema;
	}

    /**
     * Obtiene el juez o plataforma asociada.
     *
     * @return juez del problema.
     */
	public String getJuez() {
		return juez;
	}

    /**
     * Asigna el juez o plataforma asociada.
     *
     * @param juez nuevo juez.
     */
	public void setJuez(String juez) {
		this.juez = juez;
	}

    /**
     * Obtiene el enlace directo al problema.
     *
     * @return enlace del problema.
     */
	public String getEnlaceProblema() {
		return enlaceProblema;
	}

    /**
     * Asigna el enlace directo al problema.
     *
     * @param enlaceProblema nuevo enlace.
     */
	public void setEnlaceProblema(String enlaceProblema) {
		this.enlaceProblema = enlaceProblema;
	}

}
