# Tarefa 2 — Resolução de Labirinto com DFS

**Tempo estimado:** 3h – 4h.
**Tópicos:** DFS recursiva, reconstrução de caminho com `edgeTo[]`, modelagem de problema como grafo.

## Objetivo

Esta tarefa tem **duas partes**:

1. **Implementar `depth.DepthFirstPaths`** (a classe ainda não existe no pacote `depth` — só `DepthFirstSearch`). Sua versão deve permitir reconstruir o caminho da origem até cada vértice alcançável.
2. **Modelar um labirinto** (uma matriz de caracteres) como grafo, e usar a sua `DepthFirstPaths` para encontrar um caminho da entrada (`S`) até a saída (`E`).

## APIs a reutilizar

- `base.Graph` — construtor `Graph(int V)`, `addEdge(int, int)`.
- `base.In` — leitura de arquivo (`readInt`, `readLine`).
- `base.Stack` — útil para inverter a sequência ao reconstruir o caminho.
- `depth.DepthFirstSearch` — leia o código antes; sua `DepthFirstPaths` é uma extensão dele.
- `breadth.BreadthFirstPaths` — referência de estilo. **Você não usa BFS aqui** (ele é a Tarefa 3), mas a estrutura da sua classe deve ser parecida.

## O que implementar

### Parte 1 — `src/depth/DepthFirstPaths.java`

Complete:

- `DepthFirstPaths(Graph G, int s)` — inicializa `marked[]` e `edgeTo[]` e dispara `dfs(G, s)`.
- `private void dfs(Graph G, int v)` — DFS recursiva: marque `v`; para cada `w` em `G.adj(v)` que ainda não foi marcado, atribua `edgeTo[w] = v` **antes** de recursar.
- `boolean hasPathTo(int v)` — devolve `marked[v]`.
- `Iterable<Integer> pathTo(int v)` — usa uma `Stack` para empilhar `v`, depois `edgeTo[v]`, depois `edgeTo[edgeTo[v]]`, …, até chegar em `s` (que também deve ir para a pilha). Retorna a `Stack` (ela é `Iterable`).

### Parte 2 — `src/tarefas/Labirinto.java`

O método `carregar(...)` já faz quase tudo (leitura do arquivo, localização de `S` e `E`). Falta apenas **adicionar as arestas** entre células livres ortogonalmente adjacentes:

- Para cada célula `(i, j)` que não seja parede (`!= '#'`):
  - Se `(i, j+1)` existe e também é livre, faça `G.addEdge(i*colunas + j, i*colunas + (j+1))`.
  - Se `(i+1, j)` existe e também é livre, faça `G.addEdge(i*colunas + j, (i+1)*colunas + j)`.

Não precisa adicionar arestas para esquerda/cima — o grafo é não-dirigido.

## Fixture

Arquivo: `data/labirinto-pequeno.txt`:

```
7 9
#########
#S......#
#.#####.#
#.#...#.#
#.#.#.#.#
#...#..E#
#########
```

### Saída esperada (formato — o caminho exato pode variar com a ordem de adjacências)

```
Início = 10, Fim = 52
Caminho encontrado (DFS — não necessariamente o mais curto):
#########
#S*****.#
#.#####*#
#.#...#*#
#.#.#.#*#
#...#..E#
#########
```

> Observe que DFS pode dar caminhos "tortos" — por exemplo, descer toda a coluna esquerda antes de voltar. Isso é normal e motiva a Tarefa 3 (BFS dá o mais curto).

## Critérios de avaliação

| Critério | Peso |
|----------|------|
| `DepthFirstPaths` correta (DFS + `pathTo`) | 40% |
| Modelagem do labirinto (arestas corretas) | 30% |
| Caminho impresso corretamente sobreposto ao mapa | 20% |
| Caso sem caminho tratado (`hasPathTo` falso) | 10% |

## Casos de borda obrigatórios

- Labirinto sem caminho de `S` a `E` (parede separando os dois): o programa deve imprimir "Sem caminho de S até E." e não quebrar.
- `S` e `E` adjacentes: deve imprimir caminho de tamanho 1.
- Células fora dos limites: cuidado ao verificar `(i+1, j)` e `(i, j+1)`.

## Como rodar

```sh
javac -d out/production/ed2_undGraphs -sourcepath src $(find src -name '*.java')
java -cp out/production/ed2_undGraphs tarefas.Labirinto
```

Você também pode testar a `DepthFirstPaths` isoladamente com `tinyG.txt`:

```sh
java -cp out/production/ed2_undGraphs depth.DepthFirstPaths
```
