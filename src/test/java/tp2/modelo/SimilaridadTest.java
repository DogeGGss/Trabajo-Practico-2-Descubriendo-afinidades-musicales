package tp2.modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SimilaridadTest {
    @Test
    void ceroCuandoIguales() {
        Usuario usuarioA = new Usuario("A",3,3,3,3);
        Usuario usuarioB = new Usuario("B",3,3,3,3);
        assertEquals(0, Similaridad.entre(usuarioA, usuarioB));
    }
}


