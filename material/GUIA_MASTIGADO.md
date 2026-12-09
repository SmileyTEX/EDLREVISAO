# Guia Mastigado da Prova - baseado nos slides do professor

Este guia junta o que os slides (Fila de Prioridade, Listas Encadeadas, Árvores Binárias) cobram com o padrão das questões. A ideia é: **na prova, você olha aqui, decide a estrutura em 30 segundos e adapta o código das soluções que já tem**.

---

## 0. Tabela de decisão: qual estrutura usar?

Leia o problema e procure estas palavras-chave:

| Se o problema fala... | Use | Por quê |
|---|---|---|
| "desfazer", "histórico", "mais recente primeiro" | **Pilha** | LIFO — o último a entrar é o primeiro a sair |
| "ordem de chegada", "atendimento", "primeiro a chegar" | **Fila** | FIFO — o primeiro a entrar é o primeiro a sair |
| "prioridade", "urgência", "menor/maior primeiro", "top K", "selecionar os melhores" | **Fila de Prioridade (Heap)** | Quem vence o critério de comparação sai primeiro, independentemente da chegada |
| "lista de itens com remoção no meio", "playlist", "encadeamento" | **Lista Encadeada** | Ordem pelas ligações, remoção sem deslocar elementos |
| "catálogo ordenado", "busca rápida", "mínimo/máximo", "faixa de valores" | **Árvore Binária de Busca (ABB)** | Cada comparação descarta metade dos candidatos |

**Dica de ouro:** "fila de prioridade" NÃO é fila comum. Chegada não determina a vez. Se o problema diz "chega em ordem X mas sai por prioridade Y", é Heap, sempre.

---

## 1. Fila de Prioridade (Heap) - o que os slides cobram

### Conceito central

Heap binário é uma árvore binária **completa** (preenchida nível a nível, da esquerda para a direita) com a propriedade: **cada pai vence seus filhos**. A raiz é sempre o prioritário. Irmãos não têm ordem entre si.

Como é completa, mora num vetor sem ponteiros:

- `pai(i) = (i - 1) / 2`
- `esquerdo(i) = 2i + 1`
- `direito(i) = 2i + 2`

### Min-heap vs Max-heap

Mesma estrutura, regra oposta. Quem decide é o **comparador**:

- `compare(a,b) < 0` → a tem preferência (sai antes)
- `compare(a,b) > 0` → b tem preferência

Min-heap: menor sai primeiro (Dijkstra, Huffman). Max-heap: maior sai primeiro (escalonador, top-K).

### Desempate - SEMPRE cobrado

Quando dois itens empatam na chave principal, o desempate tem que estar **programado** no compareTo, senão a saída é não determinística.

```java
// Regra primária: maior nota. Secundária: menor ID.
@Override
public int compareTo(Aluno outro) {
    if (this.nota != outro.nota)
        return Integer.compare(outro.nota, this.nota); // invertido = maior primeiro
    return Integer.compare(this.id, outro.id);         // normal = menor primeiro
}
```

**Regra mental:** inverta os argumentos de `Integer.compare` quando quiser o MAIOR primeiro; mantenha a ordem natural quando quiser o MENOR primeiro.

### offer() - colocar no fim e SUBIR (swim)

1. Anexa o novo item no fim do vetor.
2. Enquanto ele vencer o pai, troca com o pai e sobe.
3. Para quando o pai vence ou quando chega na raiz (índice 0).

Custo: O(log n).

### poll() - tirar a raiz, pôr o último no topo e DESCER (sink)

1. Guarda a raiz (é o prioritário, será retornado).
2. Move o último elemento para a raiz e reduz o tamanho.
3. Enquanto houver filho, escolhe o filho **de maior preferência** (menor, no min-heap) e troca se ele vencer o pai.

Custo: O(log n).

**Regra crítica do sink:** compare com o MELHOR filho (não com qualquer filho) e troque só se ele vencer o pai.

### peek() vs poll()

- `peek()` = só lê a raiz, não mexe em nada.
- `poll()` = remove e reorganiza.

Nunca chame `poll()` sem verificar `isEmpty()` antes.

### Comparação das 3 implementações (tabela que cai em prova)

| Operação | Vetor não ordenado | Sequência ordenada | Heap |
|---|---|---|---|
| peek | O(n) | O(1) | O(1) |
| offer | O(1) | O(n) | **O(log n)** |
| poll | O(n) | O(1) | **O(log n)** |

Heap é o "meio-termo ideal": paga log n na entrada e na saída.

### Padrão Top-K com heap de MÍNIMO

Para achar os K MAIORES, use um min-heap de tamanho fixo K:

1. Preencha o heap com os K primeiros.
2. Para cada novo x: se x **vence** o `peek()` (raiz = o menor dos K maiores), faça `poll()` e `offer(x)`.
3. Se x perde, descarte.

No fim, o heap contém exatamente os K maiores. **Memória O(K)**, não O(n). É exatamente o que a Q1 (bolsas) faz.

### Armadilhas dos slides

- **Iterador NÃO sai ordenado.** `for (Item x : pq)` percorre o vetor, não a ordem de prioridade. Para processar em ordem: `while (!pq.isEmpty()) poll()`.
- **Empate sem desempate explícito = ordem imprevisível.**
- **Alterar prioridade de um item dentro do heap não reorganiza.** Insira uma nova versão e ignore a obsoleta quando ela aparecer no poll.
- **Fila vazia:** `peek()`/`poll()` retornam null — teste antes.
- **Heap cheio (vetor estático):** `offer()` lança exceção. A Heap do professor faz isso.

---

## 2. Lista Encadeada - o que os slides cobram

### Conceito central

A ordem lógica depende das **ligações** entre nós, não da posição física na memória. Cada nó = `dado + referência para o próximo`. O último aponta para `null`.

### Percorrer sem perder o início

```java
No atual = inicio;
while (atual != null) {
    System.out.println(atual.dado);
    atual = atual.proximo;
}
```

NUNCA avance o próprio `inicio` — use uma variável auxiliar.

### Inserção no início - 3 passos

```java
No novo = new No(valor);
novo.proximo = inicio;       // 1. preserva o antigo primeiro
inicio = novo;               // 2. atualiza a entrada
if (fim == null) fim = novo; // 3. lista estava vazia
tamanho++;
```

### Inserção no fim - 2 mudanças

```java
fim.proximo = novo;
fim = novo;
```

(Se a lista estava vazia, `inicio = novo` também.)

### Inserção no meio - ORDEM SEGURA

```java
novo.proximo = anterior.proximo; // PRIMEIRO preserve o sucessor
anterior.proximo = novo;         // DEPOIS ligue o anterior ao novo
```

Se fizer ao contrário, perde o pedaço da lista.

### Remoção do início

```java
inicio = inicio.proximo;
if (inicio == null) fim = null; // lista ficou vazia
tamanho--;
```

### Remoção no fim

Lista **simples**: O(n) — o último nó não conhece o penúltimo, precisa percorrer desde o início.

Lista **dupla**: O(1) — `fim = fim.anterior; fim.proximo = null;`

### Lista simples vs dupla

| Aspecto | Simples | Dupla |
|---|---|---|
| Referências por nó | 1 | 2 |
| Percorrer | só pra frente | dois sentidos |
| Memória | menor | maior |
| Remover no fim | O(n) | O(1) |

### 4 erros clássicos (dos slides)

1. **Sobrescrever antes de preservar** → parte da lista desaparece.
2. **Não atualizar `fim`** → estado inconsistente.
3. **Criar volta acidental** (nó aponta pra si mesmo ou pra trás) → percurso infinito.
4. **Esquecer ligação inversa na dupla** → funciona só num sentido.

**Ritual:** desenhe antes de alterar, teste lista vazia e 1 elemento, confirme início/fim/tamanho/null.

---

## 3. Árvore Binária de Busca - o que os slides cobram

### Conceito central

ABB = árvore binária com invariante: **toda a subárvore esquerda < chave do nó < toda a subárvore direita**. A regra vale para TODA a subárvore, não só pai e filhos diretos.

Contraexemplo dos slides: 45 pode ser maior que seu pai 20, mas se estiver na subárvore esquerda de 40, precisa ser menor que 40. Violou = não é ABB.

### Vocabulário

- **Raiz:** sem pai. **Folha:** sem filhos.
- **Profundidade:** da raiz até o nó (raiz = 0).
- **Altura:** do nó até a folha mais distante (folha = 0; árvore vazia = -1).

### Percursos (decorar a ordem da visita)

| Percurso | Ordem | Uso |
|---|---|---|
| **Pré-ordem** | Nó → Esq → Dir | copiar árvore |
| **Em ordem** | Esq → Nó → Dir | **lista ordenada crescente em ABB** |
| **Pós-ordem** | Esq → Dir → Nó | liberar memória, altura |
| **Em largura** | nível por nível | usa FILA auxiliar |

Em ABB, **em ordem = chaves crescentes**. Se pedir "liste ordenado", é em ordem.

### Busca - um caminho só

```java
No buscar(No atual, int codigo) {
    if (atual == null || atual.codigo == codigo) return atual;
    if (codigo < atual.codigo) return buscar(atual.esq, codigo);
    return buscar(atual.dir, codigo);
}
```

"Não encontrou" = chegou num `null`. Não use 0 como "não achou" (0 pode ser chave válida).

### Inserção

```java
No inserir(No atual, int codigo) {
    if (atual == null) return new No(codigo);
    if (codigo < atual.codigo) atual.esq = inserir(atual.esq, codigo);
    else if (codigo > atual.codigo) atual.dir = inserir(atual.dir, codigo);
    // repetido: não faz nada
    return atual;
}
```

Nunca mova nós existentes. O novo nó entra numa folha.

### Remoção - 3 casos

1. **Folha:** o pai aponta pra null.
2. **1 filho:** o filho é promovido.
3. **2 filhos:** ache o **sucessor** = MENOR nó da subárvore DIREITA (desça à direita, depois sempre à esquerda). Copie a chave do sucessor pro nó atual e remova o sucessor original (que tem no máximo 1 filho, à direita).

```java
No remover(No no, int codigo) {
    if (no == null) return null;
    if (codigo < no.codigo) no.esq = remover(no.esq, codigo);
    else if (codigo > no.codigo) no.dir = remover(no.dir, codigo);
    else {
        if (no.esq == null) return no.dir;
        if (no.dir == null) return no.esq;
        No sucessor = no.dir;
        while (sucessor.esq != null) sucessor = sucessor.esq;
        no.codigo = sucessor.codigo;
        no.dir = remover(no.dir, sucessor.codigo);
    }
    return no;
}
```

**Detalhe que quebra tudo:** a função retorna a nova raiz da subárvore. O chamador TEM que fazer `raiz = remover(raiz, valor)`. Sem a atribuição, a remoção "não acontece".

### Custo

- Busca/inserção/remoção: **O(h)**.
- Equilibrada: h ≈ log n. Em cadeia (inserir 1,2,3,4 em ordem): h = n, vira busca linear.
- ABB simples não se equilibra sozinha (AVL/rubro-negra ficam fora do escopo).

### Validação "isso é ABB?"

Cada nó herda limites de TODOS os ancestrais:

- Esquerda recebe **teto** = chave atual; direita recebe **piso** = chave atual.
- Em cada nó: `piso < chave < teto`.

---

## 4. Pilha e Fila - resumo relâmpago

**Pilha (LIFO):** último a entrar, primeiro a sair. Uso: desfazer, histórico, expressões balanceadas. Java: `ArrayDeque` com `push`/`pop`/`peek`.

**Fila (FIFO):** primeiro a entrar, primeiro a sair. Uso: atendimento, BFS. Java: `ArrayDeque` com `offer`/`poll`/`peek`.

Mesma sequência A,B,C sai diferente em cada uma:

| Estrutura | Regra | Saída de A,B,C |
|---|---|---|
| Pilha | LIFO | C, B, A |
| Fila | FIFO | A, B, C |
| Fila de prioridade | por comparação | a que "vence" sai primeiro |

---

## 5. Conectando com as 5 questões resolvidas

| Questão | Estrutura | Padrão dos slides que ela usa |
|---|---|---|
| Q1 Bolsas | Heap (min-heap de tamanho K) | Top-K maiores + desempate por menor ID |
| Q2 Editor | Pilha | LIFO p/ desfazer |
| Q3 RU | Duas filas | FIFO + regra de escolha entre filas |
| Q4 Playlist | Lista encadeada simples | Inserção no fim com `fim`, remoção com `anterior` |
| Q5 Estoque | ABB | Inserção/busca/remoção 3 casos + intervalo no CONTAR |

---

## 6. Checklist final (2 min antes de entregar cada questão)

1. **Estrutura certa?** Releia a tabela de decisão do início.
2. **Desempate programado?** O enunciado quase sempre diz "menor id", "maior nota"...
3. **Caso vazio tratado?** `isEmpty()` antes de `poll`/`pop`/`peek`.
4. **Formato de saída exato?** Espaços, quebras, mensagens (`VAZIA`, `VAZIO`, `INCOMPATIVEL`).
5. **Retorno da remoção em BST atribuído?** `raiz = remover(raiz, v)`.
6. **Iterador de heap NÃO é ordenado** — para ordem, use `poll()` em loop.
7. **Limites:** cabe em `int`? Nota decimal → `double` ou multiplicar por 100.
