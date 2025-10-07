package tp2.modelo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Kruskal {
    public List<Arista> mst(GrafoCompleto grafoCompleto) {
        List<Arista> aristasOrdenadasPorPeso = grafoCompleto.getAristas().stream()
            .sorted()
            .collect(Collectors.toList());
        ConjuntosDisjuntos conjuntos = new ConjuntosDisjuntos(new HashSet<>(grafoCompleto.getUsuarios()));
        List<Arista> arbolGeneradorMinimo = new ArrayList<>();
        for (Arista arista : aristasOrdenadasPorPeso) {
            if (conjuntos.unir(arista.usuarioA, arista.usuarioB)) arbolGeneradorMinimo.add(arista);
        }
        return arbolGeneradorMinimo;
    }

    private static class ConjuntosDisjuntos {
        private final Map<Usuario, Usuario> representantePorUsuario = new HashMap<>();
        private final Map<Usuario, Integer> rangoPorUsuario = new HashMap<>();
        ConjuntosDisjuntos(Set<Usuario> usuarios) {
            for (Usuario usuario : usuarios) {
                representantePorUsuario.put(usuario, usuario);
                rangoPorUsuario.put(usuario, 0);
            }
        }
        Usuario encontrarRepresentante(Usuario usuario) {
            Usuario representante = representantePorUsuario.get(usuario);
            if (representante != usuario) representantePorUsuario.put(usuario, encontrarRepresentante(representante));
            return representantePorUsuario.get(usuario);
        }
        boolean unir(Usuario usuarioA, Usuario usuarioB) {
            Usuario representanteA = encontrarRepresentante(usuarioA);
            Usuario representanteB = encontrarRepresentante(usuarioB);
            if (representanteA == representanteB) return false;
            int rangoA = rangoPorUsuario.get(representanteA);
            int rangoB = rangoPorUsuario.get(representanteB);
            if (rangoA < rangoB) representantePorUsuario.put(representanteA, representanteB);
            else if (rangoA > rangoB) representantePorUsuario.put(representanteB, representanteA);
            else { representantePorUsuario.put(representanteB, representanteA); rangoPorUsuario.put(representanteA, rangoA + 1); }
            return true;
        }
    }
}


