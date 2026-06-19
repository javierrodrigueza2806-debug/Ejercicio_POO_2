package Excepciones;

public class CalculosNumericos {

    public static double calcularLogaritmoNeperiano(double valor) {
        if (valor <= 0) {
            throw new ArithmeticException("El logaritmo necesita un numero mayor que cero");
        }

        return Math.log(valor);
    }

    public static double calcularRaizCuadrada(double valor) {
        if (valor < 0) {
            throw new ArithmeticException("No se puede sacar raiz de un numero negativo");
        }

        return Math.sqrt(valor);
    }
}
