import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Introduza o dividendo: ");
            int numero1 = input.nextInt();

            System.out.print("Introduza o divisor: ");
            int numero2 = input.nextInt();

            validarDivisor(numero2);

            int resultado = numero1 / numero2;
            System.out.println("Resultado: " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Erro aritmético: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Erro: introduza apenas números inteiros.");
        } finally {
            System.out.println("Execução finalizada.");
            input.close();
        }
    }

    private static void validarDivisor(int divisor) {
        if (divisor == 0) {
            throw new ArithmeticException("não é possível dividir por zero.");
        }
    }
}
