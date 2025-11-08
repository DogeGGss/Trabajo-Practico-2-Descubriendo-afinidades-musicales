package tp2.controlador;

import tp2.negocio.ServicioUsuarios;
import tp2.modelo.Usuario;
import tp2.vista.Vista;

import java.util.List;
import java.util.Set;

/**
 * Controlador que coordina la interacción entre la vista y el modelo/negocio.
 * Implementa el patrón MVC como mediador entre la capa de presentación y la capa de negocio.
 */
public class Controlador {
    private final ServicioUsuarios servicioUsuarios;
    private Vista vista;

    public Controlador(ServicioUsuarios servicioUsuarios) {
        if (servicioUsuarios == null) {
            throw new IllegalArgumentException("El servicio de usuarios no puede ser null");
        }
        this.servicioUsuarios = servicioUsuarios;
    }

    /**
     * Establece la vista asociada a este controlador.
     */
    public void setVista(Vista vista) {
        this.vista = vista;
    }

    /**
     * Agrega un usuario a través del servicio de negocio.
     */
    public void agregarUsuario(Usuario usuario) {
        servicioUsuarios.agregarUsuario(usuario);
        if (vista != null) {
            vista.actualizarListaUsuarios();
        }
    }

    /**
     * Retorna la lista de usuarios.
     */
    public List<Usuario> obtenerUsuarios() {
        return servicioUsuarios.obtenerUsuarios();
    }

    /**
     * Solicita la agrupación de usuarios y notifica a la vista.
     */
    public List<Set<Usuario>> agruparUsuarios() {
        List<Set<Usuario>> grupos = servicioUsuarios.agruparEnDos();
        if (vista != null) {
            vista.mostrarGrupos(grupos);
        }
        return grupos;
    }

    /**
     * Elimina todos los usuarios.
     */
    public void limpiarUsuarios() {
        servicioUsuarios.limpiarUsuarios();
        if (vista != null) {
            vista.actualizarListaUsuarios();
        }
    }
}
