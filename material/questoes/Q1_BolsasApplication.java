package main.java.br.com.edl20262.aplicacoes.Q1;

import main.java.br.com.edl20262.estruturas.Heap;
import java.util.Scanner;

public class Q1_BolsasApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int k = scanner.nextInt();

        // Heap de "piores candidatos" com tamanho K; ao final sobram os K melhores.
        Heap<Candidato> piores = new Heap<>(k, Comparable::compareTo);

        for (int i = 0; i < n; i++) {
            int id = scanner.nextInt();
            int nota = scanner.nextInt();
            Candidato c = new Candidato(id, nota);
            if (piores.size() < k) {
                piores.offer(c);
            } else if (c.compareTo(piores.peek()) > 0) {
                // c é melhor que o pior do heap -> substitui
                piores.poll();
                piores.offer(c);
            }
        }

        // Extrair e guardar para imprimir em ordem de classificação (melhor primeiro).
        Candidato[] selecionados = new Candidato[k];
        for (int i = k - 1; i >= 0; i--) {
            selecionados[i] = piores.poll();
        }
        for (int i = 0; i < k; i++) {
            System.out.println(selecionados[i].getId());
        }
        scanner.close();
    }
}
