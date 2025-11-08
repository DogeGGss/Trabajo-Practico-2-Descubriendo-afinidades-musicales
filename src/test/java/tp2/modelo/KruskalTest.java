package tp2.modelo;

import org.junit.jupiter.api.Test;
import tp2.modelo.grafo.Arista;
import tp2.modelo.grafo.Grafo;
import tp2.modelo.grafo.Kruskal;

import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class KruskalTest {
    
    @Test
    void mstConDosUsuarios() {
        Usuario usuarioA = new Usuario("A", 1, 1, 1, 1);
        Usuario usuarioB = new Usuario("B", 2, 2, 2, 2);
        
        Grafo<Usuario> grafo = GrafoCompleto.construir(List.of(usuarioA, usuarioB));
        Kruskal kruskal = new Kruskal();
        Grafo<Usuario> mst = kruskal.calcularMST(grafo);
        
        assertEquals(1, mst.cantidadAristas());
        assertEquals(2, mst.cantidadNodos());
        assertTrue(mst.getNodos().contains(usuarioA));
        assertTrue(mst.getNodos().contains(usuarioB));
    }
    
    @Test
    void mstConTresUsuarios() {
        Usuario usuarioA = new Usuario("A", 1, 1, 1, 1);
        Usuario usuarioB = new Usuario("B", 2, 2, 2, 2);
        Usuario usuarioC = new Usuario("C", 3, 3, 3, 3);
        
        Grafo<Usuario> grafo = GrafoCompleto.construir(List.of(usuarioA, usuarioB, usuarioC));
        Kruskal kruskal = new Kruskal();
        Grafo<Usuario> mst = kruskal.calcularMST(grafo);
        
        assertEquals(2, mst.cantidadAristas()); // n-1 aristas en MST
        assertEquals(3, mst.cantidadNodos());
    }
    
    @Test
    void mstConectaTodosLosUsuarios() {
        Usuario usuarioA = new Usuario("A", 1, 1, 1, 1);
        Usuario usuarioB = new Usuario("B", 2, 2, 2, 2);
        Usuario usuarioC = new Usuario("C", 3, 3, 3, 3);
        Usuario usuarioD = new Usuario("D", 4, 4, 4, 4);
        
        Grafo<Usuario> grafo = GrafoCompleto.construir(List.of(usuarioA, usuarioB, usuarioC, usuarioD));
        Kruskal kruskal = new Kruskal();
        Grafo<Usuario> mst = kruskal.calcularMST(grafo);
        
        assertEquals(3, mst.cantidadAristas()); // n-1 aristas en MST
        assertEquals(4, mst.cantidadNodos());
        
        // Verificar que todas las aristas del MST pertenecen al grafo original
        for (Arista<Usuario> aristaMST : mst.getAristas()) {
            assertTrue(grafo.getAristas().contains(aristaMST));
        }
    }
    
    @Test
    void mstOrdenadoPorPeso() {
        Usuario usuarioA = new Usuario("A", 1, 1, 1, 1);
        Usuario usuarioB = new Usuario("B", 2, 2, 2, 2);
        Usuario usuarioC = new Usuario("C", 5, 5, 5, 5);
        
        Grafo<Usuario> grafo = GrafoCompleto.construir(List.of(usuarioA, usuarioB, usuarioC));
        Kruskal kruskal = new Kruskal();
        Grafo<Usuario> mst = kruskal.calcularMST(grafo);
        
        List<Arista<Usuario>> aristas = mst.getAristas();
        // El MST debe tener las aristas de menor peso
        for (int i = 0; i < aristas.size() - 1; i++) {
            assertTrue(aristas.get(i).getPeso() <= aristas.get(i + 1).getPeso());
        }
    }
    
    @Test
    void mstConUnSoloNodo() {
        Usuario usuarioA = new Usuario("A", 1, 1, 1, 1);
        
        Grafo<Usuario> grafo = GrafoCompleto.construir(List.of(usuarioA));
        Kruskal kruskal = new Kruskal();
        Grafo<Usuario> mst = kruskal.calcularMST(grafo);
        
        assertEquals(0, mst.cantidadAristas()); // Un solo nodo no tiene aristas
        assertEquals(1, mst.cantidadNodos());
    }
}
