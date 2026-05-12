# Tarefa 3 — Grau de Separação ("Bacon Number") com BFS

**Tempo estimado:** 2h – 3h.
**Tópicos:** BFS para caminho mais curto, modelagem de grafo a partir de nomes (não-inteiros).

## Objetivo

Dado um grafo de pessoas onde cada aresta representa uma relação (ex.: atuaram juntos em algum filme), descobrir o **grau de separação** entre duas pessoas — isto é, a distância em arestas no caminho mais curto entre elas. Esse é exatamente o famoso "Bacon Number".

Diferentemente da Tarefa 2 (que usou DFS para encontrar **algum** caminho), aqui usamos BFS para garantir o **caminho mais curto** — sem precisar tocar no algoritmo: `breadth.BreadthFirstPaths` já está pronto.

## APIs a reutilizar

- `base.Graph` — `Graph(int V)`, `addEdge(int, int)`.
- `base.In` — `hasNextLine()`, `readLine()`, `close()`.
- `breadth.BreadthFirstPaths` — `hasPathTo(v)`, `distTo(v)`, `pathTo(v)`. **Não reescreva BFS.**
- `java.util.HashMap` — para mapear `String -> Integer` (índice no grafo).

## O que implementar

Complete `tarefas.GrauDeSeparacao` em `src/tarefas/GrauDeSeparacao.java`:

1. **Carregamento em duas passadas** (`carregar(String path)`):
   - 1ª passada: ler todas as linhas; para cada nome ainda não visto, atribuir um índice (`indices.size()`).
   - 2ª passada: criar `Graph` de tamanho `indices.size()`; para cada linha, o 1º nome conecta-se a cada um dos demais via `G.addEdge`.
2. **Consulta** (`grauEntre(String origem, String destino)`):
   - Tratar nomes inexistentes (mensagem amigável).
   - Construir `BreadthFirstPaths(G, s)` onde `s = indices.get(origem)`.
   - Se `!hasPathTo(t)`: imprimir "Sem conexão".
   - Caso contrário: imprimir `distTo(t)` e o caminho traduzido de volta para nomes (separados por `" -> "`).

### Formato do arquivo de entrada

Cada linha tem o seguinte formato (separador `|`):

```
Pessoa | Conhecido1 | Conhecido2 | ...
```

(usei espaços por legibilidade — o arquivo real não usa espaços ao redor do `|`).

## Fixture

Arquivo: `data/atores-mini.txt` (10 linhas, 14 atores). Exemplo de início:

```
Kevin Bacon|Tom Hanks|Meryl Streep
Tom Hanks|Steven Spielberg|Meg Ryan
Meryl Streep|Robert De Niro|Dustin Hoffman
...
```

### Saída esperada

```
Pessoas no grafo: 14
Kevin Bacon -> Marlon Brando (distância = 4)
  Kevin Bacon -> Meryl Streep -> Robert De Niro -> Al Pacino -> Marlon Brando
Kevin Bacon -> James Dean (distância = 5)
  Kevin Bacon -> Meryl Streep -> Robert De Niro -> Al Pacino -> Marlon Brando -> James Dean
Kevin Bacon -> Billy Crystal (distância = 3)
  Kevin Bacon -> Tom Hanks -> Meg Ryan -> Billy Crystal
Não conheço: Pessoa Inexistente
```

(o formato exato fica a seu critério, desde que mostre distância e caminho)

## Fixtures externos opcionais

Para testar com dados grandes, baixe do site da Princeton:

- https://algs4.cs.princeton.edu/41graph/routes.txt — rotas de voos do tipo `LAX BOS` (espaço como separador, formato diferente do nosso — adaptar é um exercício extra).
- https://algs4.cs.princeton.edu/41graph/movies.txt — filmes/atores reais (separador `/`, **MUITO** grande).

## Critérios de avaliação

| Critério | Peso |
|----------|------|
| Indexação de nomes em duas passadas | 30% |
| Construção correta do grafo | 20% |
| Uso correto de `BreadthFirstPaths` | 20% |
| Impressão do caminho com nomes | 20% |
| Tratamento de nome inexistente / sem conexão | 10% |

## Pergunta para a discussão (responda em 3 linhas no topo do seu `.java`)

Por que BFS dá o caminho mais curto em número de arestas, e DFS não dá essa garantia? Compare com o que aconteceu na Tarefa 2.

## Casos de borda obrigatórios

- `origem == destino`: distância 0, caminho de tamanho 1.
- Nome digitado errado: mensagem "Não conheço: ...".
- Pessoas em componentes diferentes (sem conexão): mensagem "Sem conexão".

## Como rodar

```sh
javac -d out/production/ed2_undGraphs -sourcepath src $(find src -name '*.java')
java -cp out/production/ed2_undGraphs tarefas.GrauDeSeparacao
```
