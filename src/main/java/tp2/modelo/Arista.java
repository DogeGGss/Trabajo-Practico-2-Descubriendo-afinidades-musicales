package tp2.modelo;

public class Arista implements Comparable<Arista> {
    public final Usuario usuarioA;
    public final Usuario usuarioB;
    public final int peso;

    public Arista(Usuario usuarioA, Usuario usuarioB, int peso) {
        this.usuarioA = usuarioA;
        this.usuarioB = usuarioB;
        this.peso = peso;
    }

    @Override
    public int compareTo(Arista otra) { return Integer.compare(this.peso, otra.peso); }
}


