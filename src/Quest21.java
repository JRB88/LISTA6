import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

class Quest21 {
    static int menor(int[] v, int i) {
        if (i == v.length - 1) return v[i];      
        int menorResto = menor(v, i + 1);        
        return Math.min(v[i], menorResto);
    }

    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        try {
            System.out.print("Tamanho do vetor: ");
            int tam = read.nextInt();
            if (tam <= 0) {
                throw new IllegalArgumentException("O tamanho deve ser maior que zero.");
            }
            int[] v = new int[tam];
            for (int i = 0; i < tam; i++) {
                System.out.print("Elemento " + i + ": ");
                v[i] = read.nextInt();
            }
            System.out.println("Menor valor: " + menor(v, 0));
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Erro: digite números inteiros.");
        } finally {
            read.close();
        }
    }
}
