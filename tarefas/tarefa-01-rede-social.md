# Tarefa 1 — Análise de uma Rede Social

**Tempo estimado:** 1h30 – 2h.
**Tópicos:** estrutura de dados Grafo, iteração sobre adjacências.

## Objetivo

Implementar consultas básicas sobre uma rede de amizades modelada como um grafo não-dirigido. O foco é se familiarizar com a API de `base.Graph` — em particular `adj(v)` e `degree(v)` — sem reimplementar nenhuma estrutura de dados.

## APIs a reutilizar

Você NÃO precisa criar nenhuma classe de grafo. Reaproveite:

- `base.Graph` (`src/base/Graph.java`):
  - `Graph(In in)` — construtor a partir de arquivo.
  - `int V()`, `int E()` — número de vértices e arestas.
  - `int degree(int v)` — grau do vértice.
  - `Iterable<Integer> adj(int v)` — vizinhos do vértice (use `for (int w : G.adj(v))`).
- `base.In` (`src/base/In.java`) — leitor de arquivos.

## O que implementar

Complete a classe `tarefas.AnaliseRedeSocial` em `src/tarefas/AnaliseRedeSocial.java`. Os métodos abaixo já estão declarados com a assinatura correta — você só preenche o corpo:

1. `int pessoaMaisPopular()` — devolve o vértice de maior grau (em caso de empate, o de menor índice). Retorna `-1` se o grafo não tiver vértices.
2. `double grauMedio()` — devolve a média dos graus. Lembre-se: `2*E/V` em grafos não-dirigidos.
3. `List<Integer> pessoasIsoladas()` — lista de vértices com grau 0.
4. `Set<Integer> amigosEmComum(int v, int w)` — interseção dos adjacentes de `v` e `w`.

## Fixture

Arquivo: `data/rede-social.txt` (formato `Graph`: `V`, `E`, pares de vértices). Já contém 10 pessoas e 12 amizades.

### Saída esperada do `main`

```
V = 10, E = 12
Pessoa mais popular: 0
Grau médio: 2.40
Pessoas isoladas: []
Amigos em comum entre 0 e 1: [2]
Amigos em comum entre 0 e 2: [1]
```

## Critérios de avaliação

| Critério | Peso |
|----------|------|
| Correção dos 4 métodos | 60% |
| Uso adequado das APIs existentes (sem reescrever `Graph`) | 20% |
| Clareza e estilo do código | 10% |
| Casos de borda (grafo vazio, vértice isolado, `v == w`) | 10% |

## Casos de borda obrigatórios

- Grafo com 0 vértices: `pessoaMaisPopular()` deve devolver `-1`; `grauMedio()` deve devolver `0.0`.
- `amigosEmComum(v, v)` deve devolver os próprios amigos de `v` (faz sentido matematicamente).
- Pessoas isoladas: testar com um vértice extra sem nenhuma aresta.

## Dicas (opcionais)

<details>
<summary>Dica para `amigosEmComum`</summary>

Coloque os adjacentes de `v` em um `HashSet<Integer>` e itere sobre os adjacentes de `w` chamando `contains`. Custo: O(deg(v) + deg(w)).

</details>

<details>
<summary>Como rodar</summary>

A partir da raiz do projeto:

```sh
javac -d out/production/ed2_undGraphs -sourcepath src $(find src -name '*.java')
java -cp out/production/ed2_undGraphs tarefas.AnaliseRedeSocial
```

</details>
