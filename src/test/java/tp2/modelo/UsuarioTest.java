package tp2.modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UsuarioTest {
    
    @Test
    void constructorValido() {
        Usuario usuario = new Usuario("Juan", 3, 4, 2, 5);
        assertEquals("Juan", usuario.getNombre());
        assertEquals(3, usuario.getTango());
        assertEquals(4, usuario.getFolclore());
        assertEquals(2, usuario.getRock());
        assertEquals(5, usuario.getUrbano());
    }
    
    @Test
    void valoresMinimos() {
        Usuario usuario = new Usuario("Ana", 1, 1, 1, 1);
        assertEquals(1, usuario.getTango());
        assertEquals(1, usuario.getFolclore());
        assertEquals(1, usuario.getRock());
        assertEquals(1, usuario.getUrbano());
    }
    
    @Test
    void valoresMaximos() {
        Usuario usuario = new Usuario("Carlos", 5, 5, 5, 5);
        assertEquals(5, usuario.getTango());
        assertEquals(5, usuario.getFolclore());
        assertEquals(5, usuario.getRock());
        assertEquals(5, usuario.getUrbano());
    }
    
    @Test
    void tangoFueraDeRango() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Usuario("Test", 0, 3, 3, 3);
        });
    }
    
    @Test
    void folcloreFueraDeRango() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Usuario("Test", 3, 6, 3, 3);
        });
    }
    
    @Test
    void rockFueraDeRango() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Usuario("Test", 3, 3, -1, 3);
        });
    }
    
    @Test
    void urbanoFueraDeRango() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Usuario("Test", 3, 3, 3, 10);
        });
    }
}
