package br.com.edl20262.aplicacoes.Q2;

import br.com.edl20262.estruturas.PilhaEncadeada;
import java.util.Scanner;

public class Q2_EditorApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int q = Integer.parseInt(scanner.nextLine().trim());

        PilhaEncadeada<String> pilha = new PilhaEncadeada<>();
        for (int i = 0; i < q; i++) {
            String linha = scanner.nextLine().trim();
            if (linha.startsWith("INSERIR")) {
                String texto = linha.substring("INSERIR".length()).trim();
                pilha.empilhar(texto);
            } else if (linha.equals("DESFAZER")) {
                if (!pilha.estaVazia()) pilha.desempilhar();
            } else if (linha.equals("IMPRIMIR")) {
                System.out.println(pilha.estaVazia() ? "VAZIO" : pilha.obterTopo());
            }
        }
        scanner.close();
    }
}
