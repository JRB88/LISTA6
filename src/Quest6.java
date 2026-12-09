import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

class Quest6 {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        try {
            System.out.print("Digite o número do cartão (16 dígitos): ");
            String cartao = read.nextLine();

            String digitos = cartao.replaceAll("\\D", ""); 
            if (digitos.length() != 16) {
                throw new IllegalArgumentException("O cartão deve ter 16 dígitos.");
            }

            String ultimos = digitos.substring(12); 
            System.out.println("Cartão mascarado: **** **** **** " + ultimos);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        } finally {
            read.close();
        }
    }
}
