package co.edu.unbosque.beans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import co.edu.unbosque.model.LibroDTO;
import co.edu.unbosque.service.LibroService;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ActionEvent;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

/**
 * Bean de presentación para la gestión de libros en la vista JSF.
 * <p>
 * Se conecta con {@link LibroService} para realizar operaciones CRUD
 * (crear, leer, actualizar, eliminar) sobre los libros a través del
 * servicio REST. También administra la interacción con la interfaz gráfica
 * mostrando mensajes al usuario y controlando el libro seleccionado.
 * </p>
 */
@Named("libroBean")
@ViewScoped
public class LibroBean implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * Lista de todos los libros cargados desde el servicio.
     */
    private List<LibroDTO> libros = new ArrayList<>();
    /**
     * Libro en construcción para ser creado.
     */
    private LibroDTO libroNuevo = new LibroDTO();
    /**
     * Libro actualmente seleccionado en la vista.
     */
    private LibroDTO libroSeleccionado = new LibroDTO();
    /**
     * Identificador de un libro que se desea eliminar directamente.
     */
    private Long idEliminar;

    /**
     * Constructor que inicializa el bean cargando los libros existentes.
     */
    public LibroBean() {
        cargarLibros();
    }

    /**
     * Carga todos los libros desde el servicio REST.
     */

    public void cargarLibros() {
        libros = LibroService.doGetAll("http://localhost:8081/libro");
    }

    /**
     * Envía un nuevo libro al servicio REST para crearlo.
     * Tras la creación, recarga la lista y reinicia el objeto temporal.
     */
    public void crearLibro() {
        String json = new com.google.gson.Gson().toJson(libroNuevo);
        String respuesta = LibroService.doPost("http://localhost:8081/libro", json);
        mostrarMensaje(respuesta);
        cargarLibros();
        libroNuevo = new LibroDTO();
    }

    /**
     * Actualiza el libro actualmente seleccionado.
     * Verifica que exista un ID válido antes de enviarlo al servicio.
     */
    public void actualizarLibro() {
        if (libroSeleccionado != null) {
            System.out.println("ID a actualizar: " + libroSeleccionado.getId());
            String json = new com.google.gson.Gson().toJson(libroSeleccionado);
            String respuesta = LibroService.doPut("http://localhost:8081/libro/" + libroSeleccionado.getId(), json);
            mostrarMensaje(respuesta);
            cargarLibros();
        }
    }

    /**
     * Elimina el libro actualmente seleccionado en la vista.
     */
    public void eliminarLibro() {
        if (libroSeleccionado != null) {
            String respuesta = LibroService.doDelete("http://localhost:8081/libro/" + libroSeleccionado.getId());
            mostrarMensaje(respuesta);
            cargarLibros();
            libroSeleccionado = null;
        }
    }

    /**
     * Busca un libro específico por su identificador y lo asigna como seleccionado.
     *
     * @param id identificador del libro a buscar.
     */
    public void buscarLibroPorId(Long id) {
        try {
            LibroDTO libro = LibroService.doGetById("http://localhost:8081/libro/" + id);
            if (libro != null) {
                this.libroSeleccionado = libro;
            } else {
                FacesContext.getCurrentInstance().addMessage(null,
                        new FacesMessage(FacesMessage.SEVERITY_WARN, "No encontrado", "No existe un libro con ese ID"));
            }
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "No se pudo buscar el libro"));
            e.printStackTrace();
        }
    }


    /**
     * Elimina un libro usando directamente el identificador indicado en {@link #idEliminar}.
     */
    public void eliminarLibroPorId() {
        if (idEliminar != null) {
            String respuesta = LibroService.doDelete("http://localhost:8081/libro/" + idEliminar);
            mostrarMensaje(respuesta);
            cargarLibros();
            idEliminar = null;
        } else {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_WARN, "Error", "Debes ingresar un ID válido"));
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
     * Asigna como libro seleccionado el objeto pasado desde la interfaz JSF.
     *
     * @param event evento de acción con el libro como atributo.
     */
    public void seleccionarLibro(ActionEvent event) {
        this.libroSeleccionado = (LibroDTO) event.getComponent().getAttributes().get("libro");
    }

    public List<LibroDTO> getLibros() {
        return libros;
    }

    public void setLibros(List<LibroDTO> libros) {
        this.libros = libros;
    }

    public LibroDTO getLibroNuevo() {
        return libroNuevo;
    }

    public void setLibroNuevo(LibroDTO libroNuevo) {
        this.libroNuevo = libroNuevo;
    }

    public LibroDTO getLibroSeleccionado() {
        return libroSeleccionado;
    }

    public void setLibroSeleccionado(LibroDTO libroSeleccionado) {
        this.libroSeleccionado = libroSeleccionado;
    }

    public Long getIdEliminar() {
        return idEliminar;
    }

    public void setIdEliminar(Long idEliminar) {
        this.idEliminar = idEliminar;
    }
}

