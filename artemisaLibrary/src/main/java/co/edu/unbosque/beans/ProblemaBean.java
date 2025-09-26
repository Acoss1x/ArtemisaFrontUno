package co.edu.unbosque.beans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import co.edu.unbosque.model.ProblemaDTO;
import co.edu.unbosque.service.ProblemaService;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ActionEvent;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

/**
 * Bean de presentación para la gestión de problemas en la vista JSF.
 * <p>
 * Se conecta con {@link ProblemaService} para realizar operaciones CRUD
 * (crear, leer, actualizar, eliminar) sobre los problemas a través del
 * servicio REST. También maneja la interacción con la interfaz gráfica,
 * mostrando mensajes al usuario y gestionando el problema seleccionado.
 * </p>
 */
@Named("problemaBean")
@ViewScoped
public class ProblemaBean implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * Lista de todos los problemas cargados desde el servicio.
     */
    private List<ProblemaDTO> problemas = new ArrayList<>();
    /**
     * Problema en construcción para ser creado.
     */
    private ProblemaDTO problemaNuevo = new ProblemaDTO();
    /**
     * Problema actualmente seleccionado en la vista.
     */
    private ProblemaDTO problemaSeleccionado = new ProblemaDTO();
    /**
     * Identificador del problema que se desea eliminar directamente.
     */
    private Long idEliminar;
    /**
     * Identificador del problema que se desea actualizar.
     */
    private Long idActualizar;

    /**
     * Constructor que inicializa el bean cargando los problemas existentes.
     */
    public ProblemaBean() {
        cargarProblemas();
    }

    /**
     * Carga todos los problemas desde el servicio REST.
     */
    public void cargarProblemas() {
        problemas = ProblemaService.doGetAll("http://localhost:8081/problema");
    }

    /**
     * Envía un nuevo problema al servicio REST para crearlo.
     * Tras la creación, recarga la lista y reinicia el objeto temporal.
     */
    public void crearProblema() {
        String json = new com.google.gson.Gson().toJson(problemaNuevo);
        String respuesta = ProblemaService.doPost("http://localhost:8081/problema", json);
        mostrarMensaje(respuesta);
        cargarProblemas();
        problemaNuevo = new ProblemaDTO();
    }

    /**
     * Actualiza el problema actualmente seleccionado.
     * Verifica que el objeto tenga un ID válido antes de enviarlo al servicio.
     */
    public void actualizarProblema() {
        if (problemaSeleccionado != null) {
            String json = new com.google.gson.Gson().toJson(problemaSeleccionado);
            String respuesta = ProblemaService.doPut("http://localhost:8081/problema/" + problemaSeleccionado.getId(), json);
            mostrarMensaje(respuesta);
            cargarProblemas();
        }
    }

    /**
     * Elimina el problema actualmente seleccionado en la vista.
     */
    public void eliminarProblema() {
        if (problemaSeleccionado != null) {
            String respuesta = ProblemaService.doDelete("http://localhost:8081/problema/" + problemaSeleccionado.getId());
            mostrarMensaje(respuesta);
            cargarProblemas();
            problemaSeleccionado = null;
        }
    }

    /**
     * Busca un problema específico por su identificador y lo asigna como seleccionado.
     *
     * @param id identificador del problema a buscar.
     */
    public void buscarProblemaPorId(Long id) {
        try {
            ProblemaDTO problema = ProblemaService.doGetById("http://localhost:8081/problema/" + id);
            if (problema != null) {
                this.problemaSeleccionado = problema;
            } else {
                FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_WARN, "No encontrado", "No existe un problema con ese ID"));
            }
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "No se pudo buscar el problema"));
            e.printStackTrace();
        }
    }

    /**
     * Elimina un problema usando el identificador indicado en {@link #idEliminar}.
     */
    public void eliminarProblemaPorId() {
        if (idEliminar != null) {
            String respuesta = ProblemaService.doDelete("http://localhost:8081/problema/" + idEliminar);
            mostrarMensaje(respuesta);
            cargarProblemas();
            idEliminar = null;
        } else {
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_WARN, "Error", "Debes ingresar un ID válido"));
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
     * Asigna como problema seleccionado el objeto pasado desde la interfaz JSF.
     *
     * @param event evento de acción con el problema como atributo.
     */
    public void seleccionarProblema(ActionEvent event) {
        this.problemaSeleccionado = (ProblemaDTO) event.getComponent().getAttributes().get("problema");
    }
    
    
    public List<ProblemaDTO> getProblemas() {
        return problemas;
    }

    public Long getIdActualizar() {
		return idActualizar;
	}

	public void setIdActualizar(Long idActualizar) {
		this.idActualizar = idActualizar;
	}

	public void setProblemas(List<ProblemaDTO> problemas) {
        this.problemas = problemas;
    }

    public ProblemaDTO getProblemaNuevo() {
        return problemaNuevo;
    }

    public void setProblemaNuevo(ProblemaDTO problemaNuevo) {
        this.problemaNuevo = problemaNuevo;
    }

    public ProblemaDTO getProblemaSeleccionado() {
        return problemaSeleccionado;
    }

    public void setProblemaSeleccionado(ProblemaDTO problemaSeleccionado) {
        this.problemaSeleccionado = problemaSeleccionado;
    }

    public Long getIdEliminar() {
        return idEliminar;
    }

    public void setIdEliminar(Long idEliminar) {
        this.idEliminar = idEliminar;
    }
}

