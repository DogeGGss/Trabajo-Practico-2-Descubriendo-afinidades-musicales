package tp2.modelo;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

public class AgrupadorTest {
    @Test
    void separaEnDosGrupos() {
        // Prueba que el algoritmo siempre devuelve exactamente 2 grupos
        // UsuarioA y UsuarioB son parecidos, UsuarioC es muy diferente
        Usuario usuarioA = new Usuario("A",1,1,1,1);
        Usuario usuarioB = new Usuario("B",1,1,2,1);
        Usuario usuarioC = new Usuario("C",5,5,5,5);
        List<Set<Usuario>> grupos = new Agrupador().agruparEnDos(List.of(usuarioA, usuarioB, usuarioC));
        assertEquals(2, grupos.size());
    }

    @Test
    void escalaConMuchosUsuarios() {
        // Prueba de rendimiento con 30 usuarios para ver escalabilidad
        System.out.println("\n=== PRUEBA DE ESCALABILIDAD CON 30 USUARIOS ===");
        
        int cantidadUsuarios = 30;
        System.out.println("--- Creando " + cantidadUsuarios + " usuarios ---");
        
        List<Usuario> usuarios = new ArrayList<>();
        
        // Crear usuarios "tradicionales" y "modernos"
        for (int i = 1; i <= 15; i++) {
            usuarios.add(new Usuario("Tradicional" + i, 4, 5, 1, 2));
            System.out.println("✓ Usuario " + i + "/30 creado");
        }
        for (int i = 1; i <= 15; i++) {
            usuarios.add(new Usuario("Moderno" + i, 1, 2, 4, 5));
            System.out.println("✓ Usuario " + (15 + i) + "/30 creado");
        }
        
        System.out.println("✓ Usuarios creados: " + usuarios.size());
        
        // Medir tiempo de creación del grafo
        System.out.println("--- Creando grafo completo ---");
        long tiempoInicioGrafo = System.currentTimeMillis();
        GrafoCompleto grafo = new GrafoCompleto(usuarios);
        long tiempoFinGrafo = System.currentTimeMillis();
        System.out.println("✓ Grafo creado: " + (tiempoFinGrafo - tiempoInicioGrafo) + "ms (aristas: " + grafo.getAristas().size() + ")");
        
        // Medir tiempo de MST
        System.out.println("--- Calculando MST con Kruskal ---");
        long tiempoInicioMST = System.currentTimeMillis();
        Kruskal kruskal = new Kruskal();
        List<Arista> mst = kruskal.mst(grafo);
        long tiempoFinMST = System.currentTimeMillis();
        System.out.println("✓ MST calculado: " + (tiempoFinMST - tiempoInicioMST) + "ms (aristas: " + mst.size() + ")");
        
        // Medir tiempo de agrupamiento
        System.out.println("--- Ejecutando agrupamiento ---");
        long tiempoInicioAgrupar = System.currentTimeMillis();
        Agrupador agrupador = new Agrupador();
        List<Set<Usuario>> grupos = agrupador.agruparEnDos(usuarios);
        long tiempoFinAgrupar = System.currentTimeMillis();
        System.out.println("✓ Agrupamiento: " + (tiempoFinAgrupar - tiempoInicioAgrupar) + "ms");
        
        // Tiempo total
        long tiempoTotal = tiempoFinAgrupar - tiempoInicioGrafo;
        System.out.println("📊 TIEMPO TOTAL: " + tiempoTotal + "ms");
        
        // Verificaciones
        assertEquals(2, grupos.size());
        assertEquals(cantidadUsuarios, grupos.get(0).size() + grupos.get(1).size());
        
        // Mostrar distribución
        System.out.println("📈 Distribución: Grupo1=" + grupos.get(0).size() + ", Grupo2=" + grupos.get(1).size());
        System.out.println("\n=== FIN PRUEBA DE ESCALABILIDAD ===");
    }

    @Test
    void escalaConMuchosUsuarios2() {
        // Prueba de rendimiento con 50 usuarios para ver escalabilidad
        System.out.println("\n=== PRUEBA DE ESCALABILIDAD CON 50 USUARIOS ===");
        
        int cantidadUsuarios = 50;
        System.out.println("--- Creando " + cantidadUsuarios + " usuarios ---");
        
        List<Usuario> usuarios = new ArrayList<>();
        
        // Crear usuarios "tradicionales" y "modernos"
        for (int i = 1; i <= 25; i++) {
            usuarios.add(new Usuario("Tradicional" + i, 4, 5, 1, 2));
            if (i % 5 == 0) System.out.println("✓ Usuario " + i + "/50 creado");
        }
        for (int i = 1; i <= 25; i++) {
            usuarios.add(new Usuario("Moderno" + i, 1, 2, 4, 5));
            if (i % 5 == 0) System.out.println("✓ Usuario " + (25 + i) + "/50 creado");
        }
        
        System.out.println("✓ Usuarios creados: " + usuarios.size());
        
        // Medir tiempo de creación del grafo
        System.out.println("--- Creando grafo completo ---");
        long tiempoInicioGrafo = System.currentTimeMillis();
        GrafoCompleto grafo = new GrafoCompleto(usuarios);
        long tiempoFinGrafo = System.currentTimeMillis();
        System.out.println("✓ Grafo creado: " + (tiempoFinGrafo - tiempoInicioGrafo) + "ms (aristas: " + grafo.getAristas().size() + ")");
        
        // Medir tiempo de MST
        System.out.println("--- Calculando MST con Kruskal ---");
        long tiempoInicioMST = System.currentTimeMillis();
        Kruskal kruskal = new Kruskal();
        List<Arista> mst = kruskal.mst(grafo);
        long tiempoFinMST = System.currentTimeMillis();
        System.out.println("✓ MST calculado: " + (tiempoFinMST - tiempoInicioMST) + "ms (aristas: " + mst.size() + ")");
        
        // Medir tiempo de agrupamiento
        System.out.println("--- Ejecutando agrupamiento ---");
        long tiempoInicioAgrupar = System.currentTimeMillis();
        Agrupador agrupador = new Agrupador();
        List<Set<Usuario>> grupos = agrupador.agruparEnDos(usuarios);
        long tiempoFinAgrupar = System.currentTimeMillis();
        System.out.println("✓ Agrupamiento: " + (tiempoFinAgrupar - tiempoInicioAgrupar) + "ms");
        
        // Tiempo total
        long tiempoTotal = tiempoFinAgrupar - tiempoInicioGrafo;
        System.out.println("📊 TIEMPO TOTAL: " + tiempoTotal + "ms");
        
        // Verificaciones
        assertEquals(2, grupos.size());
        assertEquals(cantidadUsuarios, grupos.get(0).size() + grupos.get(1).size());
        
        // Mostrar distribución
        System.out.println("📈 Distribución: Grupo1=" + grupos.get(0).size() + ", Grupo2=" + grupos.get(1).size());
        System.out.println("\n=== FIN PRUEBA DE ESCALABILIDAD ===");
    }

    @Test
    void escalaConMuchosUsuarios3() {
        // Prueba de rendimiento con 100 usuarios para ver escalabilidad
        System.out.println("\n=== PRUEBA DE ESCALABILIDAD CON 100 USUARIOS ===");
        
        int cantidadUsuarios = 100;
        System.out.println("--- Creando " + cantidadUsuarios + " usuarios ---");
        
        List<Usuario> usuarios = new ArrayList<>();
        
        // Crear usuarios "tradicionales" y "modernos"
        for (int i = 1; i <= 50; i++) {
            usuarios.add(new Usuario("Tradicional" + i, 4, 5, 1, 2));
            if (i % 10 == 0) System.out.println("✓ Usuario " + i + "/100 creado");
        }
        for (int i = 1; i <= 50; i++) {
            usuarios.add(new Usuario("Moderno" + i, 1, 2, 4, 5));
            if (i % 10 == 0) System.out.println("✓ Usuario " + (50 + i) + "/100 creado");
        }
        
        System.out.println("✓ Usuarios creados: " + usuarios.size());
        
        // Medir tiempo de creación del grafo
        System.out.println("--- Creando grafo completo ---");
        long tiempoInicioGrafo = System.currentTimeMillis();
        GrafoCompleto grafo = new GrafoCompleto(usuarios);
        long tiempoFinGrafo = System.currentTimeMillis();
        System.out.println("✓ Grafo creado: " + (tiempoFinGrafo - tiempoInicioGrafo) + "ms (aristas: " + grafo.getAristas().size() + ")");
        
        // Medir tiempo de MST
        System.out.println("--- Calculando MST con Kruskal ---");
        long tiempoInicioMST = System.currentTimeMillis();
        Kruskal kruskal = new Kruskal();
        List<Arista> mst = kruskal.mst(grafo);
        long tiempoFinMST = System.currentTimeMillis();
        System.out.println("✓ MST calculado: " + (tiempoFinMST - tiempoInicioMST) + "ms (aristas: " + mst.size() + ")");
        
        // Medir tiempo de agrupamiento
        System.out.println("--- Ejecutando agrupamiento ---");
        long tiempoInicioAgrupar = System.currentTimeMillis();
        Agrupador agrupador = new Agrupador();
        List<Set<Usuario>> grupos = agrupador.agruparEnDos(usuarios);
        long tiempoFinAgrupar = System.currentTimeMillis();
        System.out.println("✓ Agrupamiento: " + (tiempoFinAgrupar - tiempoInicioAgrupar) + "ms");
        
        // Tiempo total
        long tiempoTotal = tiempoFinAgrupar - tiempoInicioGrafo;
        System.out.println("📊 TIEMPO TOTAL: " + tiempoTotal + "ms");
        
        // Verificaciones
        assertEquals(2, grupos.size());
        assertEquals(cantidadUsuarios, grupos.get(0).size() + grupos.get(1).size());
        
        // Mostrar distribución
        System.out.println("📈 Distribución: Grupo1=" + grupos.get(0).size() + ", Grupo2=" + grupos.get(1).size());
        System.out.println("\n=== FIN PRUEBA DE ESCALABILIDAD ===");
    }

    @Test
    void escalaConMuchosUsuarios4() {
        // Prueba de rendimiento con 1000 usuarios para ver escalabilidad extrema
        System.out.println("\n=== PRUEBA DE ESCALABILIDAD CON 1000 USUARIOS ===");
        
        int cantidadUsuarios = 1000;
        System.out.println("--- Creando " + cantidadUsuarios + " usuarios ---");
        
        List<Usuario> usuarios = new ArrayList<>();
        
        // Crear usuarios "tradicionales" y "modernos"
        for (int i = 1; i <= 500; i++) {
            usuarios.add(new Usuario("Tradicional" + i, 4, 5, 1, 2));
            if (i % 50 == 0) System.out.println("✓ Usuario " + i + "/1000 creado");
        }
        for (int i = 1; i <= 500; i++) {
            usuarios.add(new Usuario("Moderno" + i, 1, 2, 4, 5));
            if (i % 50 == 0) System.out.println("✓ Usuario " + (500 + i) + "/1000 creado");
        }
        
        System.out.println("✓ Usuarios creados: " + usuarios.size());
        
        // Medir tiempo de creación del grafo
        System.out.println("--- Creando grafo completo ---");
        long tiempoInicioGrafo = System.currentTimeMillis();
        GrafoCompleto grafo = new GrafoCompleto(usuarios);
        long tiempoFinGrafo = System.currentTimeMillis();
        System.out.println("✓ Grafo creado: " + (tiempoFinGrafo - tiempoInicioGrafo) + "ms (aristas: " + grafo.getAristas().size() + ")");
        
        // Medir tiempo de MST
        System.out.println("--- Calculando MST con Kruskal ---");
        long tiempoInicioMST = System.currentTimeMillis();
        Kruskal kruskal = new Kruskal();
        List<Arista> mst = kruskal.mst(grafo);
        long tiempoFinMST = System.currentTimeMillis();
        System.out.println("✓ MST calculado: " + (tiempoFinMST - tiempoInicioMST) + "ms (aristas: " + mst.size() + ")");
        
        // Medir tiempo de agrupamiento
        System.out.println("--- Ejecutando agrupamiento ---");
        long tiempoInicioAgrupar = System.currentTimeMillis();
        Agrupador agrupador = new Agrupador();
        List<Set<Usuario>> grupos = agrupador.agruparEnDos(usuarios);
        long tiempoFinAgrupar = System.currentTimeMillis();
        System.out.println("✓ Agrupamiento: " + (tiempoFinAgrupar - tiempoInicioAgrupar) + "ms");
        
        // Tiempo total
        long tiempoTotal = tiempoFinAgrupar - tiempoInicioGrafo;
        System.out.println("📊 TIEMPO TOTAL: " + tiempoTotal + "ms");
        
        // Verificaciones
        assertEquals(2, grupos.size());
        assertEquals(cantidadUsuarios, grupos.get(0).size() + grupos.get(1).size());
        
        // Mostrar distribución
        System.out.println("📈 Distribución: Grupo1=" + grupos.get(0).size() + ", Grupo2=" + grupos.get(1).size());
        System.out.println("\n=== FIN PRUEBA DE ESCALABILIDAD ===");
    }
}


