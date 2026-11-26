package calculadora;

/**
 * Realiza operacoes aritmeticas basicas.
 */
public class Calculadora {

    public double somar(double primeiroNumero, double segundoNumero) {
        return primeiroNumero + segundoNumero;
    }

    public double subtrair(double primeiroNumero, double segundoNumero) {
        return primeiroNumero - segundoNumero;
    }

    public double multiplicar(double primeiroNumero, double segundoNumero) {
        return primeiroNumero * segundoNumero;
    }

    public double dividir(double primeiroNumero, double segundoNumero) {
        if (segundoNumero == 0) {
            throw new ArithmeticException("Nao e permitido dividir por zero.");
        }
        return primeiroNumero / segundoNumero;
    }
}
