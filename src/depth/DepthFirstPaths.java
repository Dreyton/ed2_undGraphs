package depth;

import java.io.File;

import base.Graph;
import base.In;
import base.Stack;

/**
 * Tarefa 2 (parte 1) — Encontrar caminhos em um grafo via busca em profundidade.
 *
 * <p>Esta classe espelha {@link breadth.BreadthFirstPaths} mas usa DFS recursiva
 * (igual a {@link DepthFirstSearch}). Para cada vértice {@code w} descoberto,
 * registre em {@code edgeTo[w]} o vértice {@code v} a partir do qual chegamos
 * a ele. Isso permite reconstruir o caminho da origem {@code s} até qualquer
 * vértice alcançável.
 *
 * <p>Atenção: o caminho retornado por DFS <em>não</em> é necessariamente o mais
 * curto — esse é o ponto da Tarefa 3.
 */
public class DepthFirstPaths {
    private boolean[] marked;   // marked[v] = existe caminho s-v?
    private int[] edgeTo;       // edgeTo[v] = último vértice antes de v no caminho
    private final int s;        // vértice de origem

    /**
     * Calcula um caminho entre {@code s} e cada vértice alcançável usando DFS.
     *
     * @param G grafo
     * @param s vértice de origem
     */
    public DepthFirstPaths(Graph G, int s) {
        this.s = s;
        marked = new boolean[G.V()];
        edgeTo = new int[G.V()];
        // TODO: chamar dfs(G, s)
    }

    private void dfs(Graph G, int v) {
        // TODO: marcar v; para cada w em G.adj(v) não-marcado, atribuir
        // edgeTo[w] = v e chamar dfs(G, w).
    }

    /**
     * Existe um caminho entre o vértice de origem {@code s} e {@code v}?
     *
     * @param v vértice
     * @return true se existe caminho s-v
     */
    public boolean hasPathTo(int v) {
        // TODO
        return false;
    }

    /**
     * Retorna um caminho entre {@code s} e {@code v}, ou {@code null} se não houver.
     * O caminho deve começar em {@code s} e terminar em {@code v}.
     *
     * @param v vértice destino
     * @return sequência iterável de vértices, ou null
     */
    public Iterable<Integer> pathTo(int v) {
        // TODO: usar uma Stack para empilhar os vértices a partir de v,
        // seguindo edgeTo[] até chegar em s. Empilhar s no final.
        // Retornar a stack (que é Iterable).
        if (!hasPathTo(v)) return null;
        Stack<Integer> path = new Stack<>();
        return path;
    }

    public static void main(String[] args) {
        In in = new In(new File("tinyG.txt"));
        Graph G = new Graph(in);
        int s = 0;
        DepthFirstPaths dfs = new DepthFirstPaths(G, s);

        for (int v = 0; v < G.V(); v++) {
            if (dfs.hasPathTo(v)) {
                System.out.printf("%d para %d:  ", s, v);
                for (int x : dfs.pathTo(v)) {
                    if (x == s) System.out.print(x);
                    else        System.out.print("-" + x);
                }
                System.out.println();
            } else {
                System.out.printf("%d para %d:  sem caminho%n", s, v);
            }
        }
    }
}
