import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

class Quest3 {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        try {
            System.out.print("Digite o texto: ");
            String texto = read.nextLine();
            System.out.print("Digite a substring: ");
            String sub = read.nextLine();
            System.out.print("Contar com sobreposição? (s/n): ");
            boolean sobreposicao = read.nextLine().equalsIgnoreCase("s");

            if (sub.isEmpty()) {
                throw new IllegalArgumentException("A substring não pode ser vazia.");
            }

            int cont = 0;
            int pos = texto.indexOf(sub);
            while (pos != -1) {
                cont++;
                
                int proximo = sobreposicao ? pos + 1 : pos + sub.length();
                pos = texto.indexOf(sub, proximo);
            }
            System.out.println("Ocorrências: " + cont);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        } finally {
            read.close();
        }
    }
}
