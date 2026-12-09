package br.com.edl20262.aplicacoes.Q3;

import br.com.edl20262.estruturas.FilaEncadeada;
import java.util.Scanner;

public class Q3_RUApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int q = Integer.parseInt(scanner.nextLine().trim());

        FilaEncadeada<String> preferencial = new FilaEncadeada<>();
        FilaEncadeada<String> normal = new FilaEncadeada<>();

        for (int i = 0; i < q; i++) {
            String[] partes = scanner.nextLine().trim().split("\\s+");
            switch (partes[0]) {
                case "CHEGA" -> {
                    String nome = partes[1];
                    int idade = Integer.parseInt(partes[2]);
                    if (idade >= 60) preferencial.enfileirar(nome);
                    else normal.enfileirar(nome);
                }
                case "CHAMA" -> {
                    if (!preferencial.estaVazia()) System.out.println(preferencial.desenfileirar());
                    else if (!normal.estaVazia()) System.out.println(normal.desenfileirar());
                    else System.out.println("VAZIA");
                }
            }
        }
        scanner.close();
    }
}
