# EDLREVISAO

Material de revisão para a prova de Estrutura de Dados (Java).

## Pasta `material/`

- [material/GUIA_MASTIGADO.md](material/GUIA_MASTIGADO.md) - guia completo baseado nos slides do professor: tabela de decisão de estrutura, heap (swim/sink/desempate/top-K), lista encadeada (inserção/remoção passo a passo), ABB (percursos, remoção 3 casos, validação), pilha/fila e checklist final.
- [material/QUESTOES.md](material/QUESTOES.md) - 5 questões de treino (uma por estrutura) com enunciado, exemplo de entrada/saída e raciocínio de escolha.
- [material/QUESTOES_EXTRAS.md](material/QUESTOES_EXTRAS.md) - **EXTRA**: 3 questões adicionais cobrindo variações de padrão (leitura até FIM, comandos misturados, estruturas combinadas). Complemento das 5 principais, não substitui.
- [material/questoes/](material/questoes) - soluções Java das 5 questões (compiladas e testadas).
- [material/estruturas/](material/estruturas) - as estruturas prontas do professor: `Heap`, `PilhaVetor`, `PilhaEncadeada`, `FilaVetor`, `FilaEncadeada`, `DequeVetor`, `ListaEncadeada`, `ArvoreBinaria`, `Arvore`.
- [material/slides-*.txt](material) - texto extraído dos 3 PDFs dos slides, para busca rápida (Ctrl+F).

Padrão de pacotes (igual ao professor): estruturas em `br.com.edl20262.estruturas`, soluções em `br.com.edl20262.aplicacoes.Qx`.

Para compilar e rodar (JDK 21):

```
javac -d out material/estruturas/*.java material/questoes/*.java
java -cp out br.com.edl20262.aplicacoes.Q1.Q1_BolsasApplication
```
