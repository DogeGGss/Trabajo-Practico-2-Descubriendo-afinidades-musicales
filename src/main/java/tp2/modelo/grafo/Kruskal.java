package tp2.modelo.grafo;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementación del algoritmo de Kruskal para encontrar
 * el Árbol Generador Mínimo (MST) de un grafo.
 */
public class Kruskal {
    
    /**
     * Calcula el Árbol Generador Mínimo (MST) del grafo dado usando el algoritmo de Kruskal.
     * 
     * @param <N> Tipo de los nodos del grafo
     * @param grafo Grafo del cual se calculará el MST
     * @return Un nuevo grafo que representa el MST del grafo original
     */
    public <N> Grafo<N> calcularMST(Grafo<N> grafo) {
        if (grafo == null) {
            throw new IllegalArgumentException("El grafo no puede ser null");
        }
        
        // Ordenar aristas por peso
        List<Arista<N>> aristasOrdenadas = grafo.getAristas().stream()
            .sorted()
            .collect(Collectors.toList());
        
        // Inicializar estructura Union-Find
        ConjuntosDisjuntos<N> conjuntos = new ConjuntosDisjuntos<>(grafo.getNodos());
        
        // Construir el MST
        Grafo<N> mst = new Grafo<>();
        
        // Agregar todos los nodos al MST
        for (N nodo : grafo.getNodos()) {
            mst.agregarNodo(nodo);
        }
        
        // Agregar aristas que no formen ciclos
        for (Arista<N> arista : aristasOrdenadas) {
            if (conjuntos.unir(arista.getNodoA(), arista.getNodoB())) {
                mst.agregarArista(arista);
            }
        }
        
        return mst;
    }
}

