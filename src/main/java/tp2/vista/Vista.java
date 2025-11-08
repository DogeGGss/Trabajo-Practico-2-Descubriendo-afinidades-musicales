package tp2.vista;

import tp2.modelo.Usuario;

import java.util.List;
import java.util.Set;

/**
 * Interfaz que define el contrato para las vistas del sistema.
 * Permite desacoplar la implementación de la vista del controlador.
 */
public interface Vista {
    /**
     * Actualiza la lista de usuarios mostrada en la vista.
     */
    void actualizarListaUsuarios();

    /**
     * Muestra los grupos resultantes de la agrupación.
     * @param grupos Lista de conjuntos de usuarios agrupados
     */
    void mostrarGrupos(List<Set<Usuario>> grupos);

    /**
     * Inicia la vista.
     */
    void iniciar();
}

