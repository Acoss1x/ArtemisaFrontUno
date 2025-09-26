package co.edu.unbosque.beans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import co.edu.unbosque.model.LinkValiosoDTO;
import co.edu.unbosque.service.LinkValiosoService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

/**
 * Bean de presentación para la gestión de enlaces valiosos en la vista JSF.
 * <p>
 * Interactúa con el servicio REST de {@link LinkValiosoService} para realizar
 * operaciones CRUD sobre los enlaces. Administra la lista de enlaces cargados,
 * el enlace actualmente seleccionado y el proceso de creación o eliminación.
 * </p>
 */
@Named("linkBean")
@ViewScoped
public class LinkValiosoBean implements Serializable {

	private static final long serialVersionUID = 1L;

	/**
     * Lista de todos los enlaces valiosos cargados desde el servicio.
     */
	private List<LinkValiosoDTO> links = new ArrayList<>();
	/**
     * Enlace en construcción para ser creado.
     */
	private LinkValiosoDTO linkNuevo = new LinkValiosoDTO();
	/**
     * Enlace actualmente seleccionado en la vista.
     */
	private LinkValiosoDTO linkSeleccionado = new LinkValiosoDTO();
	 /**
     * Identificador del enlace que se desea eliminar directamente.
     */
	private Long idEliminar;
	/**
     * Identificador del enlace que se desea actualizar.
     */
	private Long idActualizar;

	/**
     * Inicializa el bean cargando los enlaces al construirse.
     */
	@PostConstruct
	public void init() {
		cargarLinks();
	}

	/**
     * Carga todos los enlaces desde el servicio REST.
     * Si la respuesta es nula, asigna una lista vacía.
     */
	public void cargarLinks() {
		links = LinkValiosoService.doGetAll("http://localhost:8081/link");
		if (links == null) {
			links = Collections.emptyList();
		}
	}

	/**
     * Envía un nuevo enlace al servicio REST para crearlo.
     * Tras la creación, recarga la lista y reinicia el objeto temporal.
     */
	public void crearLink() {
		String respuesta = LinkValiosoService.doPost("http://localhost:8081/link", linkNuevo);
		mostrarMensaje(respuesta);
		cargarLinks();
		linkNuevo = new LinkValiosoDTO();
	}

	/**
     * Actualiza el enlace actualmente seleccionado.
     * Verifica que tenga un identificador válido antes de enviarlo al servicio.
     */
	public void actualizarLink() {
		if (linkSeleccionado != null && linkSeleccionado.getId() != null) {
			String respuesta = LinkValiosoService.doPut("http://localhost:8081/link/" + linkSeleccionado.getId(),
					linkSeleccionado);
			mostrarMensaje(respuesta);
			cargarLinks();
		}
	}

	/**
     * Elimina un enlace usando el identificador indicado en {@link #idEliminar}.
     */
	public void eliminarLinkPorId() {
		if (idEliminar != null) {
			String respuesta = LinkValiosoService.doDelete("http://localhost:8081/link/" + idEliminar);
			mostrarMensaje(respuesta);
			cargarLinks();
			idEliminar = null;
		}
	}

	/**
     * Busca un enlace por su identificador y lo asigna como {@link #linkSeleccionado}.
     *
     * @param id identificador del enlace a buscar.
     */
	public void buscarLinkPorId(Long id) {
		LinkValiosoDTO link = LinkValiosoService.doGetById("http://localhost:8081/link/" + id);
		if (link != null) {
			this.linkSeleccionado = link;
		} else {
			FacesContext.getCurrentInstance().addMessage(null,
					new FacesMessage(FacesMessage.SEVERITY_WARN, "No encontrado", "No existe un link con ese ID"));
		}
	}

	/**
     * Muestra un mensaje en la vista en función de la respuesta del servicio REST.
     *
     * @param respuesta respuesta recibida del servicio.
     */
	private void mostrarMensaje(String respuesta) {
		FacesMessage.Severity severity = FacesMessage.SEVERITY_INFO;
		if (respuesta.startsWith("4") || respuesta.startsWith("5")) {
			severity = FacesMessage.SEVERITY_ERROR;
		}
		FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(severity, "Respuesta", respuesta));
	}


	public List<LinkValiosoDTO> getLinks() {
		return links;
	}

	public void setLinks(List<LinkValiosoDTO> links) {
		this.links = links;
	}

	public LinkValiosoDTO getLinkNuevo() {
		return linkNuevo;
	}

	public void setLinkNuevo(LinkValiosoDTO linkNuevo) {
		this.linkNuevo = linkNuevo;
	}

	public LinkValiosoDTO getLinkSeleccionado() {
		return linkSeleccionado;
	}

	public void setLinkSeleccionado(LinkValiosoDTO linkSeleccionado) {
		this.linkSeleccionado = linkSeleccionado;
	}

	public Long getIdEliminar() {
		return idEliminar;
	}

	public void setIdEliminar(Long idEliminar) {
		this.idEliminar = idEliminar;
	}

	public Long getIdActualizar() {
		return idActualizar;
	}

	public void setIdActualizar(Long idActualizar) {
		this.idActualizar = idActualizar;
	}
}
