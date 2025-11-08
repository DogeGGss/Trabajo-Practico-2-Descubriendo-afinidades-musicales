package tp2.modelo.grafo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Representa un grafo genérico con nodos de tipo N.
 * @param <N> Tipo de los nodos del grafo
 */
public class Grafo<N> {
    private final Set<N> nodos;
    private final List<Arista<N>> aristas;

    public Grafo() {
        this.nodos = new HashSet<>();
        this.aristas = new ArrayList<>();
    }

    public Grafo(Set<N> nodos, List<Arista<N>> aristas) {
        this.nodos = new HashSet<>(nodos);
        this.aristas = new ArrayList<>(aristas);
    }

    /**
     * Agrega un nodo al grafo.
     */
    public void agregarNodo(N nodo) {
        if (nodo == null) {
            throw new IllegalArgumentException("El nodo no puede ser null");
        }
        nodos.add(nodo);
    }

    /**
     * Agrega una arista al grafo.
     * Los nodos de la arista se agregan automáticamente si no existen.
     */
    public void agregarArista(Arista<N> arista) {
        if (arista == null) {
            throw new IllegalArgumentException("La arista no puede ser null");
        }
        nodos.add(arista.getNodoA());
        nodos.add(arista.getNodoB());
        aristas.add(arista);
    }

    /**
     * Agrega una arista al grafo creándola a partir de dos nodos y un peso.
     */
    public void agregarArista(N nodoA, N nodoB, int peso) {
        agregarArista(new Arista<>(nodoA, nodoB, peso));
    }

    /**
     * Retorna una vista no modificable del conjunto de nodos.
     */
    public Set<N> getNodos() {
        return Collections.unmodifiableSet(nodos);
    }

    /**
     * Retorna una vista no modificable de la lista de aristas.
     */
    public List<Arista<N>> getAristas() {
        return Collections.unmodifiableList(aristas);
    }

    /**
     * Retorna el número de nodos en el grafo.
     */
    public int cantidadNodos() {
        return nodos.size();
    }

    /**
     * Retorna el número de aristas en el grafo.
     */
    public int cantidadAristas() {
        return aristas.size();
    }

    /**
     * Crea una copia del grafo.
     */
    public Grafo<N> copiar() {
        return new Grafo<>(nodos, aristas);
    }
}

