package br.com.edl20262.aplicacoes.ExtraB;

import br.com.edl20262.estruturas.ArvoreBinaria;
import java.util.Scanner;

public class ExtraB_CatalogoApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArvoreBinaria versoes = new ArvoreBinaria();

        while (scanner.hasNextLine()) {
            String linha = scanner.nextLine().trim();
            if (linha.isEmpty()) continue;
            if (linha.equals("FIM")) break;

            String[] partes = linha.split("\\s+");
            switch (partes[0]) {
                case "PUBLICAR" -> versoes.inserir(Integer.parseInt(partes[1]));
                case "RETIRAR" -> versoes.remover(Integer.parseInt(partes[1]));
                case "INSTALAR" -> {
                    int limite = Integer.parseInt(partes[1]);
                    if (versoes.tamanho() == 0) {
                        System.out.println("INCOMPATIVEL");
                    } else {
                        // EM-ordem = versoes crescentes; a ultima <= limite e a escolhida.
                        String resposta = "INCOMPATIVEL";
                        for (String v : versoes.percurso("EM").split("\\s+")) {
                            if (Integer.parseInt(v) <= limite) resposta = v;
                            else break;
                        }
                        System.out.println(resposta);
                    }
                }
            }
        }
        scanner.close();
    }
}
