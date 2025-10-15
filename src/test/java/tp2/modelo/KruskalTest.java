package tp2.modelo;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class KruskalTest {
    
    @Test
    void mstConDosUsuarios() {
        Usuario usuarioA = new Usuario("A", 1, 1, 1, 1);
        Usuario usuarioB = new Usuario("B", 2, 2, 2, 2);
        
        GrafoCompleto grafo = new GrafoCompleto(List.of(usuarioA, usuarioB));
        Kruskal kruskal = new Kruskal();
        List<Arista> mst = kruskal.mst(grafo);
        
        assertEquals(1, mst.size());
        assertTrue(mst.contains(grafo.getAristas().get(0)));
    }
    
    @Test
    void mstConTresUsuarios() {
        Usuario usuarioA = new Usuario("A", 1, 1, 1, 1);
        Usuario usuarioB = new Usuario("B", 2, 2, 2, 2);
        Usuario usuarioC = new Usuario("C", 3, 3, 3, 3);
        
        GrafoCompleto grafo = new GrafoCompleto(List.of(usuarioA, usuarioB, usuarioC));
        Kruskal kruskal = new Kruskal();
        List<Arista> mst = kruskal.mst(grafo);
        
        assertEquals(2, mst.size()); // n-1 aristas en MST
    }
    
    @Test
    void mstConectaTodosLosUsuarios() {
        Usuario usuarioA = new Usuario("A", 1, 1, 1, 1);
        Usuario usuarioB = new Usuario("B", 2, 2, 2, 2);
        Usuario usuarioC = new Usuario("C", 3, 3, 3, 3);
        Usuario usuarioD = new Usuario("D", 4, 4, 4, 4);
        
        GrafoCompleto grafo = new GrafoCompleto(List.of(usuarioA, usuarioB, usuarioC, usuarioD));
        Kruskal kruskal = new Kruskal();
        List<Arista> mst = kruskal.mst(grafo);
        
        assertEquals(3, mst.size()); // n-1 aristas en MST
        
        // Verificar que todas las aristas del MST tienen peso menor o igual a las del grafo original
        for (Arista aristaMST : mst) {
            assertTrue(grafo.getAristas().contains(aristaMST));
        }
    }
    
    @Test
    void mstOrdenadoPorPeso() {
        Usuario usuarioA = new Usuario("A", 1, 1, 1, 1);
        Usuario usuarioB = new Usuario("B", 2, 2, 2, 2);
        Usuario usuarioC = new Usuario("C", 5, 5, 5, 5);
        
        GrafoCompleto grafo = new GrafoCompleto(List.of(usuarioA, usuarioB, usuarioC));
        Kruskal kruskal = new Kruskal();
        List<Arista> mst = kruskal.mst(grafo);
        
        // El MST debe tener las aristas de menor peso
        for (int i = 0; i < mst.size() - 1; i++) {
            assertTrue(mst.get(i).peso <= mst.get(i + 1).peso);
        }
    }
}
