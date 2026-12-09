# EDL - Guia rápido para a prova (Estruturas de Dados)

> Material de consulta. O código-base da estrutura estará no repositório da prova; use os trechos abaixo como **receita** para adaptar, não como substituição da estrutura dada.

---

## 0. Template base de leitura/saída (C++)

```cpp
#include <bits/stdc++.h>
using namespace std;

int main() {
    ios_base::sync_with_stdio(false);
    cin.tie(nullptr);

    int n;
    if (!(cin >> n)) return 0;

    cout << "resposta" << "\n";
    return 0;
}
```

Para entrada linha a linha até FIM:

```cpp
string line;
while (getline(cin, line)) {
    if (line == "FIM") break;
    // processar line
}
```

---

## 1. Pilha (LIFO)

Onde aparece: parênteses balanceados, desfazer/histórico, próximo maior elemento.

```cpp
stack<int> s;
s.push(x);   // empilha
s.pop();     // remove topo
s.top();     // lê topo
s.empty();
```

Balanceamento de parênteses:

```cpp
bool ok = true;
stack<char> st;
for (char c : str) {
    if (c=='(' || c=='[' || c=='{') st.push(c);
    else {
        if (st.empty()) { ok = false; break; }
        char t = st.top(); st.pop();
        if ((c==')'&&t!='(') || (c==']'&&t!='[') || (c=='}'&&t!='{')) { ok=false; break; }
    }
}
ok = ok && st.empty();
```

Próximo maior elemento (pilha monotônica):

```cpp
vector<int> ng(n, -1);
stack<int> st; // índices com valores decrescentes
for (int i = 0; i < n; i++) {
    while (!st.empty() && v[i] > v[st.top()]) {
        ng[st.top()] = i;
        st.pop();
    }
    st.push(i);
}
```

---

## 2. Fila (FIFO)

Onde aparece: atendimento por ordem de chegada, BFS, simulações.

```cpp
queue<int> q;
q.push(x);   // entra no fim
q.pop();     // sai do início
q.front();
q.empty();
```

BFS em grade:

```cpp
const int INF = 1e9;
vector<vector<int>> dist(R, vector<int>(C, INF));
queue<pair<int,int>> q;
// adicionar inícios com dist 0 e push
int dr[] = {-1,1,0,0}, dc[] = {0,0,-1,1};
while (!q.empty()) {
    auto [r,c] = q.front(); q.pop();
    for (int k=0;k<4;k++){
        int nr=r+dr[k], nc=c+dc[k];
        if (nr<0||nr>=R||nc<0||nc>=C) continue;
        if (dist[nr][nc] != INF) continue;
        if (grid[nr][nc] == '#') continue;
        dist[nr][nc] = dist[r][c]+1;
        q.push({nr,nc});
    }
}
```

Deque (janela deslizante - mínimo):

```cpp
deque<int> dq; // índices com valores crescentes
for (int i=0;i<n;i++){
    while (!dq.empty() && v[dq.back()] >= v[i]) dq.pop_back();
    dq.push_back(i);
    if (dq.front() <= i-k) dq.pop_front();
    // min da janela = v[dq.front()]
}
```

---

## 3. Lista encadeada

Nó e inserção no fim:

```cpp
struct Node {
    int val;
    Node* next;
    Node(int v) : val(v), next(nullptr) {}
};

Node* head = nullptr, *tail = nullptr;
auto pushBack = [&](int v){
    Node* n = new Node(v);
    if (!head) head = tail = n;
    else { tail->next = n; tail = n; }
};
```

Inserção ordenada:

```cpp
Node* insertSorted(Node* head, int v) {
    Node* n = new Node(v);
    if (!head || v <= head->val) { n->next = head; return n; }
    Node* cur = head;
    while (cur->next && cur->next->val < v) cur = cur->next;
    n->next = cur->next;
    cur->next = n;
    return head;
}
```

Remoção por valor:

```cpp
Node* removeVal(Node* head, int v) {
    while (head && head->val == v) { Node* t = head; head = head->next; delete t; }
    if (!head) return nullptr;
    Node* cur = head;
    while (cur->next) {
        if (cur->next->val == v) { Node* t = cur->next; cur->next = t->next; delete t; }
        else cur = cur->next;
    }
    return head;
}
```

Inverter e percorrer:

```cpp
Node* reverse(Node* head) {
    Node* prev = nullptr;
    while (head) {
        Node* nxt = head->next;
        head->next = prev;
        prev = head;
        head = nxt;
    }
    return prev;
}

for (Node* cur = head; cur; cur = cur->next) cout << cur->val << "\n";
```

---

## 4. Árvore binária de busca (BST)

Nó, inserção, busca:

```cpp
struct Node {
    int val;
    Node *left = nullptr, *right = nullptr;
    Node(int v) : val(v) {}
};

Node* insert(Node* root, int v) {
    if (!root) return new Node(v);
    if (v < root->val) root->left = insert(root->left, v);
    else if (v > root->val) root->right = insert(root->right, v);
    return root;
}

Node* search(Node* root, int v) {
    while (root && root->val != v)
        root = (v < root->val) ? root->left : root->right;
    return root;
}
```

Remoção (3 casos):

```cpp
Node* removeNode(Node* root, int v) {
    if (!root) return nullptr;
    if (v < root->val) root->left = removeNode(root->left, v);
    else if (v > root->val) root->right = removeNode(root->right, v);
    else {
        if (!root->left) { Node* r = root->right; delete root; return r; }
        if (!root->right) { Node* l = root->left; delete root; return l; }
        Node* s = root->right;
        while (s->left) s = s->left;      // sucessor
        root->val = s->val;
        root->right = removeNode(root->right, s->val);
    }
    return root;
}
```

Percursos e extremos:

```cpp
// Em ordem (ordem crescente em BST)
void inorder(Node* r){ if(!r) return; inorder(r->left); cout<<r->val<<"\n"; inorder(r->right); }

Node* mn = root; while (mn && mn->left) mn = mn->left;
Node* mx = root; while (mx && mx->right) mx = mx->right;
```

Floor / ceil (chave para "melhor versão <= limite" e "mais próximo de x"):

```cpp
// maior valor <= x
Node* floorBST(Node* root, int x) {
    Node* best = nullptr;
    while (root) {
        if (root->val <= x) { best = root; root = root->right; }
        else root = root->left;
    }
    return best;
}

// menor valor >= x
Node* ceilBST(Node* root, int x) {
    Node* best = nullptr;
    while (root) {
        if (root->val >= x) { best = root; root = root->left; }
        else root = root->right;
    }
    return best;
}
```

---

## 5. Fila de prioridade / Heap

Onde aparece: "priorize o menor/maior", top-K, agendamento.

```cpp
priority_queue<int> pq;                                // max-heap (maior no topo)
priority_queue<int, vector<int>, greater<int>> pq;     // min-heap (menor no topo)

pq.push(x);
pq.top();
pq.pop();
pq.empty();
```

Heap com desempate usando `pair`:

```cpp
// (chave, id): menor chave primeiro; empate -> menor id
priority_queue<pair<int,int>, vector<pair<int,int>>, greater<pair<int,int>>> pq;
pq.push({chave, id});
// top().first = chave, top().second = id
```

Se a prioridade for "maior primeiro" com desempate "menor id", guarde `(nota, -id)` em max-heap ou escreva um comparador:

```cpp
struct Item { int nota; int id; };
struct Cmp {
    bool operator()(const Item& a, const Item& b) const {
        if (a.nota != b.nota) return a.nota < b.nota; // topo = maior nota
        return a.id > b.id;                           // empate: topo = menor id
    }
};
priority_queue<Item, vector<Item>, Cmp> pq;
```

Top-K maiores:

```cpp
priority_queue<int, vector<int>, greater<int>> pq; // min-heap de tamanho K
for (int x : v) {
    pq.push(x);
    if ((int)pq.size() > k) pq.pop();
}
```

---

## 6. Leitura de entrada

| Padrão | Leitura |
|---|---|
| `N` e depois `N` linhas | `cin >> n; for(...) cin >> a;` |
| `N M` | `cin >> n >> m;` |
| Linha até FIM | `while (getline(cin, line) && line != "FIM")` |
| Palavra + número (`PUBLICAR 12`) | `string op; int v; cin >> op >> v;` |
| Comandos com palavras dentro da linha | `getline` + `istringstream` |

Para comandos dentro de uma linha lida com `getline`:

```cpp
istringstream iss(line);
string op; iss >> op;
int x; iss >> x;
```

---

## 7. Erros clássicos

- Usar `top()`/`front()` sem checar `empty()`.
- Inverter a comparação do `priority_queue` (o padrão é max-heap).
- Em BST, não definir regra para duplicatas.
- Usar `getline` depois de `cin >>` sem limpar o buffer (`cin.ignore()`).
- `int` onde o limite pede `long long`.
- Saída com espaço ou quebra de linha diferente do exemplo.

---

## 8. Exemplos resolvidos (estilo da prova)

### 8.1 Impressora rápida (min-heap, desempate por id)

Prioriza menos páginas; empate -> menor id. Se N=0 imprime `VAZIA`.

```cpp
#include <bits/stdc++.h>
using namespace std;

int main() {
    int n;
    cin >> n;
    // (paginas, id): menor primeiro; empate -> menor id
    priority_queue<pair<int,int>, vector<pair<int,int>>, greater<pair<int,int>>> pq;
    for (int i = 0; i < n; i++) {
        int pag, id;
        cin >> pag >> id;
        pq.push({pag, id});
    }
    if (pq.empty()) { cout << "VAZIA\n"; return 0; }
    while (!pq.empty()) {
        cout << pq.top().second << "\n"; // id na ordem de impressão
        pq.pop();
    }
    return 0;
}
```

### 8.2 Seleção de bolsas (top-K maiores notas, desempate menor id)

```cpp
#include <bits/stdc++.h>
using namespace std;

int main() {
    int n, k;
    cin >> n >> k;
    // (nota, -id): max-heap; empate de nota -> menor id vence
    priority_queue<pair<int,int>> pq;
    for (int i = 0; i < n; i++) {
        int id, nota;
        cin >> id >> nota;
        pq.push({nota, -id});
    }
    for (int i = 0; i < k && !pq.empty(); i++) {
        cout << -pq.top().second << "\n";
        pq.pop();
    }
    return 0;
}
```

### 8.3 Versões compatíveis (BST + floor)

`PUBLICAR v` insere, `RETIRAR v` remove, `INSTALAR L` imprime o maior ativo `<= L` ou `INCOMPATIVEL`.

```cpp
#include <bits/stdc++.h>
using namespace std;

struct Node {
    int val;
    Node *left = nullptr, *right = nullptr;
    Node(int v) : val(v) {}
};

Node* insert(Node* root, int v) {
    if (!root) return new Node(v);
    if (v < root->val) root->left = insert(root->left, v);
    else if (v > root->val) root->right = insert(root->right, v);
    return root;
}

Node* removeNode(Node* root, int v) {
    if (!root) return nullptr;
    if (v < root->val) root->left = removeNode(root->left, v);
    else if (v > root->val) root->right = removeNode(root->right, v);
    else {
        if (!root->left) { Node* r = root->right; delete root; return r; }
        if (!root->right) { Node* l = root->left; delete root; return l; }
        Node* s = root->right;
        while (s->left) s = s->left;
        root->val = s->val;
        root->right = removeNode(root->right, s->val);
    }
    return root;
}

int floorBST(Node* root, int L) {
    int best = -1;
    while (root) {
        if (root->val <= L) { best = root->val; root = root->right; }
        else root = root->left;
    }
    return best;
}

int main() {
    int q;
    cin >> q;
    Node* root = nullptr;
    while (q--) {
        string op; int v;
        cin >> op >> v;
        if (op == "PUBLICAR") root = insert(root, v);
        else if (op == "RETIRAR") root = removeNode(root, v);
        else {
            int ans = floorBST(root, v);
            if (ans == -1) cout << "INCOMPATIVEL\n";
            else cout << ans << "\n";
        }
    }
    return 0;
}
```

### 8.4 Ajuste de peça (mais próximo, empate menor medida)

Lê linhas até `FIM`; `MODELO m` insere, `DESCONTINUAR m` remove, `AJUSTAR x` imprime a medida ativa com menor `|m-x|` (empate: menor m) ou `SEM_MODELO`.

```cpp
#include <bits/stdc++.h>
using namespace std;

int main() {
    set<int> catalog; // BST balanceada pronta da STL
    string line;
    while (getline(cin, line)) {
        if (line == "FIM") break;
        if (line.empty()) continue;
        istringstream iss(line);
        string op; iss >> op;
        if (op == "MODELO") {
            int m; iss >> m;
            catalog.insert(m);
        } else if (op == "DESCONTINUAR") {
            int m; iss >> m;
            catalog.erase(m);
        } else if (op == "AJUSTAR") {
            int x; iss >> x;
            if (catalog.empty()) { cout << "SEM_MODELO\n"; continue; }
            auto itUp = catalog.lower_bound(x); // >= x
            int best = -1;
            if (itUp != catalog.end()) best = *itUp;
            if (itUp != catalog.begin()) {
                int d = *prev(itUp);            // <= x
                if (best == -1 || abs(d-x) <= abs(best-x)) best = d;
            }
            cout << best << "\n";
        }
    }
    return 0;
}
```

---

## 9. Checklist antes de entregar

- [ ] Compila sem erro.
- [ ] Casos de borda: N=0, estrutura vazia, primeira operação antes de qualquer inserção.
- [ ] Empate tratado exatamente como no enunciado.
- [ ] Formato de saída idêntico ao exemplo (espaços, quebras, mensagens).
- [ ] Tipos: nota decimal -> use `double` ou multiplique por 100; limites grandes -> `long long`.
