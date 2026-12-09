import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

class Quest16 {
    static boolean ehPrimo(int n, int divisor) {
        if (n < 2) return false;                  
        if (divisor * divisor > n) return true;   
        if (n % divisor == 0) return false;       
        return ehPrimo(n, divisor + 1);           
    }

    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        try {
            System.out.print("Digite um número: ");
            int n = read.nextInt();
            if (ehPrimo(n, 2)) {
                System.out.println(n + " é primo.");
            } else {
                System.out.println(n + " não é primo.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Erro: digite um número inteiro.");
        } finally {
            read.close();
        }
    }
}
