import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

class Quest9 {
    static int converterParaInteiro(String texto) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            System.out.println("\"" + texto + "\" não é um número válido.");
            return 0;
        }
    }

    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        try {
            System.out.print("Digite um número: ");
            String texto = read.nextLine();
            int numero = converterParaInteiro(texto);
            System.out.println("Valor convertido: " + numero);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        } finally {
            read.close();
        }
    }
}
