package contable;

public class Descuentos {
    public static double calcular(double precio, double descuento) {
        return precio - precio * descuento / 100.0;
    }
}
