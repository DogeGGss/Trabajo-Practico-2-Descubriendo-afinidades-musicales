package tp2.controlador;

import tp2.modelo.Agrupador;
import tp2.modelo.Usuario;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

public class Controlador {
    private final List<Usuario> listaDeUsuarios = new ArrayList<>();
    private final Agrupador agrupador = new Agrupador();

    public void agregarUsuario(Usuario usuario) { listaDeUsuarios.add(usuario); }
    public List<Usuario> obtenerUsuarios() { return Collections.unmodifiableList(listaDeUsuarios); }
    public List<Set<Usuario>> agruparEnDos() { return agrupador.agruparEnDos(listaDeUsuarios); }
}


