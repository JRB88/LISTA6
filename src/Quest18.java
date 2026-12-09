import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

class Quest18 {
    static long potencia(int base, int exp) {
        if (exp == 0) return 1;                  
        return base * potencia(base, exp - 1);
    }

    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        try {
            System.out.print("Base: ");
            int base = read.nextInt();
            System.out.print("Expoente: ");
            int exp = read.nextInt();
            if (exp < 0) {
                throw new IllegalArgumentException("O expoente não pode ser negativo.");
            }
            System.out.println(base + "^" + exp + " = " + potencia(base, exp));
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Erro: digite números inteiros.");
        } finally {
            read.close();
        }
    }
}
