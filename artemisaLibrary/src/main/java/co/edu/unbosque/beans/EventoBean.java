package co.edu.unbosque.beans;

import java.io.Serializable;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import org.primefaces.event.SelectEvent;
import org.primefaces.model.DefaultScheduleEvent;
import org.primefaces.model.DefaultScheduleModel;
import org.primefaces.model.ScheduleModel;

import co.edu.unbosque.model.EventoDTO;
import co.edu.unbosque.service.EventoService;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

/**
 * Bean de presentación para gestionar los eventos en la vista JSF con PrimeFaces.
 * <p>
 * Proporciona métodos para cargar, crear, actualizar, eliminar y buscar eventos
 * consumiendo el servicio REST de {@link EventoService}.
 * Además, administra el modelo de calendario usado en el componente 
 * {@code <p:schedule>} de PrimeFaces.
 * </p>
 */
@Named("eventoBean")
@ViewScoped
public class EventoBean implements Serializable {

	
    private static final long serialVersionUID = 1L;
    
    /**
     * Modelo de eventos usado por el componente de calendario (PrimeFaces Schedule).
     */
    private ScheduleModel eventModel;

    /**
     * Lista de todos los eventos obtenidos desde el servicio.
     */
    private List<EventoDTO> eventos = new ArrayList<>();
    /**
     * Evento en construcción para ser creado.
     */
    private EventoDTO eventoNuevo = new EventoDTO();
    /**
     * Evento actualmente seleccionado en la vista.
     */
    private EventoDTO eventoSeleccionado = new EventoDTO();
    /**
     * Identificador del evento a eliminar.
     */

    private Long idEliminar;
    /**
     * Identificador del evento a actualizar.
     */
    private Long idActualizar;

    /**
     * Constructor que inicializa el bean cargando los eventos existentes.
     */
    public EventoBean() {
        cargarEventos();
    }

    /**
     * Carga todos los eventos desde el servicio REST y los transforma
     * en objetos {@link DefaultScheduleEvent} para el calendario.
     */
    public void cargarEventos() {
        eventos = EventoService.doGetAll("http://localhost:8081/evento");

        eventModel = new DefaultScheduleModel();

        if (eventos != null) {
        	for (EventoDTO e : eventos) {
        	    if (e.getFechaInicio() != null) {
        	        DefaultScheduleEvent<?> ev = DefaultScheduleEvent.builder()
        	                .title(e.getTitulo())
        	                .description(e.getDescripcion())
        	                .startDate(e.getFechaInicio())
        	                .endDate(e.getFechaInicio().plusHours(1)) // ahora seguro no es null
        	                .data(e)
        	                .build();
        	        eventModel.addEvent(ev);
        	    } else {
        	        System.out.println("Evento sin fechaInicio: " + e.getTitulo());
        	    }
        	}
        }
    }

    /**
     * Envía un nuevo evento al servicio REST para crearlo.
     * Tras la creación, recarga la lista de eventos y reinicia el objeto temporal.
     */
    public void crearEvento() {
        String json = EventoService.getGson().toJson(eventoNuevo);
        String respuesta = EventoService.doPost("http://localhost:8081/evento", json);
        mostrarMensaje(respuesta);
        cargarEventos();
        eventoNuevo = new EventoDTO();
    }

    /**
     * Actualiza el evento actualmente seleccionado.
     * Verifica que el evento tenga un ID válido antes de enviarlo al servicio.
     */
    public void actualizarEvento() {
        if (eventoSeleccionado != null && eventoSeleccionado.getId() != null) {
            String json = EventoService.getGson().toJson(eventoSeleccionado);
            String respuesta = EventoService.doPut("http://localhost:8081/evento/" + eventoSeleccionado.getId(), json);
            mostrarMensaje(respuesta);
            cargarEventos();
        }
    }

    /**
     * Elimina un evento usando el identificador proporcionado en {@link #idEliminar}.
     */
    public void eliminarEventoPorId() {
        if (idEliminar != null) {
            String respuesta = EventoService.doDelete("http://localhost:8081/evento/" + idEliminar);
            mostrarMensaje(respuesta);
            cargarEventos();
            idEliminar = null;
        } else {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_WARN, "Error", "Debes ingresar un ID válido"));
        }
    }

    /**
     * Busca un evento específico por su ID y lo asigna como {@link #eventoSeleccionado}.
     *
     * @param id identificador del evento a buscar.
     */
    public void buscarEventoPorId(Long id) {
        try {
            EventoDTO ev = EventoService.doGetById("http://localhost:8081/evento/" + id);
            if (ev != null) {
                this.eventoSeleccionado = ev;
            } else {
                FacesContext.getCurrentInstance().addMessage(null,
                        new FacesMessage(FacesMessage.SEVERITY_WARN, "No encontrado", "No existe un evento con ese ID"));
            }
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "No se pudo buscar el evento"));
            e.printStackTrace();
        }
    }

    /**
     * Muestra un mensaje en la vista basado en la respuesta del servicio REST.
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
     * Maneja la selección de un evento en el calendario.
     *
     * @param selectEvent evento de selección proporcionado por PrimeFaces.
     */
    public void onEventSelect(SelectEvent<DefaultScheduleEvent<?>> selectEvent) {
        DefaultScheduleEvent<?> scheduleEvent = selectEvent.getObject();
        this.eventoSeleccionado = (EventoDTO) scheduleEvent.getData();
    }
    
    

    /**
     * Devuelve la fecha de inicio del evento seleccionado en formato legible.
     *
     * @return fecha formateada como {@code dd/MM/yyyy HH:mm}, o cadena vacía si no existe.
     */
    
    public String getStartDateFormatted() {
        if (eventoSeleccionado != null && eventoSeleccionado.getFechaInicio() != null) {
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            return eventoSeleccionado.getFechaInicio().format(fmt);
        }
        return "";
    }
    
    

    public List<EventoDTO> getEventos() {
        return eventos;
    }

    public EventoDTO getEventoNuevo() {
        return eventoNuevo;
    }

    public void setEventoNuevo(EventoDTO eventoNuevo) {
        this.eventoNuevo = eventoNuevo;
    }

    public EventoDTO getEventoSeleccionado() {
        return eventoSeleccionado;
    }

    public void setEventoSeleccionado(EventoDTO eventoSeleccionado) {
        this.eventoSeleccionado = eventoSeleccionado;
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

	public ScheduleModel getEventModel() {
		return eventModel;
	}

	public void setEventModel(ScheduleModel eventModel) {
		this.eventModel = eventModel;
	}

	public void setEventos(List<EventoDTO> eventos) {
		this.eventos = eventos;
	}
	
	/**
     * Devuelve la URL del evento seleccionado, o un {@code "#"} si no existe.
     *
     * @return URL del evento seleccionado o enlace vacío.
     */
	public String getEventoUrl() {
	    if (eventoSeleccionado != null && eventoSeleccionado.getUrl() != null) {
	        return eventoSeleccionado.getUrl();
	    }
	    return "#"; 
	}
    
    
}
