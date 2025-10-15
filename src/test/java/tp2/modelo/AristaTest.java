package tp2.modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AristaTest {
    
    @Test
    void constructorYAccesos() {
        Usuario usuarioA = new Usuario("A", 1, 2, 3, 4);
        Usuario usuarioB = new Usuario("B", 2, 3, 4, 5);
        Arista arista = new Arista(usuarioA, usuarioB, 10);
        
        assertEquals(usuarioA, arista.usuarioA);
        assertEquals(usuarioB, arista.usuarioB);
        assertEquals(10, arista.peso);
    }
    
    @Test
    void comparacionMenor() {
        Usuario usuarioA = new Usuario("A", 1, 1, 1, 1);
        Usuario usuarioB = new Usuario("B", 2, 2, 2, 2);
        
        Arista arista1 = new Arista(usuarioA, usuarioB, 5);
        Arista arista2 = new Arista(usuarioA, usuarioB, 10);
        
        assertTrue(arista1.compareTo(arista2) < 0);
    }
    
    @Test
    void comparacionMayor() {
        Usuario usuarioA = new Usuario("A", 1, 1, 1, 1);
        Usuario usuarioB = new Usuario("B", 2, 2, 2, 2);
        
        Arista arista1 = new Arista(usuarioA, usuarioB, 15);
        Arista arista2 = new Arista(usuarioA, usuarioB, 10);
        
        assertTrue(arista1.compareTo(arista2) > 0);
    }
    
    @Test
    void comparacionIgual() {
        Usuario usuarioA = new Usuario("A", 1, 1, 1, 1);
        Usuario usuarioB = new Usuario("B", 2, 2, 2, 2);
        
        Arista arista1 = new Arista(usuarioA, usuarioB, 10);
        Arista arista2 = new Arista(usuarioA, usuarioB, 10);
        
        assertEquals(0, arista1.compareTo(arista2));
    }
}
