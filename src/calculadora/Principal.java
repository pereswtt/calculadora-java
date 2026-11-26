package calculadora;

import java.util.Locale;
import java.util.Scanner;

/**
 * Interface de console da calculadora.
 */
public class Principal {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner entrada = new Scanner(System.in);
        Calculadora calculadora = new Calculadora();

        System.out.println("Calculadora");
        System.out.print("Primeiro numero: ");
        double primeiroNumero = entrada.nextDouble();
        System.out.print("Segundo numero: ");
        double segundoNumero = entrada.nextDouble();
        System.out.print("Operacao (+, -, *, /): ");
        String operacao = entrada.next();

        try {
            double resultado;

            switch (operacao) {
                case "+":
                    resultado = calculadora.somar(primeiroNumero, segundoNumero);
                    break;
                case "-":
                    resultado = calculadora.subtrair(primeiroNumero, segundoNumero);
                    break;
                case "*":
                    resultado = calculadora.multiplicar(primeiroNumero, segundoNumero);
                    break;
                case "/":
                    resultado = calculadora.dividir(primeiroNumero, segundoNumero);
                    break;
                default:
                    System.out.println("Operacao invalida.");
                    entrada.close();
                    return;
            }

            System.out.println("Resultado: " + resultado);
        } catch (ArithmeticException erro) {
            System.out.println(erro.getMessage());
        } finally {
            entrada.close();
        }
    }
}
