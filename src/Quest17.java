import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

class Quest17 {
    static int somaDigitos(int n) {
        if (n < 10) return n;                    
        return (n % 10) + somaDigitos(n / 10);   
    }

    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        try {
            System.out.print("Digite um número inteiro: ");
            int n = Math.abs(read.nextInt()); 
            System.out.println("Soma dos dígitos: " + somaDigitos(n));
        } catch (InputMismatchException e) {
            System.out.println("Erro: digite um número inteiro.");
        } finally {
            read.close();
        }
    }
}
