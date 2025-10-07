package tp2.vista;

import tp2.controlador.Controlador;
import tp2.modelo.Usuario;

import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Consola {
    private final Controlador controlador;
    public Consola(Controlador controlador) { this.controlador = controlador; }

    public void iniciar() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("1) Agregar  2) Ver  3) Agrupar  0) Salir");
            String opcion = scanner.nextLine();
            if ("0".equals(opcion)) break;
            if ("1".equals(opcion)) {
                System.out.print("Nombre: "); String nombre = scanner.nextLine();
                int interesTango = leerEntero(scanner, "Tango (1-5): ");
                int interesFolclore = leerEntero(scanner, "Folclore (1-5): ");
                int interesRock = leerEntero(scanner, "Rock (1-5): ");
                int interesUrbano = leerEntero(scanner, "Urbano (1-5): ");
                controlador.agregarUsuario(new Usuario(nombre, interesTango, interesFolclore, interesRock, interesUrbano));
            } else if ("2".equals(opcion)) {
                System.out.println("=== USUARIOS CARGADOS ===");
                for (Usuario usuario : controlador.obtenerUsuarios()) {
                    System.out.println("Nombre: " + usuario.getNombre());
                    System.out.println("  Tango: " + usuario.getTango() + 
                                     ", Folclore: " + usuario.getFolclore() + 
                                     ", Rock: " + usuario.getRock() + 
                                     ", Urbano: " + usuario.getUrbano());
                    System.out.println();
                }
            } else if ("3".equals(opcion)) {
                List<Set<Usuario>> grupos = controlador.agruparEnDos();
                System.out.println("Grupo 1:");
                for (Usuario usuario : grupos.get(0)) System.out.println(" - " + usuario.getNombre());
                if (grupos.size()>1) {
                    System.out.println("Grupo 2:");
                    for (Usuario usuario : grupos.get(1)) System.out.println(" - " + usuario.getNombre());
                }
            }
        }
    }

    private int leerEntero(Scanner scanner, String etiqueta) {
        while (true) {
            try { System.out.print(etiqueta); return Integer.parseInt(scanner.nextLine()); }
            catch (NumberFormatException e) { System.out.println("Inválido"); }
        }
    }
}


