package co.edu.unbosque.beans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import co.edu.unbosque.model.TemaDTO;
import co.edu.unbosque.service.TemaService;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ActionEvent;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

/**
 * Bean de presentación encargado de la gestión de temas en la interfaz JSF.
 * <p>
 * Este bean actúa como puente entre la vista y el servicio {@link TemaService},
 * permitiendo realizar operaciones CRUD (crear, leer, actualizar, eliminar)
 * sobre los temas de estudio.
 * </p>
 */
@Named("temarioBean") 
@ViewScoped      
public class TemaBean implements Serializable {
	
	private static final long serialVersionUID = 1L;

	/**
     * Lista de todos los temas cargados desde el servicio.
     */
    private List<TemaDTO> temas = new ArrayList<>();
    /**
     * Tema en construcción para ser creado.
     */
    private TemaDTO temaNuevo = new TemaDTO();
    /**
     * Tema actualmente seleccionado en la vista.
     */
    private TemaDTO temaSeleccionado = new TemaDTO();
    /**
     * Identificador del tema que se desea eliminar directamente.
     */
    private Long idEliminar;
    /**
     * Constructor que inicializa el bean cargando todos los temas disponibles.
     */
    public TemaBean() {
        cargarTemas();
    }
    /**
     * Carga todos los temas desde el servicio REST.
     */
    public void cargarTemas() {
        temas = TemaService.doGetAll("http://localhost:8081/tema");
    }
    /**
     * Envía un nuevo tema al servicio REST para crearlo.
     * Tras la creación, recarga la lista y reinicia el objeto temporal.
     */
    public void crearTema() {
        String json = new com.google.gson.Gson().toJson(temaNuevo);
        String respuesta = TemaService.doPost("http://localhost:8081/tema", json);
        mostrarMensaje(respuesta);
        cargarTemas();
        temaNuevo = new TemaDTO();
    }
    /**
     * Actualiza el tema actualmente seleccionado.
     * Verifica que tenga un ID válido antes de enviarlo al servicio REST.
     */
    public void actualizarTema() {
        if (temaSeleccionado != null) {
        	System.out.println("ID a actualizar: " + temaSeleccionado.getId());
            String json = new com.google.gson.Gson().toJson(temaSeleccionado);
            String respuesta = TemaService.doPut("http://localhost:8081/tema/" + temaSeleccionado.getId(), json);
            mostrarMensaje(respuesta);
            cargarTemas();
        }
    }
    /**
     * Elimina el tema actualmente seleccionado en la vista.
     */
    public void eliminarTema() {
        if (temaSeleccionado != null) {
            String respuesta = TemaService.doDelete("http://localhost:8081/tema/" + temaSeleccionado.getId());
            mostrarMensaje(respuesta);
            cargarTemas();
            temaSeleccionado = null;
        }
    }
    /**
     * Muestra un mensaje en la vista en función de la respuesta del servicio REST.
     *
     * @param respuesta respuesta recibida del servicio.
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
     * Asigna como tema seleccionado el objeto pasado desde la interfaz JSF.
     *
     * @param event evento de acción con el tema como atributo.
     */
    public void seleccionarTema(ActionEvent event) {
        this.temaSeleccionado = (TemaDTO) event.getComponent().getAttributes().get("tema");
    }
    /**
     * Busca un tema por su identificador y lo asigna como seleccionado.
     *
     * @param id identificador del tema a buscar.
     */
    public void buscarTemaPorId(Long id) {
        try {
            TemaDTO tema = TemaService.doGetById("http://localhost:8081/tema/" + id);
            if (tema != null) {
                this.temaSeleccionado = tema;
            } else {
                FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_WARN, "No encontrado", "No existe un tema con ese ID"));
            }
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "No se pudo buscar el tema"));
            e.printStackTrace();
        }
    }
    /**
     * Elimina un tema usando el identificador indicado en {@link #idEliminar}.
     */
    public void eliminarTemaPorId() {
        if (idEliminar != null) {
            String respuesta = TemaService.doDelete("http://localhost:8081/tema/" + idEliminar);
            mostrarMensaje(respuesta);
            cargarTemas();
            idEliminar = null;
        } else {
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_WARN, "Error", "Debes ingresar un ID válido"));
        }
    }


    
	public Long getIdEliminar() {
		return idEliminar;
	}

	public void setIdEliminar(Long idEliminar) {
		this.idEliminar = idEliminar;
	}

	public List<TemaDTO> getTemas() {
		return temas;
	}

	public void setTemas(List<TemaDTO> temas) {
		this.temas = temas;
	}

	public TemaDTO getTemaNuevo() {
		return temaNuevo;
	}

	public void setTemaNuevo(TemaDTO temaNuevo) {
		this.temaNuevo = temaNuevo;
	}

	public TemaDTO getTemaSeleccionado() {
		return temaSeleccionado;
	}

	public void setTemaSeleccionado(TemaDTO temaSeleccionado) {
		this.temaSeleccionado = temaSeleccionado;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
    
    

}
