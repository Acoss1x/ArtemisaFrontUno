package co.edu.unbosque.beans;


import java.io.Serializable;

import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

import org.primefaces.model.file.UploadedFile;

import com.google.gson.Gson;

import co.edu.unbosque.model.UsuarioDTO;
import co.edu.unbosque.service.UsuarioService;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ActionEvent;

import jakarta.inject.Named;

/**
 * Bean encargado de la gestión de usuarios en la capa de presentación JSF.
 * <p>
 * Permite crear, actualizar, eliminar y buscar usuarios, además de manejar
 * procesos de autenticación como inicio y cierre de sesión. 
 * Está asociado a la vista mediante {@link SessionScoped}, lo que asegura
 * que el estado del usuario se mantenga durante toda la sesión.
 * </p>
 */
@Named("usuariosBean")
@SessionScoped
public class UsuarioBean implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * Lista de usuarios cargados desde el servicio backend.
     */
    private List<UsuarioDTO> usuarios = new ArrayList<>();
    /**
     * Objeto DTO para crear un nuevo usuario.
     */
    private UsuarioDTO usuarioNuevo = new UsuarioDTO();
    /**
     * Usuario seleccionado desde la interfaz, utilizado para actualización o eliminación.
     */
    private UsuarioDTO usuarioSeleccionado = new UsuarioDTO();
    /**
     * Identificador del usuario que se desea eliminar.
     */
    private Long idEliminar;
    /**
     * Campo auxiliar para confirmar la contraseña al registrar usuarios.
     */
    private String confirmarContrasena;
    /**
     * Archivo subido desde la vista que representa la foto de perfil del usuario.
     */
    private UploadedFile fotoPerfil;
    /**
     * Nombre de usuario usado en el proceso de login.
     */
    private String usuarioLogin;

    /**
     * Contraseña usada en el proceso de login.
     */
    private String contrasenaLogin;

    /**
     * Usuario actualmente logueado en la sesión.
     */
    private UsuarioDTO usuarioLogueado;

    /**
     * Constructor que inicializa el bean y carga la lista de usuarios disponibles.
     */
    public UsuarioBean() {
    	 System.out.println(">>> UsuarioBean inicializado <<<");
        cargarUsuarios();
    }
    /**
     * Carga la lista de usuarios desde el servicio REST.
     */
    public void cargarUsuarios() {
        usuarios = UsuarioService.doGetAll("http://localhost:8081/usuario");
    }
    /**
     * Crea un nuevo usuario enviando los datos al servicio REST.
     * <p>
     * Incluye soporte para subir y codificar la foto de perfil en Base64.
     * </p>
     */
    public void crearUsuario() {
        try {
            if (fotoPerfil != null) {
                byte[] bytes = fotoPerfil.getContent();
                String base64 = Base64.getEncoder().encodeToString(bytes); 
                usuarioNuevo.setFotoPerfil(base64);
            }

            System.out.println("FotoPerfil en DTO (raw): " + usuarioNuevo.getFotoPerfil());
            System.out.println("Clase fotoPerfil en DTO: " + (usuarioNuevo.getFotoPerfil() != null ? usuarioNuevo.getFotoPerfil().getClass().getName() : "null"));

            String json = new Gson().toJson(usuarioNuevo);
            System.out.println("JSON generado: " + json); // 👀 debug
            String respuesta = UsuarioService.doPost("http://localhost:8081/usuario", json);
            mostrarMensaje(respuesta);
            cargarUsuarios();
            usuarioNuevo = new UsuarioDTO();
            fotoPerfil = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    /**
     * Actualiza el usuario actualmente seleccionado.
     */
    public void actualizarUsuario() {
        if (usuarioSeleccionado != null && usuarioSeleccionado.getId() != null) {
            String json = new Gson().toJson(usuarioSeleccionado);
            String respuesta = UsuarioService.doPut("http://localhost:8081/usuario/" + usuarioSeleccionado.getId(), json);
            mostrarMensaje(respuesta);
            cargarUsuarios();
        }
    }
    /**
     * Elimina el usuario actualmente seleccionado.
     */
    public void eliminarUsuario() {
        if (usuarioSeleccionado != null && usuarioSeleccionado.getId() != null) {
            String respuesta = UsuarioService.doDelete("http://localhost:8081/usuario/" + usuarioSeleccionado.getId());
            mostrarMensaje(respuesta);
            cargarUsuarios();
            usuarioSeleccionado = null;
        }
    }
    /**
     * Muestra un mensaje en la vista en función de la respuesta del servicio.
     *
     * @param respuesta respuesta recibida.
     */
    private void mostrarMensaje(String respuesta) {
        String[] data = respuesta.split("\n", 2);
        String code = data[0];
        String content = data.length > 1 ? data[1] : "";

        FacesMessage.Severity severity = FacesMessage.SEVERITY_INFO;
        if (code.startsWith("4") || code.startsWith("5")) {
            severity = FacesMessage.SEVERITY_ERROR;
        }
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(severity, "Respuesta " + code, content));
    }
    /**
     * Asigna como usuario seleccionado el objeto recibido desde la vista.
     *
     * @param event evento con el usuario como atributo.
     */
    public void seleccionarUsuario(ActionEvent event) {
        this.usuarioSeleccionado = (UsuarioDTO) event.getComponent().getAttributes().get("usuario");
    }
    
    /**
     * Inicia sesión validando las credenciales contra el servicio REST.
     * <p>
     * Si el login es exitoso, almacena el usuario en sesión y redirige
     * a la página principal.
     * </p>
     *
     * @return cadena de redirección en caso exitoso, o null si falla.
     */
    public String iniciarSesion() {
    	try {
            UsuarioDTO loginDTO = new UsuarioDTO();
            loginDTO.setUsuario(usuarioLogin);
            loginDTO.setContrasena(contrasenaLogin);

            String json = new Gson().toJson(loginDTO);
            String respuesta = UsuarioService.doPost("http://localhost:8081/usuario/login", json);
            
            

            if (respuesta.contains("401")) {
                FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Credenciales inválidas", null));
                return null; // se queda en la misma página
            } else {
                // 👀 parsear JSON del backend
                UsuarioDTO usuario = new Gson().fromJson(respuesta, UsuarioDTO.class);
                this.usuarioLogueado = usuario;

                // Guardar en sesión
                FacesContext.getCurrentInstance().getExternalContext()
                    .getSessionMap().put("usuarioLogueado", usuario);

                return "paginaprincipal.xhtml?faces-redirect=true"; // redirige
            }
        } catch (Exception e) {
            e.printStackTrace();
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error al iniciar sesión", null));
            return null;
        }
    	
    }
    /**
     * Verifica si el usuario logueado tiene rol ADMIN o PROFESOR.
     *
     * @return true si es admin o profesor, false en caso contrario.
     */
    public boolean isAdminOrProfesor() {
        if (usuarioLogueado == null) return false;
        return "ADMIN".equalsIgnoreCase(usuarioLogueado.getRol()) ||
               "PROFESOR".equalsIgnoreCase(usuarioLogueado.getRol());
    }

    /**
     * Cierra la sesión actual e invalida el contexto.
     *
     * @return redirección a la página de inicio.
     */
    public String cerrarSesion() {
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        return "index.xhtml?faces-redirect=true"; // redirige al index
    }
    /**
     * Busca un usuario por su identificador y lo asigna como seleccionado.
     *
     * @param id identificador del usuario a buscar.
     */
    public void buscarUsuarioPorId(Long id) {
        try {
            UsuarioDTO usuario = UsuarioService.doGetById("http://localhost:8081/usuario/" + id);
            if (usuario != null) {
                this.usuarioSeleccionado = usuario;
                FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO, "Usuario cargado", null));
            } else {
                FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_WARN, "No se encontró el usuario con ID " + id, null));
            }
        } catch (Exception e) {
            e.printStackTrace();
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error al cargar usuario", null));
        }
    }


    
    
    
    public List<UsuarioDTO> getUsuarios() {
        return usuarios;
    }

    public String getUsuarioLogin() {
		return usuarioLogin;
	}

	public void setUsuarioLogin(String usuarioLogin) {
		this.usuarioLogin = usuarioLogin;
	}

	public String getContrasenaLogin() {
		return contrasenaLogin;
	}

	public void setContrasenaLogin(String contrasenaLogin) {
		this.contrasenaLogin = contrasenaLogin;
	}

	public UsuarioDTO getUsuarioLogueado() {
		return usuarioLogueado;
	}

	public void setUsuarioLogueado(UsuarioDTO usuarioLogueado) {
		this.usuarioLogueado = usuarioLogueado;
	}

	public void setUsuarios(List<UsuarioDTO> usuarios) {
        this.usuarios = usuarios;
    }

    public UsuarioDTO getUsuarioNuevo() {
        return usuarioNuevo;
    }

    public void setUsuarioNuevo(UsuarioDTO usuarioNuevo) {
        this.usuarioNuevo = usuarioNuevo;
    }

    public UsuarioDTO getUsuarioSeleccionado() {
        return usuarioSeleccionado;
    }

    public void setUsuarioSeleccionado(UsuarioDTO usuarioSeleccionado) {
        this.usuarioSeleccionado = usuarioSeleccionado;
    }

    public Long getIdEliminar() {
        return idEliminar;
    }

    public void setIdEliminar(Long idEliminar) {
        this.idEliminar = idEliminar;
    }
    
    public String getConfirmarContrasena() {
        return confirmarContrasena;
    }

    public void setConfirmarContrasena(String confirmarContrasena) {
        this.confirmarContrasena = confirmarContrasena;
    }

	public UploadedFile getFotoPerfil() {
		return fotoPerfil;
	}

	public void setFotoPerfil(UploadedFile fotoPerfil) {
		this.fotoPerfil = fotoPerfil;
	}
    
    
}

