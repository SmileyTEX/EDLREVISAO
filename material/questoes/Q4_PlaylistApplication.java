package br.com.edl20262.aplicacoes.Q4;

import br.com.edl20262.estruturas.ListaEncadeada;
import java.util.Scanner;

public class Q4_PlaylistApplication {

    static ListaEncadeada<String> playlist = new ListaEncadeada<>();

    static int indiceDe(String musica) {
        for (int i = 0; i < playlist.tamanho(); i++) {
            if (playlist.obter(i).equals(musica)) return i;
        }
        return -1;
    }

    // Remove todas as ocorrencias (uma passada, ajustando o indice).
    static void removerTodas(String musica) {
        int i = 0;
        while (i < playlist.tamanho()) {
            if (playlist.obter(i).equals(musica)) playlist.remover(i);
            else i++;
        }
    }

    static void listar() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < playlist.tamanho(); i++) {
            if (sb.length() > 0) sb.append(' ');
            sb.append(playlist.obter(i));
        }
        System.out.println(sb);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int q = Integer.parseInt(scanner.nextLine().trim());
        for (int i = 0; i < q; i++) {
            String[] partes = scanner.nextLine().trim().split("\\s+", 2);
            switch (partes[0]) {
                case "ADD" -> playlist.adicionar(partes[1]);
                case "REMOVE" -> removerTodas(partes[1]);
                case "PLAY" -> {
                    if (playlist.tamanho() == 0) System.out.println("VAZIA");
                    else System.out.println(playlist.remover(0));
                }
                case "LISTAR" -> listar();
            }
        }
        scanner.close();
    }
}
