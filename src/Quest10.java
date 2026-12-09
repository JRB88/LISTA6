import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

class Quest10 {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        Integer[] vetor = null;
        try {
            System.out.print("Criar o vetor? (s/n - 'n' deixa o vetor nulo para testar): ");
            if (read.next().equalsIgnoreCase("s")) {
                System.out.print("Tamanho do vetor: ");
                int tam = read.nextInt();
                vetor = new Integer[tam];
                for (int i = 0; i < tam; i++) {
                    System.out.print("Elemento " + i + ": ");
                    vetor[i] = read.nextInt();
                }
            }

            System.out.print("Índice: ");
            int indice = read.nextInt();
            System.out.print("Divisor: ");
            int divisor = read.nextInt();

            int resultado = vetor[indice] / divisor;
            System.out.println("Resultado: " + resultado);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erro: índice fora dos limites do vetor.");
        } catch (ArithmeticException e) {
            System.out.println("Erro: divisão por zero.");
        } catch (NullPointerException e) {
            System.out.println("Erro: o vetor é nulo.");
        } catch (InputMismatchException e) {
            System.out.println("Erro: digite apenas números inteiros.");
        } catch (Exception e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        } finally {
            read.close();
        }
    }
}
