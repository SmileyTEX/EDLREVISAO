package br.com.edl20262.aplicacoes.Q5;

import br.com.edl20262.estruturas.ArvoreBinaria;
import java.util.Scanner;

public class Q5_EstoqueApplication {

    // O percurso EM-ordem devolve os codigos em ordem crescente.
    static String[] emOrdem(ArvoreBinaria arvore) {
        if (arvore.tamanho() == 0) return new String[0];
        return arvore.percurso("EM").split("\\s+");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int q = Integer.parseInt(scanner.nextLine().trim());
        ArvoreBinaria arvore = new ArvoreBinaria();

        for (int i = 0; i < q; i++) {
            String[] partes = scanner.nextLine().trim().split("\\s+");
            switch (partes[0]) {
                case "ADD" -> arvore.inserir(Integer.parseInt(partes[1]));
                case "REMOVE" -> arvore.remover(Integer.parseInt(partes[1]));
                case "MIN" -> {
                    String[] vals = emOrdem(arvore);
                    System.out.println(vals.length == 0 ? "VAZIA" : vals[0]);
                }
                case "MAX" -> {
                    String[] vals = emOrdem(arvore);
                    System.out.println(vals.length == 0 ? "VAZIA" : vals[vals.length - 1]);
                }
                case "CONTAR" -> {
                    int a = Integer.parseInt(partes[1]);
                    int b = Integer.parseInt(partes[2]);
                    int cont = 0;
                    for (String v : emOrdem(arvore)) {
                        int x = Integer.parseInt(v);
                        if (x >= a && x <= b) cont++;
                    }
                    System.out.println(cont);
                }
            }
        }
        scanner.close();
    }
}
