import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

class Quest22 {
    static boolean palindromo(String s, int ini, int fim) {
        if (ini >= fim) return true;                          
        if (s.charAt(ini) != s.charAt(fim)) return false;     
        return palindromo(s, ini + 1, fim - 1);               
    }

    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        try {
            System.out.print("Digite uma palavra: ");
            String palavra = read.nextLine().trim().toLowerCase();
            if (palavra.isEmpty()) {
                throw new IllegalArgumentException("A palavra está vazia.");
            }
            if (palindromo(palavra, 0, palavra.length() - 1)) {
                System.out.println("É um palíndromo.");
            } else {
                System.out.println("Não é um palíndromo.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        } finally {
            read.close();
        }
    }
}
