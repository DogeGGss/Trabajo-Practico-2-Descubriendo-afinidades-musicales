package tp2.modelo;

public class Similaridad {
    public static int entre(Usuario a, Usuario b) {
        return Math.abs(a.getTango()-b.getTango())
            + Math.abs(a.getFolclore()-b.getFolclore())
            + Math.abs(a.getRock()-b.getRock())
            + Math.abs(a.getUrbano()-b.getUrbano());
    }
}


