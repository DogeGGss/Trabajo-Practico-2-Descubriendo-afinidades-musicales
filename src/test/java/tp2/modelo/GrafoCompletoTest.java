package tp2.modelo;

import org.junit.jupiter.api.Test;
import tp2.modelo.grafo.Arista;
import tp2.modelo.grafo.Grafo;

import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class GrafoCompletoTest {
    
    @Test
    void grafoConDosUsuarios() {
        Usuario usuarioA = new Usuario("A", 1, 2, 3, 4);
        Usuario usuarioB = new Usuario("B", 2, 3, 4, 5);
        
        Grafo<Usuario> grafo = GrafoCompleto.construir(List.of(usuarioA, usuarioB));
        
        assertEquals(2, grafo.cantidadNodos());
        assertEquals(1, grafo.cantidadAristas());
        assertTrue(grafo.getNodos().contains(usuarioA));
        assertTrue(grafo.getNodos().contains(usuarioB));
    }
    
    @Test
    void grafoConTresUsuarios() {
        Usuario usuarioA = new Usuario("A", 1, 1, 1, 1);
        Usuario usuarioB = new Usuario("B", 2, 2, 2, 2);
        Usuario usuarioC = new Usuario("C", 3, 3, 3, 3);
        
        Grafo<Usuario> grafo = GrafoCompleto.construir(List.of(usuarioA, usuarioB, usuarioC));
        
        assertEquals(3, grafo.cantidadNodos());
        assertEquals(3, grafo.cantidadAristas()); // n*(n-1)/2 = 3*2/2 = 3
    }
    
    @Test
    void grafoConCuatroUsuarios() {
        Usuario usuarioA = new Usuario("A", 1, 1, 1, 1);
        Usuario usuarioB = new Usuario("B", 2, 2, 2, 2);
        Usuario usuarioC = new Usuario("C", 3, 3, 3, 3);
        Usuario usuarioD = new Usuario("D", 4, 4, 4, 4);
        
        Grafo<Usuario> grafo = GrafoCompleto.construir(List.of(usuarioA, usuarioB, usuarioC, usuarioD));
        
        assertEquals(4, grafo.cantidadNodos());
        assertEquals(6, grafo.cantidadAristas()); // n*(n-1)/2 = 4*3/2 = 6
    }
    
    @Test
    void pesosCorrectos() {
        Usuario usuarioA = new Usuario("A", 1, 1, 1, 1);
        Usuario usuarioB = new Usuario("B", 3, 3, 3, 3);
        
        Grafo<Usuario> grafo = GrafoCompleto.construir(List.of(usuarioA, usuarioB));
        List<Arista<Usuario>> aristas = grafo.getAristas();
        
        assertEquals(1, aristas.size());
        assertEquals(8, aristas.get(0).getPeso()); // |1-3| + |1-3| + |1-3| + |1-3| = 8
    }
    
    @Test
    void grafoVacio() {
        Grafo<Usuario> grafo = GrafoCompleto.construir(List.of());
        
        assertEquals(0, grafo.cantidadNodos());
        assertEquals(0, grafo.cantidadAristas());
    }
    
    @Test
    void grafoConUnSoloUsuario() {
        Usuario usuarioA = new Usuario("A", 1, 1, 1, 1);
        
        Grafo<Usuario> grafo = GrafoCompleto.construir(List.of(usuarioA));
        
        assertEquals(1, grafo.cantidadNodos());
        assertEquals(0, grafo.cantidadAristas()); // Un solo nodo no tiene aristas
    }
    
    @Test
    void todasLasAristasConectanParesDiferentes() {
        Usuario usuarioA = new Usuario("A", 1, 1, 1, 1);
        Usuario usuarioB = new Usuario("B", 2, 2, 2, 2);
        Usuario usuarioC = new Usuario("C", 3, 3, 3, 3);
        
        Grafo<Usuario> grafo = GrafoCompleto.construir(List.of(usuarioA, usuarioB, usuarioC));
        
        assertEquals(3, grafo.cantidadAristas());
        
        // Verificar que cada arista conecta dos usuarios diferentes
        for (Arista<Usuario> arista : grafo.getAristas()) {
            assertNotEquals(arista.getNodoA(), arista.getNodoB());
        }
    }
}
