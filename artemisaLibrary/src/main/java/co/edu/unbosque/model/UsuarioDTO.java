package co.edu.unbosque.model;



/**
 * Objeto de transferencia de datos (DTO) para representar un usuario.
 * <p>
 * Se utiliza para transportar la información de un usuario entre las capas
 * de la aplicación sin exponer directamente la entidad de persistencia.
 * </p>
 */
public class UsuarioDTO {
	
	/**
     * Identificador único del usuario.
     */
	private Long id;

    /**
     * Nombre de usuario (username) utilizado para login.
     */
	private String usuario;

    /**
     * Nombre completo del usuario.
     */
	private String nombre;

    /**
     * Correo electrónico del usuario.
     */
	private String email;

    /**
     * Rol asignado al usuario (ej. ADMIN, ESTUDIANTE).
     */
	private String rol;

    /**
     * Contraseña del usuario)
     */
	private String contrasena;

    /**
     * URL o referencia a la foto de perfil del usuario.
     */
	private String fotoPerfil;
	
    /**
     * Constructor por defecto.
     */
	public UsuarioDTO() {
		// TODO Auto-generated constructor stub
	}

	/**
     * Constructor con parámetros.
     *
     * @param usuario nombre de usuario.
     * @param nombre nombre completo.
     * @param email correo electrónico.
     * @param rol rol del usuario.
     * @param contrasena contraseña del usuario.
     * @param fotoPerfil foto de perfil.
     */
	public UsuarioDTO(String usuario, String nombre, String email, String rol, String contrasena, String fotoPerfil) {
		super();
		this.usuario = usuario;
		this.nombre = nombre;
		this.email = email;
		this.rol = rol;
		this.contrasena = contrasena;
		this.fotoPerfil = fotoPerfil;
	}
	
	/**
     * Obtiene el identificador del usuario.
     *
     * @return id del usuario.
     */
	public Long getId() {
		return id;
	}

    /**
     * Asigna el identificador del usuario.
     *
     * @param id nuevo identificador.
     */
	public void setId(Long id) {
		this.id = id;
	}

    /**
     * Obtiene el nombre de usuario.
     *
     * @return nombre de usuario.
     */
	public String getUsuario() {
		return usuario;
	}

    /**
     * Asigna el nombre de usuario.
     *
     * @param usuario nuevo nombre de usuario.
     */
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

    /**
     * Obtiene el correo electrónico del usuario.
     *
     * @return correo electrónico.
     */
	public String getEmail() {
		return email;
	}

    /**
     * Asigna el correo electrónico del usuario.
     *
     * @param email nuevo correo.
     */
	public void setEmail(String email) {
		this.email = email;
	}

    /**
     * Obtiene el nombre completo del usuario.
     *
     * @return nombre completo.
     */
	public String getNombre() {
		return nombre;
	}

    /**
     * Asigna el nombre completo del usuario.
     *
     * @param nombre nuevo nombre completo.
     */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

    /**
     * Obtiene el rol asignado.
     *
     * @return rol del usuario.
     */
	public String getRol() {
		return rol;
	}

    /**
     * Asigna el rol del usuario.
     *
     * @param rol nuevo rol.
     */
	public void setRol(String rol) {
		this.rol = rol;
	}

    /**
     * Obtiene la contraseña del usuario.
     *
     * @return contraseña.
     */
	public String getContrasena() {
		return contrasena;
	}

    /**
     * Asigna la contraseña del usuario.
     *
     * @param contrasena nueva contraseña.
     */
	public void setContrasena(String contrasena) {
		this.contrasena = contrasena;
	}

    /**
     * Obtiene la foto de perfil del usuario.
     *
     * @return foto de perfil.
     */
	public String getFotoPerfil() {
		return fotoPerfil;
	}

    /**
     * Asigna la foto de perfil del usuario.
     *
     * @param fotoPerfil nueva foto de perfil.
     */
	public void setFotoPerfil(String fotoPerfil) {
		this.fotoPerfil = fotoPerfil;
	}
}


