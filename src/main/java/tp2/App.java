package tp2;

import tp2.controlador.Controlador;
import tp2.vista.Consola;

public class App {
    public static void main(String[] args) {
        Controlador controlador = new Controlador();
        Consola vista = new Consola(controlador);
        vista.iniciar();
    }
}


