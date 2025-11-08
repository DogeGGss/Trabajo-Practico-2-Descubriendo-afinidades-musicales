package tp2.modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SimilaridadTest {
    @Test
    void ceroCuandoIguales() {
        Usuario usuarioA = new Usuario("A", 3, 3, 3, 3);
        Usuario usuarioB = new Usuario("B", 3, 3, 3, 3);
        assertEquals(0, Similaridad.entre(usuarioA, usuarioB));
    }
    
    @Test
    void diferenciaEnUnSoloInteres() {
        Usuario usuarioA = new Usuario("A", 1, 3, 3, 3);
        Usuario usuarioB = new Usuario("B", 5, 3, 3, 3);
        assertEquals(4, Similaridad.entre(usuarioA, usuarioB));
    }
    
    @Test
    void diferenciaEnTodosLosIntereses() {
        Usuario usuarioA = new Usuario("A", 1, 1, 1, 1);
        Usuario usuarioB = new Usuario("B", 5, 5, 5, 5);
        assertEquals(16, Similaridad.entre(usuarioA, usuarioB)); // 4+4+4+4 = 16
    }
    
    @Test
    void diferenciaParcial() {
        Usuario usuarioA = new Usuario("A", 2, 3, 4, 5);
        Usuario usuarioB = new Usuario("B", 3, 2, 5, 4);
        // |2-3| + |3-2| + |4-5| + |5-4| = 1 + 1 + 1 + 1 = 4
        assertEquals(4, Similaridad.entre(usuarioA, usuarioB));
    }
    
    @Test
    void diferenciaMinima() {
        Usuario usuarioA = new Usuario("A", 2, 2, 2, 2);
        Usuario usuarioB = new Usuario("B", 3, 3, 3, 3);
        // |2-3| * 4 = 4
        assertEquals(4, Similaridad.entre(usuarioA, usuarioB));
    }
    
    @Test
    void diferenciaMaxima() {
        Usuario usuarioA = new Usuario("A", 1, 1, 1, 1);
        Usuario usuarioB = new Usuario("B", 5, 5, 5, 5);
        // |1-5| * 4 = 16
        assertEquals(16, Similaridad.entre(usuarioA, usuarioB));
    }
    
    @Test
    void similaridadEsSimetrica() {
        Usuario usuarioA = new Usuario("A", 2, 3, 4, 5);
        Usuario usuarioB = new Usuario("B", 1, 2, 3, 4);
        assertEquals(Similaridad.entre(usuarioA, usuarioB), 
                    Similaridad.entre(usuarioB, usuarioA));
    }
    
    @Test
    void mismoUsuario() {
        Usuario usuario = new Usuario("A", 3, 4, 2, 5);
        assertEquals(0, Similaridad.entre(usuario, usuario));
    }
}


