package main.java.br.com.edl20262.aplicacoes.ExtraA;

import main.java.br.com.edl20262.estruturas.Heap;
import java.util.Scanner;

public class ExtraA_TriagemApplication {

    static class Paciente implements Comparable<Paciente> {
        final int gravidade;
        final int senha;

        Paciente(int gravidade, int senha) {
            this.gravidade = gravidade;
            this.senha = senha;
        }

        // Maior gravidade sai primeiro; empate -> menor senha sai primeiro.
        @Override
        public int compareTo(Paciente outro) {
            if (this.gravidade != outro.gravidade)
                return Integer.compare(outro.gravidade, this.gravidade);
            return Integer.compare(this.senha, outro.senha);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Min-heap: a raiz é o paciente "menos prioritário".
        // Usamos o compareTo acima, que coloca o prioritário como "menor".
        Heap<Paciente> heap = new Heap<>(100000, Comparable::compareTo);

        while (scanner.hasNextLine()) {
            String linha = scanner.nextLine().trim();
            if (linha.isEmpty()) continue;
            if (linha.equals("FIM")) break;

            String[] partes = linha.split("\\s+");
            if (partes[0].equals("CHEGA")) {
                int gravidade = Integer.parseInt(partes[1]);
                int senha = Integer.parseInt(partes[2]);
                heap.offer(new Paciente(gravidade, senha));
            } else if (partes[0].equals("ATENDER")) {
                if (heap.isEmpty()) {
                    System.out.println("VAZIA");
                } else {
                    System.out.println(heap.poll().senha);
                }
            }
        }
        scanner.close();
    }
}
