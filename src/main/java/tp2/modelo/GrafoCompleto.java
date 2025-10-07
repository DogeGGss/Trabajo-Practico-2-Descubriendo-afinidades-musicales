package tp2.modelo;

import java.util.ArrayList;
import java.util.List;

public class GrafoCompleto {
    private final List<Usuario> usuarios;
    private final List<Arista> aristas;

    public GrafoCompleto(List<Usuario> usuarios) {
        this.usuarios = new ArrayList<>(usuarios);
        this.aristas = new ArrayList<>();
        for (int indiceA = 0; indiceA < usuarios.size(); indiceA++) {
            for (int indiceB = indiceA + 1; indiceB < usuarios.size(); indiceB++) {
                Usuario usuarioA = usuarios.get(indiceA);
                Usuario usuarioB = usuarios.get(indiceB);
                aristas.add(new Arista(usuarioA, usuarioB, Similaridad.entre(usuarioA, usuarioB)));
            }
        }
    }

    public List<Usuario> getUsuarios() { return usuarios; }
    public List<Arista> getAristas() { return aristas; }
}


