package calculadora;

/**
 * Testes simples, sem dependencias externas.
 */
public class TesteCalculadora {

    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();

        verificar("soma", calculadora.somar(10, 5) == 15);
        verificar("subtracao", calculadora.subtrair(10, 5) == 5);
        verificar("multiplicacao", calculadora.multiplicar(10, 5) == 50);
        verificar("divisao", calculadora.dividir(10, 5) == 2);

        boolean divisaoPorZeroLancouErro = false;
        try {
            calculadora.dividir(10, 0);
        } catch (ArithmeticException erro) {
            divisaoPorZeroLancouErro = true;
        }
        verificar("divisao por zero", divisaoPorZeroLancouErro);

        System.out.println("Todos os testes passaram.");
    }

    private static void verificar(String nomeTeste, boolean resultado) {
        if (!resultado) {
            throw new AssertionError("Falha no teste: " + nomeTeste);
        }
        System.out.println("OK - " + nomeTeste);
    }
}
