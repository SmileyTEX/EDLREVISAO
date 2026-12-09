package main.java.br.com.edl20262.aplicacoes.ExtraB;

import java.util.Scanner;
import java.util.TreeSet;

// Estratégia: como a prova fornece a estrutura pronta na pasta "estruturas",
// aqui representamos a BST fornecida via TreeSet (que é uma BST balanceada da JDK).
// Se a prova fornecer uma classe ArvoreBinariaBusca propria, troque TreeSet por ela:
// as chamadas equivalentes sao add(v) / remove(v) / floor(L).
public class ExtraB_CatalogoApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TreeSet<Integer> versoes = new TreeSet<>();

        while (scanner.hasNextLine()) {
            String linha = scanner.nextLine().trim();
            if (linha.isEmpty()) continue;
            if (linha.equals("FIM")) break;

            String[] partes = linha.split("\\s+");
            switch (partes[0]) {
                case "PUBLICAR" -> versoes.add(Integer.parseInt(partes[1]));
                case "RETIRAR" -> versoes.remove(Integer.parseInt(partes[1]));
                case "INSTALAR" -> {
                    int limite = Integer.parseInt(partes[1]);
                    Integer resposta = versoes.floor(limite);
                    System.out.println(resposta == null ? "INCOMPATIVEL" : resposta);
                }
            }
        }
        scanner.close();
    }
}
