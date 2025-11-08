package tp2.modelo;

import tp2.modelo.grafo.Arista;
import tp2.modelo.grafo.Grafo;
import tp2.modelo.grafo.Kruskal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Agrupador {
    public List<Set<Usuario>> agruparEnDos(List<Usuario> usuarios) {
        if (usuarios == null || usuarios.size() < 2) {
            List<Set<Usuario>> resultado = new ArrayList<>();
            resultado.add(new HashSet<>(usuarios == null ? List.of() : usuarios));
            return resultado;
        }
        
        // Construir grafo completo
        Grafo<Usuario> grafo = GrafoCompleto.construir(usuarios);
        
        // Calcular MST
        Kruskal kruskal = new Kruskal();
        Grafo<Usuario> mst = kruskal.calcularMST(grafo);
        
        // Encontrar la arista más pesada del MST
        Arista<Usuario> aristaMasPesada = null;
        for (Arista<Usuario> arista : mst.getAristas()) {
            if (aristaMasPesada == null || arista.getPeso() > aristaMasPesada.getPeso()) {
                aristaMasPesada = arista;
            }
        }

        // Si no hay aristas, retornar un solo grupo
        if (aristaMasPesada == null) {
            List<Set<Usuario>> resultado = new ArrayList<>();
            resultado.add(new HashSet<>(usuarios));
            return resultado;
        }

        // Construir grafo sin la arista más pesada
        Map<Usuario, List<Usuario>> adyacencias = new HashMap<>();
        for (Usuario usuario : mst.getNodos()) {
            adyacencias.put(usuario, new ArrayList<>());
        }
        
        for (Arista<Usuario> arista : mst.getAristas()) {
            if (!arista.equals(aristaMasPesada)) {
                adyacencias.get(arista.getNodoA()).add(arista.getNodoB());
                adyacencias.get(arista.getNodoB()).add(arista.getNodoA());
            }
        }
        
        // Encontrar componentes conexas (dos grupos)
        Set<Usuario> grupoA = new HashSet<>();
        Set<Usuario> grupoB = new HashSet<>();
        recorrerComponenteEnProfundidad(aristaMasPesada.getNodoA(), adyacencias, new HashSet<>(), grupoA);
        
        for (Usuario usuario : mst.getNodos()) {
            if (!grupoA.contains(usuario)) {
                grupoB.add(usuario);
            }
        }
        
        List<Set<Usuario>> resultado = new ArrayList<>();
        resultado.add(grupoA);
        resultado.add(grupoB);
        return resultado;
    }

    private void recorrerComponenteEnProfundidad(Usuario usuarioActual,
                                                 Map<Usuario, List<Usuario>> adyacencias,
                                                 Set<Usuario> visitados,
                                                 Set<Usuario> acumulado) {
        if (visitados.contains(usuarioActual)) return;
        visitados.add(usuarioActual);
        acumulado.add(usuarioActual);
        for (Usuario vecino : adyacencias.get(usuarioActual)) {
            recorrerComponenteEnProfundidad(vecino, adyacencias, visitados, acumulado);
        }
    }
}


