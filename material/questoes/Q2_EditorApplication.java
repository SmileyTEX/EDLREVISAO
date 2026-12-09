package main.java.br.com.edl20262.aplicacoes.Q2;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Q2_EditorApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int q = Integer.parseInt(scanner.nextLine().trim());

        Deque<String> pilha = new ArrayDeque<>();
        for (int i = 0; i < q; i++) {
            String linha = scanner.nextLine().trim();
            if (linha.startsWith("INSERIR")) {
                String texto = linha.substring("INSERIR".length()).trim();
                pilha.push(texto);
            } else if (linha.equals("DESFAZER")) {
                if (!pilha.isEmpty()) pilha.pop();
            } else if (linha.equals("IMPRIMIR")) {
                System.out.println(pilha.isEmpty() ? "VAZIO" : pilha.peek());
            }
        }
        scanner.close();
    }
}
