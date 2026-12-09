import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

class Quest13 {
    
    static void gravarLog(String mensagem) {
        try (FileWriter fw = new FileWriter("erros.log", true)) { 
            fw.write(mensagem + "\n");
        } catch (IOException e) {
            System.out.println("Não foi possível gravar o log: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        try {
            System.out.print("Digite o dividendo: ");
            int a = read.nextInt();
            System.out.print("Digite o divisor: ");
            int b = read.nextInt();
            System.out.println("Resultado: " + (a / b));
        } catch (ArithmeticException e) {
            gravarLog("Erro de divisão por zero: " + e.getMessage());
            System.out.println("Erro gravado em erros.log");
        } catch (InputMismatchException e) {
            gravarLog("Erro de entrada: valor não numérico");
            System.out.println("Erro gravado em erros.log");
        } finally {
            read.close();
            System.out.println("Programa finalizado.");
        }
    }
}
