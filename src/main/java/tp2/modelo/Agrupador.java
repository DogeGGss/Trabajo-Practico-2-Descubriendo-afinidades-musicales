package tp2.modelo;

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
        
        GrafoCompleto grafo = new GrafoCompleto(usuarios);
        List<Arista> mst = new Kruskal().mst(grafo);
        
        // Encontrar la arista mas pesada
        Arista aristaMasPesada = mst.get(0);
        for (Arista arista : mst) {
            if (arista.peso > aristaMasPesada.peso) {
                aristaMasPesada = arista;
            }
        }

        // Construir grafo sin la arista mas pesada
        Map<Usuario, List<Usuario>> adyacencias = new HashMap<>();
        for (Usuario usuario : grafo.getUsuarios()) {
            adyacencias.put(usuario, new ArrayList<>());
        }
        
        for (Arista arista : mst) {
            if (arista != aristaMasPesada) {
                adyacencias.get(arista.usuarioA).add(arista.usuarioB);
                adyacencias.get(arista.usuarioB).add(arista.usuarioA);
            }
        }
        
        // Encontrar componentes
        Set<Usuario> grupoA = new HashSet<>();
        Set<Usuario> grupoB = new HashSet<>();
        recorrerComponenteEnProfundidad(aristaMasPesada.usuarioA, adyacencias, new HashSet<>(), grupoA);
        
        for (Usuario usuario : grafo.getUsuarios()) {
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
        for (Usuario vecino : adyacencias.get(usuarioActual))
            recorrerComponenteEnProfundidad(vecino, adyacencias, visitados, acumulado);
    }
}


