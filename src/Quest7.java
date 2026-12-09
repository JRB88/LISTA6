import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

class Quest7 {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        try {
            System.out.print("Digite o texto: ");
            String texto = read.nextLine().trim();
            if (texto.isEmpty()) {
                throw new IllegalArgumentException("O texto está vazio.");
            }

            String[] palavras = texto.split("\\s+");
            String resultado = palavras[0];
            for (int i = 1; i < palavras.length; i++) {
                
                if (!palavras[i].equalsIgnoreCase(palavras[i - 1])) {
                    resultado += " " + palavras[i];
                }
            }
            System.out.println("Resultado: " + resultado);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        } finally {
            read.close();
        }
    }
}
