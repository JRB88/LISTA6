import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

class Quest15 {
    static void collatzIterativo(int n) {
        while (n != 1) {
            System.out.print(n + " -> ");
            if (n % 2 == 0) {
                n = n / 2;
            } else {
                n = 3 * n + 1;
            }
        }
        System.out.println(1);
    }

    static void collatzRecursivo(int n) {
        if (n == 1) { 
            System.out.println(1);
            return;
        }
        System.out.print(n + " -> ");
        if (n % 2 == 0) {
            collatzRecursivo(n / 2);
        } else {
            collatzRecursivo(3 * n + 1);
        }
    }

    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        try {
            System.out.print("Digite um número inteiro positivo: ");
            int n = read.nextInt();
            if (n <= 0) {
                throw new IllegalArgumentException("O número deve ser positivo.");
            }
            System.out.print("Iterativo: ");
            collatzIterativo(n);
            System.out.print("Recursivo: ");
            collatzRecursivo(n);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Erro: digite um número inteiro.");
        } finally {
            read.close();
        }
    }
}
