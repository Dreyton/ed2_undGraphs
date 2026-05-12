# Tarefas — Estruturas de Dados II: Grafos não-dirigidos

Lista de 4 tarefas progressivas usando o código-base deste repositório. As tarefas reutilizam ao máximo o que já está implementado em `src/base/`, `src/breadth/`, `src/depth/` e `src/exercise/` — você **não** vai reescrever as estruturas de dados; vai usá-las.

## Visão geral

| # | Tarefa | Estrutura/Algoritmo | Esqueleto | Enunciado |
|---|--------|---------------------|-----------|-----------|
| 1 | Análise de uma rede social | `Graph` (adjacências, grau) | `src/tarefas/AnaliseRedeSocial.java` | [tarefas/tarefa-01-rede-social.md](tarefas/tarefa-01-rede-social.md) |
| 2 | Resolução de labirinto com DFS | DFS + `DepthFirstPaths` (novo!) | `src/depth/DepthFirstPaths.java` + `src/tarefas/Labirinto.java` | [tarefas/tarefa-02-labirinto-dfs.md](tarefas/tarefa-02-labirinto-dfs.md) |
| 3 | Grau de separação (Bacon Number) | BFS | `src/tarefas/GrauDeSeparacao.java` | [tarefas/tarefa-03-grau-separacao.md](tarefas/tarefa-03-grau-separacao.md) |
| 4 | Comunidades em uma rede | Componentes conexas (`CC`) + BFS | `src/tarefas/AnaliseComunidades.java` | [tarefas/tarefa-04-comunidades.md](tarefas/tarefa-04-comunidades.md) |

A ordem é deliberadamente progressiva:

- **T1** te apresenta a API de `Graph`.
- **T2** te faz implementar uma extensão de DFS (a única peça que falta no repositório!) e aplicá-la.
- **T3** te mostra que com a estrutura certa (BFS) o problema do caminho mais curto já está resolvido — você só precisa modelar.
- **T4** integra tudo: `CC` para descobrir comunidades, BFS para detalhar uma delas.

## Regras gerais

1. **Não reescreva** `Graph`, `BreadthFirstPaths`, `CC`, etc. Importe e use.
2. Os esqueletos já compilam — eles devolvem valores neutros (`-1`, `0.0`, `false`, listas vazias) onde houver `TODO`. **Sua tarefa é preencher os corpos.**
3. Os `main` dos esqueletos servem como driver de teste — não precisa mudar (mas pode, para testar mais casos).
4. Preserve os cabeçalhos de copyright GPL nos arquivos do Sedgewick/Wayne (`base/`, `breadth/`, `depth/DepthFirstSearch.java`, `exercise/`).

## Como compilar e rodar

Sempre a partir da **raiz do projeto** (porque os fixtures são lidos por caminho relativo, como o `tinyG.txt` original):

```sh
# Compilar tudo
javac -d out/production/ed2_undGraphs -sourcepath src $(find src -name '*.java')

# Rodar as tarefas
java -cp out/production/ed2_undGraphs tarefas.AnaliseRedeSocial
java -cp out/production/ed2_undGraphs tarefas.Labirinto
java -cp out/production/ed2_undGraphs tarefas.GrauDeSeparacao
java -cp out/production/ed2_undGraphs tarefas.AnaliseComunidades

# Testar DFS isoladamente (parte 1 da Tarefa 2)
java -cp out/production/ed2_undGraphs depth.DepthFirstPaths
```

## Fixtures

Já presentes no repositório:

- `tinyG.txt` — 13 vértices, 3 componentes conexas (usado em T4).
- `data/rede-social.txt` — 10 pessoas, 12 amizades (T1).
- `data/labirinto-pequeno.txt` — labirinto 7×9 com `S` e `E` (T2).
- `data/atores-mini.txt` — 10 linhas, ~16 nomes (T3).

Opcionais (baixe do site do livro):

- `https://algs4.cs.princeton.edu/41graph/tinyCG.txt` — pequeno e conexo.
- `https://algs4.cs.princeton.edu/41graph/mediumG.txt` — 250 vértices, 1273 arestas.
- `https://algs4.cs.princeton.edu/41graph/routes.txt` — rotas de voos com nomes (formato com espaço como separador).
- `https://algs4.cs.princeton.edu/41graph/movies.txt` — filmes e atores reais (formato com `/`).

Use os opcionais para testar com volumes mais realistas — especialmente útil em T3 e T4.

## Critérios de avaliação (geral)

Cada enunciado individual lista os pesos específicos. Em todas elas, valorizamos nesta ordem:

1. **Correção** — produz o resultado certo, incluindo casos de borda.
2. **Uso adequado das APIs existentes** — não reinventar a roda.
3. **Clareza do código** — nomes coerentes, sem repetição, comentários só onde a intenção não é óbvia.
4. **Casos de borda** — o esqueleto não testa todos; pense em entradas vazias, vértices isolados, etc.

## Entrega

Entregue os arquivos `.java` que você modificou (mantenha a estrutura de pacotes). Não inclua arquivos `out/` nem `.class`. Se você criou fixtures novos para testar, inclua-os também.

Boa sorte!
