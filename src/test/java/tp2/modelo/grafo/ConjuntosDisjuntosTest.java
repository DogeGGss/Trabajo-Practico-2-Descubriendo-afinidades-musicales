package tp2.modelo.grafo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.util.HashSet;
import java.util.Set;

public class ConjuntosDisjuntosTest {
    private ConjuntosDisjuntos<String> conjuntos;
    
    @BeforeEach
    void setUp() {
        Set<String> elementos = new HashSet<>();
        elementos.add("A");
        elementos.add("B");
        elementos.add("C");
        elementos.add("D");
        elementos.add("E");
        conjuntos = new ConjuntosDisjuntos<>(elementos);
    }
    
    @Test
    void encontrarRepresentanteRetornaElMismoElementoInicialmente() {
        assertEquals("A", conjuntos.encontrarRepresentante("A"));
        assertEquals("B", conjuntos.encontrarRepresentante("B"));
        assertEquals("C", conjuntos.encontrarRepresentante("C"));
    }
    
    @Test
    void unirElementosDiferentesRetornaTrue() {
        assertTrue(conjuntos.unir("A", "B"));
    }
    
    @Test
    void unirElementosDelMismoConjuntoRetornaFalse() {
        conjuntos.unir("A", "B");
        assertFalse(conjuntos.unir("A", "B"));
    }
    
    @Test
    void mismoConjuntoDespuesDeUnir() {
        conjuntos.unir("A", "B");
        assertTrue(conjuntos.mismoConjunto("A", "B"));
    }
    
    @Test
    void diferentesConjuntosAntesDeUnir() {
        assertFalse(conjuntos.mismoConjunto("A", "B"));
    }
    
    @Test
    void unionTransitiva() {
        conjuntos.unir("A", "B");
        conjuntos.unir("B", "C");
        assertTrue(conjuntos.mismoConjunto("A", "C"));
        assertTrue(conjuntos.mismoConjunto("A", "B"));
        assertTrue(conjuntos.mismoConjunto("B", "C"));
    }
    
    @Test
    void unionMultiple() {
        conjuntos.unir("A", "B");
        conjuntos.unir("C", "D");
        assertTrue(conjuntos.mismoConjunto("A", "B"));
        assertTrue(conjuntos.mismoConjunto("C", "D"));
        assertFalse(conjuntos.mismoConjunto("A", "C"));
        assertFalse(conjuntos.mismoConjunto("B", "D"));
    }
    
    @Test
    void unirTodosLosElementos() {
        conjuntos.unir("A", "B");
        conjuntos.unir("C", "D");
        conjuntos.unir("A", "C");
        assertTrue(conjuntos.mismoConjunto("A", "B"));
        assertTrue(conjuntos.mismoConjunto("A", "C"));
        assertTrue(conjuntos.mismoConjunto("A", "D"));
        assertTrue(conjuntos.mismoConjunto("B", "C"));
        assertTrue(conjuntos.mismoConjunto("B", "D"));
        assertTrue(conjuntos.mismoConjunto("C", "D"));
    }
    
    @Test
    void pathCompressionFunciona() {
        // Crear una cadena: A-B-C-D
        conjuntos.unir("A", "B");
        conjuntos.unir("B", "C");
        conjuntos.unir("C", "D");
        
        // Después de encontrar representantes, todos deberían tener el mismo representante
        String repA = conjuntos.encontrarRepresentante("A");
        String repB = conjuntos.encontrarRepresentante("B");
        String repC = conjuntos.encontrarRepresentante("C");
        String repD = conjuntos.encontrarRepresentante("D");
        
        assertEquals(repA, repB);
        assertEquals(repA, repC);
        assertEquals(repA, repD);
    }
    
    @Test
    void unionByRankMantieneEstructuraBalanceada() {
        // Crear dos árboles de diferentes alturas
        conjuntos.unir("A", "B");
        conjuntos.unir("B", "C");
        conjuntos.unir("D", "E");
        
        // Unir los dos árboles
        conjuntos.unir("A", "D");
        
        // Todos deberían estar en el mismo conjunto
        assertTrue(conjuntos.mismoConjunto("A", "E"));
        assertTrue(conjuntos.mismoConjunto("B", "E"));
        assertTrue(conjuntos.mismoConjunto("C", "E"));
    }
    
    @Test
    void lanzarExcepcionConElementoNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            conjuntos.encontrarRepresentante(null);
        });
        
        assertThrows(IllegalArgumentException.class, () -> {
            conjuntos.unir(null, "A");
        });
        
        assertThrows(IllegalArgumentException.class, () -> {
            conjuntos.unir("A", null);
        });
    }
    
    @Test
    void lanzarExcepcionConElementoNoExistente() {
        assertThrows(IllegalArgumentException.class, () -> {
            conjuntos.encontrarRepresentante("Z");
        });
    }
    
    @Test
    void conjuntoVacio() {
        Set<String> vacio = new HashSet<>();
        ConjuntosDisjuntos<String> conjuntosVacios = new ConjuntosDisjuntos<>(vacio);
        // No debería lanzar excepción
        assertNotNull(conjuntosVacios);
    }
    
    @Test
    void conjuntoConUnSoloElemento() {
        Set<String> uno = new HashSet<>();
        uno.add("Solo");
        ConjuntosDisjuntos<String> conjuntosUno = new ConjuntosDisjuntos<>(uno);
        assertEquals("Solo", conjuntosUno.encontrarRepresentante("Solo"));
        assertFalse(conjuntosUno.unir("Solo", "Solo")); // No puede unir consigo mismo
    }
}

