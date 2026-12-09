import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

class Quest12 {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        ContaBancaria conta = new ContaBancaria(500.0);
        try {
            System.out.println("Saldo atual: " + conta.getSaldo());
            System.out.print("Valor do saque: ");
            double valor = read.nextDouble();
            conta.sacar(valor);
            System.out.println("Saque realizado! Novo saldo: " + conta.getSaldo());
        } catch (SaldoInsuficienteException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Erro: digite um valor numérico.");
        } finally {
            read.close();
        }
    }
}
