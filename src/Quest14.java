import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

class Quest14 {
    static int[] estac = new int[5];  
    static int qtd = 0;
    static int[] temp = new int[5];   
    static int qtdTemp = 0;

    static void chegar(int trem) {
        for (int i = 0; i < qtd; i++) {
            if (estac[i] == trem) {
                throw new IllegalArgumentException("Trem " + trem + " já está no estacionamento.");
            }
        }
        if (qtd == estac.length) {
            throw new ArrayIndexOutOfBoundsException("Estacionamento cheio!");
        }
        estac[qtd++] = trem;
        System.out.println("Trem " + trem + " estacionado.");
    }

    static void sair(int trem) {
        int pos = -1;
        for (int i = 0; i < qtd; i++) {
            if (estac[i] == trem) {
                pos = i;
            }
        }
        if (pos == -1) {
            throw new IllegalArgumentException("Trem " + trem + " não está no estacionamento.");
        }

        while (qtd - 1 > pos) {
            temp[qtdTemp++] = estac[--qtd];
            System.out.println("Trem " + temp[qtdTemp - 1] + " movido para o anexo.");
        }

        qtd--; 
        System.out.println("Trem " + trem + " saiu.");

        while (qtdTemp > 0) {
            estac[qtd++] = temp[--qtdTemp];
            System.out.println("Trem " + estac[qtd - 1] + " voltou do anexo.");
        }
    }

    static void mostrar() {
        System.out.print("Estacionamento: ");
        if (qtd == 0) {
            System.out.print("(vazio)");
        }
        for (int i = 0; i < qtd; i++) {
            System.out.print("[" + estac[i] + "] ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        int op = -1;
        while (op != 0) {
            try {
                System.out.println("\n1 - Chegada | 2 - Saída | 3 - Mostrar | 0 - Sair");
                System.out.print("Opção: ");
                op = read.nextInt();

                if (op == 1) {
                    System.out.print("Número do trem: ");
                    chegar(read.nextInt());
                } else if (op == 2) {
                    System.out.print("Número do trem: ");
                    sair(read.nextInt());
                } else if (op == 3) {
                    mostrar();
                } else if (op != 0) {
                    System.out.println("Opção inválida.");
                }
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Erro de limite: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            } catch (InputMismatchException e) {
                System.out.println("Erro: digite apenas números.");
                read.next(); 
            }
        }
        read.close();
    }
}
