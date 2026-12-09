import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

class Quest24 {
    static void hanoi(int n, char origem, char destino, char auxiliar) {
        if (n == 1) { 
            System.out.println("Mova o disco 1 de " + origem + " para " + destino);
            return;
        }
        hanoi(n - 1, origem, auxiliar, destino);   
        System.out.println("Mova o disco " + n + " de " + origem + " para " + destino);
        hanoi(n - 1, auxiliar, destino, origem);   
    }

    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        try {
            System.out.print("Número de discos: ");
            int n = read.nextInt();
            if (n <= 0) {
                throw new IllegalArgumentException("O número de discos deve ser maior que zero.");
            }
            hanoi(n, 'A', 'C', 'B');
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Erro: digite um número inteiro.");
        } finally {
            read.close();
        }
    }
}
