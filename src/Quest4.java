import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

class Quest4 {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        try {
            System.out.print("Digite uma frase: ");
            String frase = read.nextLine().trim();
            if (frase.isEmpty()) {
                throw new IllegalArgumentException("A frase está vazia.");
            }

            String[] palavras = frase.split("\\s+"); 
            String maior = "";
            for (String p : palavras) {
                
                String limpa = p.replaceAll("[^\\p{L}\\p{N}]", "");
                if (limpa.length() > maior.length()) {
                    maior = limpa;
                }
            }
            System.out.println("Palavra mais longa: " + maior + " (" + maior.length() + " letras)");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        } finally {
            read.close();
        }
    }
}
