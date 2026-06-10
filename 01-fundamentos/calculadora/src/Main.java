import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean continuar = true;

        do {
            try {
                System.out.print("Digite o primeiro número: ");
                double numero1 = input.nextDouble();

                System.out.print("Digite o segundo número: ");
                double numero2 = input.nextDouble();

                System.out.print("Escolha a operação (+, -, *, /): ");
                String operacao = input.next();

                double resultado;

                switch (operacao) {
                    case "+":
                        resultado = numero1 + numero2;
                        System.out.println("Resultado: " + resultado);
                        break;
                    case "-":
                        resultado = numero1 - numero2;
                        System.out.println("Resultado: " + resultado);
                        break;
                    case "*":
                        resultado = numero1 * numero2;
                        System.out.println("Resultado: " + resultado);
                        break;
                    case "/":
                        if (numero2 == 0) {
                            throw new ArithmeticException("Erro: não é possível dividir por zero.");
                        }
                        resultado = numero1 / numero2;
                        System.out.println("Resultado: " + resultado);
                        break;
                    default:
                        System.out.println("Operação inválida.");
                        break;
                }

                System.out.print("Deseja realizar outro cálculo? (S/N): ");
                String resposta = input.next();

                if (!resposta.equalsIgnoreCase("S")) {
                    continuar = false;
                }
            } catch (ArithmeticException e) {
                System.out.println(e.getMessage());
            } catch (InputMismatchException e) {
                System.out.println("Erro: deve introduzir um valor numérico.");
                input.next();
            }
        } while (continuar);

        System.out.println("Calculadora encerrada.");
        input.close();
    }
}
