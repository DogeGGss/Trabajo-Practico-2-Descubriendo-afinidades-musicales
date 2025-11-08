package tp2.modelo;

import tp2.modelo.grafo.Grafo;

import java.util.List;

/**
 * Construye un grafo completo a partir de una lista de usuarios,
 * donde cada par de usuarios está conectado por una arista
 * cuyo peso es la diferencia de similaridad entre ellos.
 */
public class GrafoCompleto {
    
    /**
     * Construye un grafo completo donde cada par de usuarios
     * está conectado por una arista con peso igual a la diferencia
     * de similaridad entre ellos.
     */
    public static Grafo<Usuario> construir(List<Usuario> usuarios) {
        if (usuarios == null) {
            throw new IllegalArgumentException("La lista de usuarios no puede ser null");
        }
        
        Grafo<Usuario> grafo = new Grafo<>();
        
        // Agregar todos los usuarios como nodos
        for (Usuario usuario : usuarios) {
            grafo.agregarNodo(usuario);
        }
        
        // Agregar aristas entre todos los pares de usuarios
        for (int i = 0; i < usuarios.size(); i++) {
            for (int j = i + 1; j < usuarios.size(); j++) {
                Usuario usuarioA = usuarios.get(i);
                Usuario usuarioB = usuarios.get(j);
                int peso = Similaridad.entre(usuarioA, usuarioB);
                grafo.agregarArista(usuarioA, usuarioB, peso);
            }
        }
        
        return grafo;
    }
}

