package tp2.negocio;

import tp2.modelo.Agrupador;
import tp2.modelo.Usuario;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/**
 * Servicio de negocio que gestiona la lógica de usuarios y agrupación.
 * Esta es la capa de negocio que maneja las operaciones del dominio.
 */
public class ServicioUsuarios {
    private final List<Usuario> listaDeUsuarios = new ArrayList<>();
    private final Agrupador agrupador = new Agrupador();

    /**
     * Agrega un usuario a la lista.
     */
    public void agregarUsuario(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("El usuario no puede ser null");
        }
        listaDeUsuarios.add(usuario);
    }

    /**
     * Retorna una vista no modificable de la lista de usuarios.
     */
    public List<Usuario> obtenerUsuarios() {
        return Collections.unmodifiableList(listaDeUsuarios);
    }

    /**
     * Agrupa los usuarios en dos grupos basándose en sus afinidades musicales.
     * @return Lista con dos conjuntos de usuarios
     */
    public List<Set<Usuario>> agruparEnDos() {
        return agrupador.agruparEnDos(listaDeUsuarios);
    }

    /**
     * Elimina todos los usuarios.
     */
    public void limpiarUsuarios() {
        listaDeUsuarios.clear();
    }

    /**
     * Retorna la cantidad de usuarios registrados.
     */
    public int cantidadUsuarios() {
        return listaDeUsuarios.size();
    }
}

