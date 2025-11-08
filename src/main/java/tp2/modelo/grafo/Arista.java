package tp2.modelo.grafo;

/**
 * Representa una arista en un grafo con nodos genéricos.
 * @param <N> Tipo de los nodos del grafo
 */
public class Arista<N> implements Comparable<Arista<N>> {
    private final N nodoA;
    private final N nodoB;
    private final int peso;

    public Arista(N nodoA, N nodoB, int peso) {
        if (nodoA == null || nodoB == null) {
            throw new IllegalArgumentException("Los nodos no pueden ser null");
        }
        this.nodoA = nodoA;
        this.nodoB = nodoB;
        this.peso = peso;
    }

    public N getNodoA() {
        return nodoA;
    }

    public N getNodoB() {
        return nodoB;
    }

    public int getPeso() {
        return peso;
    }

    @Override
    public int compareTo(Arista<N> otra) {
        return Integer.compare(this.peso, otra.peso);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Arista<?> arista = (Arista<?>) obj;
        return peso == arista.peso &&
               nodoA.equals(arista.nodoA) &&
               nodoB.equals(arista.nodoB);
    }

    @Override
    public int hashCode() {
        return nodoA.hashCode() ^ nodoB.hashCode() ^ Integer.hashCode(peso);
    }

    @Override
    public String toString() {
        return String.format("Arista(%s, %s, peso=%d)", nodoA, nodoB, peso);
    }
}

