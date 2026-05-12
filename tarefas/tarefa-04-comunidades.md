# Tarefa 4 — Comunidades em uma Rede

**Tempo estimado:** 2h – 3h.
**Tópicos:** Componentes conexas (`CC`), integração com BFS, pré-computação O(V+E) vs consulta O(1).

## Objetivo

Detectar **comunidades** (componentes conexas) em uma rede e responder consultas sobre elas. Esta tarefa **integra tudo** que vimos: usa `CC` (DFS por baixo dos panos) para descobrir as comunidades e usa `BreadthFirstPaths` (Tarefa 3) para calcular o caminho mais curto entre duas pessoas da mesma comunidade.

## APIs a reutilizar

- `base.Graph` — leitura do grafo.
- `exercise.CC` (`src/exercise/CC.java`):
  - `CC(Graph G)` — construtor (pré-computa as componentes em O(V+E)).
  - `int count()` — número total de componentes.
  - `int id(int v)` — id da componente de `v` (entre 0 e `count()-1`).
  - `int size(int v)` — tamanho da componente que contém `v`.
  - `boolean connected(int v, int w)` — true se `v` e `w` estão na mesma componente.
- `breadth.BreadthFirstPaths` — para o caminho mais curto.

> **Importante:** `CC` faz todo o trabalho pesado no construtor. Depois disso, `id`, `size`, `connected` são O(1). **Não reprocesse o grafo** a cada consulta — instancie `CC` uma vez no construtor da sua classe.

## O que implementar

Complete `tarefas.AnaliseComunidades` em `src/tarefas/AnaliseComunidades.java`:

1. `int numeroDeComunidades()` — devolve `cc.count()`.
2. `int idDoComponenteGigante()` — devolve o id da maior componente.
3. `List<List<Integer>> comunidadesOrdenadas()` — devolve as comunidades como lista de listas, ordenadas por tamanho decrescente. Estratégia:
   - Crie `count()` listas vazias (uma por componente).
   - Para cada vértice `v`, adicione `v` na lista de índice `cc.id(v)`.
   - Ordene por tamanho decrescente: `buckets.sort(Comparator.comparingInt(List::size).reversed());`
4. `void mesmaComunidade(int v, int w)` — imprime se estão ou não na mesma comunidade. **Se estiverem**, use `BreadthFirstPaths(G, v)` para imprimir também o caminho mais curto entre eles e a distância (`distTo(w)`).

## Fixture

Usa `tinyG.txt` (já no repositório raiz), que tem 13 vértices e **3 componentes conexas**: `{0..6}`, `{7,8}`, `{9..12}`.

### Saída esperada

```
Número de comunidades: 3
Comunidade gigante (id): 0
Comunidades por tamanho:
  #1 (tam=7): [0, 1, 2, 3, 4, 5, 6]
  #2 (tam=4): [9, 10, 11, 12]
  #3 (tam=2): [7, 8]
0 e 5 estão na mesma comunidade (id = 0, tamanho = 7).
  Caminho: 0 -> 5 (distância = 1)
0 e 7 NÃO estão na mesma comunidade.
9 e 12 estão na mesma comunidade (id = 2, tamanho = 4).
  Caminho: 9 -> 12 (distância = 1)
```

(os ids das componentes podem variar dependendo da ordem em que `CC` as descobre)

## Fixture grande opcional

Baixe `https://algs4.cs.princeton.edu/41graph/mediumG.txt` (250 vértices) e teste se sua implementação ainda é rápida. Pergunta para reflexão: o `mediumG.txt` é totalmente conexo (1 componente) ou tem várias?

## Critérios de avaliação

| Critério | Peso |
|----------|------|
| Uso correto de `CC` (sem reimplementar) | 30% |
| `comunidadesOrdenadas` correta | 30% |
| Integração com `BreadthFirstPaths` em `mesmaComunidade` | 25% |
| Identificação da comunidade gigante | 10% |
| Saída clara e formatada | 5% |

## Casos de borda obrigatórios

- Grafo totalmente conexo: `count() == 1`, "comunidade gigante" contém todos.
- Grafo desconectado com vários vértices isolados: cada um forma sua própria componente de tamanho 1.
- `mesmaComunidade(v, v)`: trivialmente true; caminho de tamanho 1 (só `v`).

## Pergunta para discussão (responda em 3-5 linhas no topo do seu `.java`)

Por que faz sentido que `CC` gaste O(V+E) no construtor para depois responder `connected(v, w)` em O(1)? Em que situações essa estratégia (pré-computação) é vantajosa? Em que situações seria desperdício?

## Como rodar

```sh
javac -d out/production/ed2_undGraphs -sourcepath src $(find src -name '*.java')
java -cp out/production/ed2_undGraphs tarefas.AnaliseComunidades
```
