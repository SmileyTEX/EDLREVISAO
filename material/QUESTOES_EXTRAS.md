# Questões Extras - padrões adicionais de leitura e estrutura

> **⚠️ NOTA: estas questões são um EXTRA**, além das 5 principais de `QUESTOES.md`. Elas cobrem **variações de padrão** que apareceram nas provas anteriores mas não nas 5 principais:
>
> 1. Leitura de eventos até `FIM` (sem N prévio) - como na questão "Ajuste de peça de reposição".
> 2. Múltiplos tipos de evento misturados (`PUBLICAR`, `RETIRAR`, `INSTALAR`, `AJUSTAR`...) num mesmo loop.
> 3. Uso de estruturas **fornecidas prontas** na pasta `estruturas` (`Heap`, `ArvoreBinaria`, `PilhaEncadeada`, `FilaEncadeada`), em vez de escrever a estrutura dentro da Application.

---

## Extra A - Fila de prioridade com leitura até FIM: Triagem de hospital

**Problema:** Um hospital recebe pacientes até o fim do turno. Cada paciente tem gravidade (1=leve a 5=crítico) e um número de senha (ordem de chegada). O atendimento prioriza a maior gravidade; em empate, a senha mais antiga (menor número) é atendida primeiro.

**Entrada:** Linhas até encontrar `FIM` (sem quantidade prévia!):
- `CHEGA <gravidade> <senha>` - adiciona paciente.
- `ATENDER` - imprime a senha atendida ou `VAZIA`.

**Regras:** maior gravidade sai primeiro; empate de gravidade → menor senha sai primeiro.

**Exemplo:**
```
Entrada          Saída
CHEGA 2 1
CHEGA 5 2        2
ATENDER
CHEGA 5 3        3
ATENDER
CHEGA 1 4        1
ATENDER
ATENDER
FIM
```

**Por que Heap?** Prioridade por gravidade, não por chegada. E o desempate por senha (ordem de chegada) é a "segunda regra" dos slides.

**Diferencial deste exercício:** leitura com `while` + `hasNextLine`, sem N prévio, e comandos com quantidade variável de números por linha (CHEGA tem 2, ATENDER tem 0).

Solução: `questoes/ExtraA_TriagemApplication.java`

---

## Extra B - BST fornecida + leitura até FIM: Catálogo de versões

**Problema:** Mesma situação da prova antiga: `PUBLICAR v` adiciona versão, `RETIRAR v` remove, `INSTALAR L` imprime a maior versão ativa `<= L` ou `INCOMPATIVEL`.

**Entrada:** Linhas até `FIM`, começando com catálogo vazio.

**Diferencial deste exercício:** usar a **BST fornecida** na pasta `estruturas` (não escrevê-la na Application), e leitura até FIM.

Solução: `questoes/ExtraB_CatalogoApplication.java` (usa a `ArvoreBinaria` do professor)

---

## Extra C - Pilha + Fila misturadas: Controle de pedidos com prioridade de cancelamento

**Problema:** Um e-commerce recebe pedidos. Pedidos cancelados entram numa pilha de "desfazer" (o último cancelamento é o primeiro a ser reprocessado). Pedidos a processar entram numa fila FIFO. Comandos:

- `PEDIDO <id>` - entra na fila de processamento.
- `CANCELAR <id>` - sai da fila (se estiver lá) e entra na pilha de cancelados.
- `REPROCESSAR` - desempilha o último cancelado e o coloca no fim da fila.
- `PROCESSAR` - imprime o id processado (sai da fila) ou `VAZIA`.

**Entrada:** Linhas até `FIM`.

**Exemplo:**
```
Entrada              Saída
PEDIDO 1
PEDIDO 2
PEDIDO 3
PROCESSAR            1
CANCELAR 2
CANCELAR 3
REPROCESSAR
PROCESSAR            3
PROCESSAR            VAZIA
FIM
```

**Por que Pilha + Fila?** Duas estruturas cooperando: cancelamentos têm comportamento LIFO (desfazer), processamento tem FIFO. Na prova, um problema assim testa se você reconhece as duas regras de saída no mesmo contexto.

**Diferencial deste exercício:** combinar duas estruturas prontas (pilha e fila) na mesma Application, com migração de itens entre elas.

Solução: `questoes/ExtraC_PedidosApplication.java`

---

## Padrões de leitura cobertos (resumo para consulta rápida)

| Padrão | Como ler | Usado em |
|---|---|---|
| `N` e depois N linhas | `int n = sc.nextInt(); for (...)` | Q1-Q5 principais |
| Linha a linha até `FIM` | `while (sc.hasNextLine())` + `if (line.equals("FIM")) break;` | Extras A, B, C |
| Comando com 1 número (`CHEGA 5 2`) | `split("\\s+")` e parsear cada parte | Todos com comando |
| Comando sem número (`ATENDER`) | checar `partes[0]` apenas, sem indexar `partes[1]` | Extras A, B, C |
| Palavra + número na mesma linha | `split("\\s+", 2)` quando o 2º campo pode ter espaço | Q4 (playlist) |

