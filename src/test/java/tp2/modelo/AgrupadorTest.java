package tp2.modelo;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

public class AgrupadorTest {
    @Test
    void separaEnDosGrupos() {
        Usuario usuarioA = new Usuario("A",1,1,1,1);
        Usuario usuarioB = new Usuario("B",1,1,2,1);
        Usuario usuarioC = new Usuario("C",5,5,5,5);
        List<Set<Usuario>> grupos = new Agrupador().agruparEnDos(List.of(usuarioA, usuarioB, usuarioC));
        assertEquals(2, grupos.size());
    }

    @Test
    void testConMuchosUsuarios() {
        List<Usuario> usuarios = new ArrayList<>();
        
        // Crear algunos usuarios
        for (int i = 1; i <= 15; i++) {
            usuarios.add(new Usuario("Tradicional" + i, 4, 5, 1, 2));
        }
        for (int i = 1; i <= 15; i++) {
            usuarios.add(new Usuario("Moderno" + i, 1, 2, 4, 5));
        }
        
        Agrupador agrupador = new Agrupador();
        List<Set<Usuario>> grupos = agrupador.agruparEnDos(usuarios);
        
        assertEquals(2, grupos.size());
        assertEquals(30, grupos.get(0).size() + grupos.get(1).size());
    }

}


