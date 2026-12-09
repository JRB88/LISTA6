import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

class Quest8 {
    public static void main(String[] args) {
        try {
            String[] palavras = {"Yeah", "eu", "te", "amo", "muito", "mas",
                                 "agora", "é", "tarde", "eu", "vou", "dormir"};

            for (int tam = 2; tam <= palavras.length; tam++) {
                String linha = "";
                for (int i = 0; i < tam; i++) {
                    linha += palavras[i] + " ";
                }
                System.out.println(linha.trim());
            }

            for (int tam = palavras.length - 1; tam >= 2; tam--) {
                String linha = "";
                for (int i = 0; i < tam; i++) {
                    linha += palavras[i] + " ";
                }
                System.out.println(linha.trim());
            }
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
