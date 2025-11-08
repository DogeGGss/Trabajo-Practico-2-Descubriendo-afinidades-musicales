package tp2;

import tp2.controlador.Controlador;
import tp2.negocio.ServicioUsuarios;
import tp2.vista.VentanaPrincipal;

/**
 * Clase principal de la aplicación.
 * Inicia la interfaz gráfica de usuario (GUI).
 */
public class App {
    public static void main(String[] args) {
        // Crear capa de negocio
        ServicioUsuarios servicioUsuarios = new ServicioUsuarios();
        
        // Crear controlador
        Controlador controlador = new Controlador(servicioUsuarios);
        
        // Crear e iniciar la interfaz gráfica
        VentanaPrincipal ventana = new VentanaPrincipal(controlador);
        ventana.iniciar();
    }
}


