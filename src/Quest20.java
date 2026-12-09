import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

class Quest20 {
    static String inverter(String s) {
        if (s.length() <= 1) return s;                    
        return inverter(s.substring(1)) + s.charAt(0);    
    }

    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        try {
            System.out.print("Digite uma string: ");
            String s = read.nextLine();
            System.out.println("Invertida: " + inverter(s));
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        } finally {
            read.close();
        }
    }
}
