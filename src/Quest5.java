import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

class Quest5 {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        try {
            System.out.print("Digite o texto: ");
            String texto = read.nextLine();
            System.out.print("Digite as palavras proibidas (separadas por espaço): ");
            String[] proibidas = read.nextLine().trim().split("\\s+");

            String[] palavras = texto.trim().split("\\s+");
            String resultado = "";
            for (String p : palavras) {
                boolean proibida = false;
                for (String x : proibidas) {
                    if (p.equalsIgnoreCase(x)) { 
                        proibida = true;
                        break;
                    }
                }
                if (!proibida) {
                    resultado += p + " ";
                }
            }
            System.out.println("Texto filtrado: " + resultado.trim());
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        } finally {
            read.close();
        }
    }
}
