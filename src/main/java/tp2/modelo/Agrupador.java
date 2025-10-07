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
            List<Set<Usuario>> unico = new ArrayList<>();
            unico.add(new HashSet<>(usuarios == null ? List.of() : usuarios));
            return unico;
        }
        GrafoCompleto grafoCompleto = new GrafoCompleto(usuarios);
        List<Arista> arbolGeneradorMinimo = new Kruskal().mst(grafoCompleto);
        Arista aristaMayorPeso = arbolGeneradorMinimo.stream()
            .max((primera, segunda) -> Integer.compare(primera.peso, segunda.peso))
            .get();

        Map<Usuario, List<Usuario>> adyacencias = new HashMap<>();
        for (Usuario usuario : grafoCompleto.getUsuarios()) adyacencias.put(usuario, new ArrayList<>());
        for (Arista arista : arbolGeneradorMinimo) if (arista != aristaMayorPeso) {
            adyacencias.get(arista.usuarioA).add(arista.usuarioB);
            adyacencias.get(arista.usuarioB).add(arista.usuarioA);
        }
        Set<Usuario> grupoA = new HashSet<>();
        Set<Usuario> grupoB = new HashSet<>();
        recorrerComponenteEnProfundidad(aristaMayorPeso.usuarioA, adyacencias, new HashSet<>(), grupoA);
        for (Usuario usuario : grafoCompleto.getUsuarios()) if (!grupoA.contains(usuario)) grupoB.add(usuario);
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


