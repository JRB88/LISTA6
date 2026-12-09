import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

class Quest1 {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        try {
            System.out.print("Digite o e-mail: ");
            String email = read.nextLine().trim();

            int pos = email.indexOf('@'); 
            if (pos == -1 || pos == email.length() - 1) {
                throw new IllegalArgumentException("E-mail sem '@' ou sem domínio.");
            }
            String dominio = email.substring(pos + 1); 
            System.out.println("Domínio: " + dominio);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        } finally {
            read.close();
        }
    }
}
