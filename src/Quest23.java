import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

class Quest23 {
    static int soma(int[] v, int i) {
        if (i == v.length) return 0;       
        return v[i] + soma(v, i + 1);
    }

    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        try {
            System.out.print("Tamanho do vetor: ");
            int tam = read.nextInt();
            if (tam < 0) {
                throw new IllegalArgumentException("O tamanho não pode ser negativo.");
            }
            int[] v = new int[tam];
            for (int i = 0; i < tam; i++) {
                System.out.print("Elemento " + i + ": ");
                v[i] = read.nextInt();
            }
            System.out.println("Soma: " + soma(v, 0));
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Erro: digite números inteiros.");
        } finally {
            read.close();
        }
    }
}
