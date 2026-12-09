package main.java.br.com.edl20262.aplicacoes.Q5;

import java.util.Scanner;

public class Q5_EstoqueApplication {

    static class No {
        int codigo;
        No esq, dir;
        No(int c) { this.codigo = c; }
    }

    static No raiz = null;

    static No add(No no, int codigo) {
        if (no == null) return new No(codigo);
        if (codigo < no.codigo) no.esq = add(no.esq, codigo);
        else if (codigo > no.codigo) no.dir = add(no.dir, codigo);
        return no;
    }

    static No remove(No no, int codigo) {
        if (no == null) return null;
        if (codigo < no.codigo) no.esq = remove(no.esq, codigo);
        else if (codigo > no.codigo) no.dir = remove(no.dir, codigo);
        else {
            if (no.esq == null) return no.dir;
            if (no.dir == null) return no.esq;
            No sucessor = no.dir;
            while (sucessor.esq != null) sucessor = sucessor.esq;
            no.codigo = sucessor.codigo;
            no.dir = remove(no.dir, sucessor.codigo);
        }
        return no;
    }

    static int min(No no) {
        while (no.esq != null) no = no.esq;
        return no.codigo;
    }

    static int max(No no) {
        while (no.dir != null) no = no.dir;
        return no.codigo;
    }

    static int contar(No no, int a, int b) {
        if (no == null) return 0;
        if (no.codigo < a) return contar(no.dir, a, b);
        if (no.codigo > b) return contar(no.esq, a, b);
        return 1 + contar(no.esq, a, b) + contar(no.dir, a, b);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int q = Integer.parseInt(scanner.nextLine().trim());
        for (int i = 0; i < q; i++) {
            String[] partes = scanner.nextLine().trim().split("\\s+");
            switch (partes[0]) {
                case "ADD" -> raiz = add(raiz, Integer.parseInt(partes[1]));
                case "REMOVE" -> raiz = remove(raiz, Integer.parseInt(partes[1]));
                case "MIN" -> System.out.println(raiz == null ? "VAZIA" : min(raiz));
                case "MAX" -> System.out.println(raiz == null ? "VAZIA" : max(raiz));
                case "CONTAR" -> {
                    int a = Integer.parseInt(partes[1]);
                    int b = Integer.parseInt(partes[2]);
                    System.out.println(contar(raiz, a, b));
                }
            }
        }
        scanner.close();
    }
}
