# 5 Questões de treino - estilo da prova (Java)

Cada questão segue o padrão do professor: **situação-problema + entrada/saída**, escolher a estrutura adequada da pasta `estruturas` e escrever uma classe de domínio (`Comparable`/comparator) + uma `Application`.

Soluções em `material/questoes/`, todas usando as estruturas prontas da pasta `material/estruturas` (mesmo padrão da prova: estrutura do professor inalterada + classe de domínio + Application).

---

## Q1 - Heap: Seleção de bolsas de monitoria

**Problema:** Um edital dispõe de K bolsas. A comissão ordena candidatos por nota e publica apenas os selecionados.

**Entrada:**
- Linha 1: `N K` com `1 ≤ K ≤ N ≤ 100000`.
- Próximas N linhas: `id nota`, inteiros, id único, nota 0 a 100.

**Regras:** maior nota tem prioridade; empate -> menor id. Imprima os K ids selecionados, um por linha, em ordem de classificação.

**Exemplo:**
```
Entrada            Saída
5 3                40
20 90              10
10 90              20
30 85
40 95
50 80
```

**Por que Heap?** Precisamos repetidamente extrair o "melhor" candidato — exatamente o papel de uma fila de prioridade. Guarde `(nota, -id)` e use min-heap com comparador invertido, ou um max-heap customizado com desempate.

Solução: `questoes/Q1_BolsasApplication.java` + `questoes/Candidato.java` (usa `Heap` do professor)

---

## Q2 - Pilha: Editor com comando DESFAZER

**Problema:** Um editor recebe comandos `INSERIR texto`, `DESFAZER` e `IMPRIMIR`. `DESFAZER` remove o último texto inserido que ainda não foi desfeito.

**Entrada:**
- Primeira linha: Q comandos.
- Cada linha: `INSERIR <palavra>`, `DESFAZER` ou `IMPRIMIR`.

**Regras:** `IMPRIMIR` mostra o texto do topo ou `VAZIO` se não houver nada. `DESFAZER` em pilha vazia não faz nada.

**Exemplo:**
```
Entrada            Saída
6
INSERIR a
INSERIR b          b
IMPRIMIR
DESFAZER           a
IMPRIMIR
DESFAZER
```

**Por que Pilha?** "Desfazer" sempre reverte a ação mais recente — comportamento LIFO.

Solução: `questoes/Q2_EditorApplication.java` (usa `PilhaEncadeada` do professor)

---

## Q3 - Fila: Fila do RU com prioridade a idosos na frente

**Problema:** Pessoas chegam ao bandejão. Quem tem 60+ entra numa fila preferencial; os demais numa fila normal. O caixa chama da preferencial; se ela estiver vazia, chama da normal.

**Entrada:**
- Primeira linha: Q eventos.
- Cada linha: `CHEGA nome idade` ou `CHAMA`.

**Regras:** `CHAMA` imprime o nome atendido ou `VAZIA` se as duas filas estão vazias. Empate de faixa etária mantém ordem de chegada.

**Exemplo:**
```
Entrada                  Saída
7
CHEGA ana 25
CHEGA leo 70             leo
CHAMA                    ana
CHAMA
CHEGA bia 65             bia
CHAMA
CHAMA
```

**Por que Fila?** Ordem de chegada dentro de cada categoria — FIFO com duas filas e regra de escolha.

Solução: `questoes/Q3_RUApplication.java` (usa `FilaEncadeada` do professor)

---

## Q4 - Lista Encadeada: Playlist com remoção por música

**Problema:** Uma playlist é gerenciada como lista encadeada. Comandos: `ADD musica` (no fim), `REMOVE musica` (remove todas as ocorrências), `PLAY` (toca e remove a primeira), `LISTAR` (imprime tudo na ordem).

**Entrada:**
- Primeira linha: Q comandos.
- Cada linha: `ADD <nome>`, `REMOVE <nome>`, `PLAY` ou `LISTAR`.

**Regras:** `PLAY` em lista vazia imprime `VAZIA`. `LISTAR` imprime as músicas separadas por espaço; lista vazia imprime linha vazia.

**Exemplo:**
```
Entrada            Saída
7
ADD rock
ADD jazz
ADD rock           rock jazz rock
LISTAR             jazz
REMOVE rock
LISTAR
PLAY
```

**Por que Lista Encadeada?** Remoção no meio sem deslocar elementos, e percurso sequencial.

Solução: `questoes/Q4_PlaylistApplication.java` (usa `ListaEncadeada` do professor)

---

## Q5 - Árvore Binária de Busca: Estoque com busca por faixa

**Problema:** Um depósito registra produtos por código. Comandos: `ADD codigo`, `REMOVE codigo`, `MIN` (menor código ativo), `MAX` (maior código ativo), `CONTAR a b` (quantos códigos ativos estão no intervalo fechado [a,b]).

**Entrada:**
- Primeira linha: Q comandos.
- Cada linha: um comando conforme acima.

**Regras:** `MIN`/`MAX` em árvore vazia imprime `VAZIA`. ADD de código repetido não altera a árvore.

**Exemplo:**
```
Entrada            Saída
9
ADD 50
ADD 30
ADD 70             30
MIN                70
MAX
ADD 40             3
CONTAR 30 50
REMOVE 30          2
CONTAR 30 50
```

**Por que Árvore Binária?** Inserção/remoção ordenada com busca eficiente; `CONTAR` explora a propriedade da BST (esquerda < raiz < direita).

Solução: `questoes/Q5_EstoqueApplication.java` (usa `ArvoreBinaria` do professor)

