package tp2.modelo;

public class Usuario {
    private final String nombre;
    private final int tango;
    private final int folclore;
    private final int rock;
    private final int urbano;

    public Usuario(String nombre, int tango, int folclore, int rock, int urbano) {
        this.nombre = nombre;
        validar(tango);
        validar(folclore);
        validar(rock);
        validar(urbano);
        this.tango = tango;
        this.folclore = folclore;
        this.rock = rock;
        this.urbano = urbano;
    }

    private void validar(int v) {
        if (v < 1 || v > 5) throw new IllegalArgumentException("Valor fuera de rango (1-5)");
    }

    public String getNombre() { return nombre; }
    public int getTango() { return tango; }
    public int getFolclore() { return folclore; }
    public int getRock() { return rock; }
    public int getUrbano() { return urbano; }
}


