package main.java.br.com.edl20262.aplicacoes.Q4;

import java.util.Scanner;

public class Q4_PlaylistApplication {

    static class No {
        String musica;
        No prox;
        No(String m) { this.musica = m; }
    }

    static No inicio = null;
    static No fim = null;

    static void add(String musica) {
        No n = new No(musica);
        if (inicio == null) { inicio = fim = n; }
        else { fim.prox = n; fim = n; }
    }

    static void remove(String musica) {
        No anterior = null;
        No atual = inicio;
        while (atual != null) {
            if (atual.musica.equals(musica)) {
                if (anterior == null) inicio = atual.prox;
                else anterior.prox = atual.prox;
                if (atual == fim) fim = anterior;
                atual = (anterior == null) ? inicio : anterior.prox;
            } else {
                anterior = atual;
                atual = atual.prox;
            }
        }
    }

    static void play() {
        if (inicio == null) { System.out.println("VAZIA"); return; }
        System.out.println(inicio.musica);
        inicio = inicio.prox;
        if (inicio == null) fim = null;
    }

    static void listar() {
        StringBuilder sb = new StringBuilder();
        for (No cur = inicio; cur != null; cur = cur.prox) {
            if (sb.length() > 0) sb.append(' ');
            sb.append(cur.musica);
        }
        System.out.println(sb);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int q = Integer.parseInt(scanner.nextLine().trim());
        for (int i = 0; i < q; i++) {
            String[] partes = scanner.nextLine().trim().split("\\s+", 2);
            switch (partes[0]) {
                case "ADD" -> add(partes[1]);
                case "REMOVE" -> remove(partes[1]);
                case "PLAY" -> play();
                case "LISTAR" -> listar();
            }
        }
        scanner.close();
    }
}
