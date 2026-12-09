package main.java.br.com.edl20262.aplicacoes.Q3;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

public class Q3_RUApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int q = Integer.parseInt(scanner.nextLine().trim());

        Queue<String> preferencial = new ArrayDeque<>();
        Queue<String> normal = new ArrayDeque<>();

        for (int i = 0; i < q; i++) {
            String[] partes = scanner.nextLine().trim().split("\\s+");
            switch (partes[0]) {
                case "CHEGA" -> {
                    String nome = partes[1];
                    int idade = Integer.parseInt(partes[2]);
                    if (idade >= 60) preferencial.offer(nome);
                    else normal.offer(nome);
                }
                case "CHAMA" -> {
                    if (!preferencial.isEmpty()) System.out.println(preferencial.poll());
                    else if (!normal.isEmpty()) System.out.println(normal.poll());
                    else System.out.println("VAZIA");
                }
            }
        }
        scanner.close();
    }
}
