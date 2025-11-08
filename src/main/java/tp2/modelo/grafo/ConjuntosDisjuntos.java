package tp2.modelo.grafo;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * Estructura de datos Union-Find (Disjoint Set Union) genérica.
 * Permite unir conjuntos y encontrar el representante de un elemento de manera eficiente.
 * @param <N> Tipo de los elementos
 */
public class ConjuntosDisjuntos<N> {
    private final Map<N, N> representantePorElemento;
    private final Map<N, Integer> rangoPorElemento;

    /**
     * Crea una estructura de conjuntos disjuntos con los elementos dados.
     * Cada elemento inicialmente forma su propio conjunto.
     */
    public ConjuntosDisjuntos(Set<N> elementos) {
        if (elementos == null) {
            throw new IllegalArgumentException("El conjunto de elementos no puede ser null");
        }
        this.representantePorElemento = new HashMap<>();
        this.rangoPorElemento = new HashMap<>();
        
        for (N elemento : elementos) {
            if (elemento == null) {
                throw new IllegalArgumentException("Los elementos no pueden ser null");
            }
            representantePorElemento.put(elemento, elemento);
            rangoPorElemento.put(elemento, 0);
        }
    }

    /**
     * Encuentra el representante del conjunto al que pertenece el elemento dado.
     * Implementa path compression para optimizar futuras búsquedas.
     */
    public N encontrarRepresentante(N elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("El elemento no puede ser null");
        }
        if (!representantePorElemento.containsKey(elemento)) {
            throw new IllegalArgumentException("El elemento no pertenece a la estructura");
        }
        
        N representante = representantePorElemento.get(elemento);
        if (!representante.equals(elemento)) {
            // Path compression: hacer que el padre apunte directamente al representante
            representantePorElemento.put(elemento, encontrarRepresentante(representante));
        }
        return representantePorElemento.get(elemento);
    }

    /**
     * Une los conjuntos que contienen a los dos elementos dados.
     * Implementa union by rank para mantener la estructura balanceada.
     * @return true si los elementos estaban en conjuntos diferentes y se unieron,
     *         false si ya estaban en el mismo conjunto
     */
    public boolean unir(N elementoA, N elementoB) {
        if (elementoA == null || elementoB == null) {
            throw new IllegalArgumentException("Los elementos no pueden ser null");
        }
        
        N representanteA = encontrarRepresentante(elementoA);
        N representanteB = encontrarRepresentante(elementoB);
        
        if (representanteA.equals(representanteB)) {
            return false; // Ya están en el mismo conjunto
        }
        
        // Union by rank
        int rangoA = rangoPorElemento.get(representanteA);
        int rangoB = rangoPorElemento.get(representanteB);
        
        if (rangoA < rangoB) {
            representantePorElemento.put(representanteA, representanteB);
        } else if (rangoA > rangoB) {
            representantePorElemento.put(representanteB, representanteA);
        } else {
            // Mismo rango: elegir uno como representante y aumentar su rango
            representantePorElemento.put(representanteB, representanteA);
            rangoPorElemento.put(representanteA, rangoA + 1);
        }
        
        return true;
    }

    /**
     * Verifica si dos elementos pertenecen al mismo conjunto.
     */
    public boolean mismoConjunto(N elementoA, N elementoB) {
        return encontrarRepresentante(elementoA).equals(encontrarRepresentante(elementoB));
    }
}

