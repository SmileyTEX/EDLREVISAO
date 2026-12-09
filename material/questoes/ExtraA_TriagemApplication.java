package br.com.edl20262.aplicacoes.ExtraA;

import br.com.edl20262.estruturas.Heap;
import java.util.Scanner;

public class ExtraA_TriagemApplication {

    static class Paciente implements Comparable<Paciente> {
        final int gravidade;
        final int senha;

        Paciente(int gravidade, int senha) {
            this.gravidade = gravidade;
            this.senha = senha;
        }

        // Min-heap: o "menor" sai primeiro. Prioritario = maior gravidade;
        // empate -> menor senha.
        @Override
        public int compareTo(Paciente outro) {
            if (this.gravidade != outro.gravidade)
                return Integer.compare(outro.gravidade, this.gravidade);
            return Integer.compare(this.senha, outro.senha);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Heap<Paciente> heap = new Heap<>(100000, Comparable::compareTo);

        while (scanner.hasNextLine()) {
            String linha = scanner.nextLine().trim();
            if (linha.isEmpty()) continue;
            if (linha.equals("FIM")) break;

            String[] partes = linha.split("\\s+");
            if (partes[0].equals("CHEGA")) {
                heap.offer(new Paciente(Integer.parseInt(partes[1]), Integer.parseInt(partes[2])));
            } else if (partes[0].equals("ATENDER")) {
                System.out.println(heap.isEmpty() ? "VAZIA" : heap.poll().senha);
            }
        }
        scanner.close();
    }
}
