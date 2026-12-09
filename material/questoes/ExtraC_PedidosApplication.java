package br.com.edl20262.aplicacoes.ExtraC;

import br.com.edl20262.estruturas.FilaEncadeada;
import br.com.edl20262.estruturas.PilhaEncadeada;
import java.util.Scanner;

public class ExtraC_PedidosApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FilaEncadeada<Integer> fila = new FilaEncadeada<>();
        PilhaEncadeada<Integer> cancelados = new PilhaEncadeada<>();

        while (scanner.hasNextLine()) {
            String linha = scanner.nextLine().trim();
            if (linha.isEmpty()) continue;
            if (linha.equals("FIM")) break;

            String[] partes = linha.split("\\s+");
            switch (partes[0]) {
                case "PEDIDO" -> fila.enfileirar(Integer.parseInt(partes[1]));
                case "CANCELAR" -> {
                    int id = Integer.parseInt(partes[1]);
                    // A fila nao remove do meio: gira tudo, reinserindo quem nao e o id.
                    int n = fila.tamanho();
                    boolean achou = false;
                    for (int i = 0; i < n; i++) {
                        int atual = fila.desenfileirar();
                        if (!achou && atual == id) achou = true;
                        else fila.enfileirar(atual);
                    }
                    if (achou) cancelados.empilhar(id);
                }
                case "REPROCESSAR" -> {
                    if (!cancelados.estaVazia()) {
                        fila.enfileirar(cancelados.desempilhar());
                    }
                }
                case "PROCESSAR" -> {
                    System.out.println(fila.estaVazia() ? "VAZIA" : fila.desenfileirar());
                }
            }
        }
        scanner.close();
    }
}
