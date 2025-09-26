package co.edu.unbosque.model;

import java.util.Objects;


/**
 * Objeto de transferencia de datos (DTO) para representar un tema.
 * <p>
 * Contiene información relacionada con categorías, algoritmos y 
 * fragmentos de código en diferentes lenguajes de programación.
 * </p>
 */
public class TemaDTO {
	
	/**
     * Identificador único del tema.
     */
	private Long id;

    /**
     * Categoría a la que pertenece el tema (ej. estructuras de datos, grafos).
     */
	private String categoria;

    /**
     * Nombre del algoritmo asociado al tema.
     */
	private String algoritmo;

    /**
     * Contenido explicativo del tema.
     */
	private String contenido;

    /**
     * Implementación del tema en Java.
     */
	private String java;

    /**
     * Implementación del tema en Python.
     */
	private String python;

    /**
     * Implementación del tema en C++.
     */
	private String cpp;
	
    /**
     * Constructor por defecto.
     */
	
	public TemaDTO() {
		// TODO Auto-generated constructor stub
	}

	 /**
     * Constructor con parámetros.
     *
     * @param categoria categoría del tema.
     * @param algoritmo nombre del algoritmo asociado.
     * @param contenido explicación del tema.
     * @param java implementación en Java.
     * @param python implementación en Python.
     * @param cpp implementación en C++.
     */
	public TemaDTO(String categoria, String algoritmo, String contenido, String java, String python, String cpp) {
		super();
		this.categoria = categoria;
		this.algoritmo = algoritmo;
		this.contenido = contenido;
		this.java = java;
		this.python = python;
		this.cpp = cpp;
	}

	/**
     * Obtiene el identificador del tema.
     *
     * @return id del tema.
     */
	public Long getId() {
		return id;
	}

    /**
     * Asigna el identificador del tema.
     *
     * @param id nuevo identificador.
     */
	public void setId(Long id) {
		this.id = id;
	}

    /**
     * Obtiene la categoría del tema.
     *
     * @return categoría del tema.
     */
	public String getCategoria() {
		return categoria;
	}

    /**
     * Asigna la categoría del tema.
     *
     * @param categoria nueva categoría.
     */
	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

    /**
     * Obtiene el algoritmo asociado.
     *
     * @return nombre del algoritmo.
     */
	public String getAlgoritmo() {
		return algoritmo;
	}

    /**
     * Asigna el algoritmo asociado.
     *
     * @param algoritmo nuevo algoritmo.
     */
	public void setAlgoritmo(String algoritmo) {
		this.algoritmo = algoritmo;
	}

    /**
     * Obtiene el contenido explicativo del tema.
     *
     * @return contenido del tema.
     */
	public String getContenido() {
		return contenido;
	}

    /**
     * Asigna el contenido explicativo del tema.
     *
     * @param contenido nuevo contenido.
     */
	public void setContenido(String contenido) {
		this.contenido = contenido;
	}

    /**
     * Obtiene la implementación en Java.
     *
     * @return código en Java.
     */
	public String getJava() {
		return java;
	}

    /**
     * Asigna la implementación en Java.
     *
     * @param java nuevo código en Java.
     */
	public void setJava(String java) {
		this.java = java;
	}

    /**
     * Obtiene la implementación en Python.
     *
     * @return código en Python.
     */
	public String getPython() {
		return python;
	}

    /**
     * Asigna la implementación en Python.
     *
     * @param python nuevo código en Python.
     */
	public void setPython(String python) {
		this.python = python;
	}

    /**
     * Obtiene la implementación en C++.
     *
     * @return código en C++.
     */
	public String getCpp() {
		return cpp;
	}

    /**
     * Asigna la implementación en C++.
     *
     * @param cpp nuevo código en C++.
     */
	public void setCpp(String cpp) {
		this.cpp = cpp;
	}

    /**
     * Calcula el valor hash de este objeto.
     *
     * @return valor hash.
     */
	@Override
	public int hashCode() {
		return Objects.hash(algoritmo, categoria, contenido, cpp, id, java, python);
	}

    /**
     * Compara este objeto con otro para verificar igualdad.
     *
     * @param obj objeto a comparar.
     * @return true si son iguales, false en caso contrario.
     */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		TemaDTO other = (TemaDTO) obj;
		return Objects.equals(algoritmo, other.algoritmo) && Objects.equals(categoria, other.categoria)
				&& Objects.equals(contenido, other.contenido) && Objects.equals(cpp, other.cpp)
				&& Objects.equals(id, other.id) && Objects.equals(java, other.java)
				&& Objects.equals(python, other.python);
	}

}

