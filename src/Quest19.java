import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

class Quest19 {
    static int mdc(int a, int b) {
        if (b == 0) return a;      
        return mdc(b, a % b);
    }

    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        try {
            System.out.print("Primeiro número: ");
            int a = Math.abs(read.nextInt());
            System.out.print("Segundo número: ");
            int b = Math.abs(read.nextInt());
            System.out.println("MDC = " + mdc(a, b));
        } catch (InputMismatchException e) {
            System.out.println("Erro: digite números inteiros.");
        } finally {
            read.close();
        }
    }
}
