package tp2.modelo;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class GrafoCompletoTest {
    
    @Test
    void grafoConDosUsuarios() {
        Usuario usuarioA = new Usuario("A", 1, 2, 3, 4);
        Usuario usuarioB = new Usuario("B", 2, 3, 4, 5);
        
        GrafoCompleto grafo = new GrafoCompleto(List.of(usuarioA, usuarioB));
        
        assertEquals(2, grafo.getUsuarios().size());
        assertEquals(1, grafo.getAristas().size());
        assertTrue(grafo.getUsuarios().contains(usuarioA));
        assertTrue(grafo.getUsuarios().contains(usuarioB));
    }
    
    @Test
    void grafoConTresUsuarios() {
        Usuario usuarioA = new Usuario("A", 1, 1, 1, 1);
        Usuario usuarioB = new Usuario("B", 2, 2, 2, 2);
        Usuario usuarioC = new Usuario("C", 3, 3, 3, 3);
        
        GrafoCompleto grafo = new GrafoCompleto(List.of(usuarioA, usuarioB, usuarioC));
        
        assertEquals(3, grafo.getUsuarios().size());
        assertEquals(3, grafo.getAristas().size()); // n*(n-1)/2 = 3*2/2 = 3
    }
    
    @Test
    void grafoConCuatroUsuarios() {
        Usuario usuarioA = new Usuario("A", 1, 1, 1, 1);
        Usuario usuarioB = new Usuario("B", 2, 2, 2, 2);
        Usuario usuarioC = new Usuario("C", 3, 3, 3, 3);
        Usuario usuarioD = new Usuario("D", 4, 4, 4, 4);
        
        GrafoCompleto grafo = new GrafoCompleto(List.of(usuarioA, usuarioB, usuarioC, usuarioD));
        
        assertEquals(4, grafo.getUsuarios().size());
        assertEquals(6, grafo.getAristas().size()); // n*(n-1)/2 = 4*3/2 = 6
    }
    
    @Test
    void pesosCorrectos() {
        Usuario usuarioA = new Usuario("A", 1, 1, 1, 1);
        Usuario usuarioB = new Usuario("B", 3, 3, 3, 3);
        
        GrafoCompleto grafo = new GrafoCompleto(List.of(usuarioA, usuarioB));
        List<Arista> aristas = grafo.getAristas();
        
        assertEquals(1, aristas.size());
        assertEquals(8, aristas.get(0).peso); // |1-3| + |1-3| + |1-3| + |1-3| = 8
    }
    
    @Test
    void grafoVacio() {
        GrafoCompleto grafo = new GrafoCompleto(List.of());
        
        assertEquals(0, grafo.getUsuarios().size());
        assertEquals(0, grafo.getAristas().size());
    }
}
