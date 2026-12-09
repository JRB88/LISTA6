import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

class Quest2 {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        try {
            System.out.print("Digite o e-mail: ");
            String email = read.nextLine().trim();

            String regex = "^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$";
            if (email.matches(regex)) {
                System.out.println("E-mail válido!");
            } else {
                System.out.println("E-mail inválido!");
            }
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        } finally {
            read.close();
        }
    }
}
