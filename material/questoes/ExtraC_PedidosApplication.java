package main.java.br.com.edl20262.aplicacoes.ExtraC;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;
import java.util.Scanner;

public class ExtraC_PedidosApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Queue<Integer> fila = new ArrayDeque<>();       // pedidos a processar (FIFO)
        Deque<Integer> cancelados = new ArrayDeque<>(); // cancelamentos (LIFO)

        while (scanner.hasNextLine()) {
            String linha = scanner.nextLine().trim();
            if (linha.isEmpty()) continue;
            if (linha.equals("FIM")) break;

            String[] partes = linha.split("\\s+");
            switch (partes[0]) {
                case "PEDIDO" -> fila.offer(Integer.parseInt(partes[1]));
                case "CANCELAR" -> {
                    int id = Integer.parseInt(partes[1]);
                    if (fila.remove(id)) {         // remove a 1a ocorrencia
                        cancelados.push(id);       // topo da pilha de cancelados
                    }
                }
                case "REPROCESSAR" -> {
                    if (!cancelados.isEmpty()) {
                        fila.offer(cancelados.pop()); // do topo da pilha p/ o fim da fila
                    }
                }
                case "PROCESSAR" -> {
                    System.out.println(fila.isEmpty() ? "VAZIA" : fila.poll());
                }
            }
        }
        scanner.close();
    }
}
