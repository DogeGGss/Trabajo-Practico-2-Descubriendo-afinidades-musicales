package tp2.modelo;

import org.junit.jupiter.api.Test;
import tp2.modelo.grafo.Arista;
import static org.junit.jupiter.api.Assertions.*;

public class AristaTest {
    
    @Test
    void constructorYAccesos() {
        Usuario usuarioA = new Usuario("A", 1, 2, 3, 4);
        Usuario usuarioB = new Usuario("B", 2, 3, 4, 5);
        Arista<Usuario> arista = new Arista<>(usuarioA, usuarioB, 10);
        
        assertEquals(usuarioA, arista.getNodoA());
        assertEquals(usuarioB, arista.getNodoB());
        assertEquals(10, arista.getPeso());
    }
    
    @Test
    void comparacionMenor() {
        Usuario usuarioA = new Usuario("A", 1, 1, 1, 1);
        Usuario usuarioB = new Usuario("B", 2, 2, 2, 2);
        
        Arista<Usuario> arista1 = new Arista<>(usuarioA, usuarioB, 5);
        Arista<Usuario> arista2 = new Arista<>(usuarioA, usuarioB, 10);
        
        assertTrue(arista1.compareTo(arista2) < 0);
    }
    
    @Test
    void comparacionMayor() {
        Usuario usuarioA = new Usuario("A", 1, 1, 1, 1);
        Usuario usuarioB = new Usuario("B", 2, 2, 2, 2);
        
        Arista<Usuario> arista1 = new Arista<>(usuarioA, usuarioB, 15);
        Arista<Usuario> arista2 = new Arista<>(usuarioA, usuarioB, 10);
        
        assertTrue(arista1.compareTo(arista2) > 0);
    }
    
    @Test
    void comparacionIgual() {
        Usuario usuarioA = new Usuario("A", 1, 1, 1, 1);
        Usuario usuarioB = new Usuario("B", 2, 2, 2, 2);
        
        Arista<Usuario> arista1 = new Arista<>(usuarioA, usuarioB, 10);
        Arista<Usuario> arista2 = new Arista<>(usuarioA, usuarioB, 10);
        
        assertEquals(0, arista1.compareTo(arista2));
    }
    
    @Test
    void igualdad() {
        Usuario usuarioA = new Usuario("A", 1, 1, 1, 1);
        Usuario usuarioB = new Usuario("B", 2, 2, 2, 2);
        
        Arista<Usuario> arista1 = new Arista<>(usuarioA, usuarioB, 10);
        Arista<Usuario> arista2 = new Arista<>(usuarioA, usuarioB, 10);
        
        assertEquals(arista1, arista2);
        assertEquals(arista1.hashCode(), arista2.hashCode());
    }
    
    @Test
    void lanzarExcepcionConNodoNull() {
        Usuario usuarioA = new Usuario("A", 1, 1, 1, 1);
        
        assertThrows(IllegalArgumentException.class, () -> {
            new Arista<>(null, usuarioA, 10);
        });
        
        assertThrows(IllegalArgumentException.class, () -> {
            new Arista<>(usuarioA, null, 10);
        });
    }
}
