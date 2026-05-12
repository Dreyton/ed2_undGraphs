# ED2 — Grafos não-dirigidos

Lista de exercícios em Java sobre grafos não-dirigidos, baseada no código de Sedgewick & Wayne (*Algorithms, 4th Edition*, §4.1). Você vai usar e estender a estrutura `Graph` já implementada para resolver 4 tarefas progressivas: análise de rede social, labirinto via DFS, grau de separação via BFS e detecção de comunidades.

## Pré-requisitos

- JDK 11+ (testado com 21).
- Terminal ou IDE Java (IntelliJ, Eclipse, VS Code com Java extension).

## Como compilar e rodar

A partir da raiz do projeto:

```sh
# Compila tudo
javac -d out/production/ed2_undGraphs -sourcepath src $(find src -name '*.java')

# Roda uma tarefa
java -cp out/production/ed2_undGraphs tarefas.AnaliseRedeSocial
```

> **Importante:** sempre rode a partir da **raiz do projeto** — os arquivos de dados são lidos por caminho relativo (`tinyG.txt`, `data/rede-social.txt`, etc.).

## As 4 tarefas

| # | O que você vai fazer | Arquivo a editar |
|---|----------------------|------------------|
| 1 | Análise de rede de amizades | `src/tarefas/AnaliseRedeSocial.java` |
| 2 | Labirinto resolvido com DFS | `src/depth/DepthFirstPaths.java` + `src/tarefas/Labirinto.java` |
| 3 | Grau de separação (Bacon Number) | `src/tarefas/GrauDeSeparacao.java` |
| 4 | Comunidades em uma rede | `src/tarefas/AnaliseComunidades.java` |

Os enunciados completos estão em [`TAREFAS.md`](TAREFAS.md) (com critérios, casos de borda e saída esperada para cada uma).

## Estrutura do repositório

```
src/
├── base/      # Graph, In, Bag, Stack — APIs que você vai REUSAR
├── breadth/   # BreadthFirstPaths (pronto para usar na T3 e T4)
├── depth/     # DepthFirstSearch (referência) + DepthFirstPaths (você implementa na T2)
├── exercise/  # CC (componentes conexas — usada na T4) e outros
└── tarefas/   # ESQUELETOS que você vai completar
data/          # arquivos de teste (rede-social.txt, labirinto-pequeno.txt, atores-mini.txt)
tinyG.txt      # grafo do livro (13 vértices, 3 componentes)
```

## Dicas

- **Não reescreva** `Graph`, `BreadthFirstPaths`, `CC`, etc. Importe e use.
- Os esqueletos já **compilam e rodam** sem você mexer — comece executando e veja os valores neutros (`-1`, `0.0`, listas vazias) antes de preencher cada `TODO`.
- Use o `main` de cada esqueleto como driver de teste; você pode editar para testar mais casos.
- Em caso de dúvida sobre uma API, leia o Javadoc do arquivo correspondente em `src/base/` ou `src/breadth/`.

## Entrega

Entregue os arquivos `.java` que você modificou (mantendo a estrutura de pacotes). Não inclua `out/` nem `.class`. Se criou novos fixtures para testar, inclua-os também.

Bom trabalho!
