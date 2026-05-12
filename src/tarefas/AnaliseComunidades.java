package tarefas;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import base.Graph;
import base.In;
import breadth.BreadthFirstPaths;
import exercise.CC;

/**
 * Tarefa 4 — Análise de comunidades em uma rede.
 *
 * <p>Usa {@link CC} para detectar componentes conexas e identificar:
 * <ul>
 *   <li>quantas comunidades existem;</li>
 *   <li>qual é o "componente gigante" (o maior);</li>
 *   <li>os membros de cada componente, ordenados por tamanho desc.;</li>
 *   <li>se duas pessoas estão na mesma comunidade — e, se sim, qual o caminho
 *       mais curto entre elas (via {@link BreadthFirstPaths}).</li>
 * </ul>
 *
 * <p>Observação pedagógica: {@code CC} pré-computa as componentes em O(V+E)
 * no construtor. Depois, {@code connected(v,w)}, {@code id(v)} e {@code size(v)}
 * custam O(1). Use isso para evitar reprocessar o grafo a cada consulta.
 */
public class AnaliseComunidades {

    private final Graph G;
    private final CC cc;

    public AnaliseComunidades(Graph G) {
        this.G = G;
        this.cc = new CC(G);
    }

    public int numeroDeComunidades() {
        // TODO: usar cc.count()
        return 0;
    }

    /**
     * Retorna o id da maior componente (em caso de empate, qualquer um dos maiores).
     */
    public int idDoComponenteGigante() {
        // TODO: para cada vértice v, verificar cc.size(v); guardar o id (cc.id(v))
        // do que tiver maior tamanho. Atenção: você só precisa olhar UM vértice
        // por componente — mas tudo bem se percorrer todos.
        return -1;
    }

    /**
     * Devolve uma lista de listas: a posição {@code k} contém os vértices da
     * k-ésima maior comunidade (ordenada por tamanho desc.).
     */
    public List<List<Integer>> comunidadesOrdenadas() {
        // TODO:
        // 1. Crie um List<List<Integer>> de tamanho cc.count(), cada posição
        //    com uma lista vazia.
        // 2. Para cada vértice v de 0 a G.V()-1, faça buckets.get(cc.id(v)).add(v).
        // 3. Ordene a lista de listas por tamanho decrescente
        //    (use buckets.sort(Comparator.comparingInt(List::size).reversed())).
        // 4. Devolva.
        return new ArrayList<>();
    }

    /**
     * Diz se {@code v} e {@code w} estão na mesma comunidade e, se sim,
     * imprime o caminho mais curto entre eles.
     */
    public void mesmaComunidade(int v, int w) {
        if (!cc.connected(v, w)) {
            System.out.printf("%d e %d NÃO estão na mesma comunidade.%n", v, w);
            return;
        }
        System.out.printf("%d e %d estão na mesma comunidade (id = %d, tamanho = %d).%n",
                v, w, cc.id(v), cc.size(v));

        // TODO: usar BreadthFirstPaths(G, v) e imprimir o caminho até w
        // (com setas: "v -> ... -> w") e a distância (distTo).
    }

    public static void main(String[] args) {
        // tinyG.txt tem 3 componentes — ótimo para testar.
        In in = new In(new File("tinyG.txt"));
        Graph G = new Graph(in);
        AnaliseComunidades a = new AnaliseComunidades(G);

        System.out.println("Número de comunidades: " + a.numeroDeComunidades());
        System.out.println("Comunidade gigante (id): " + a.idDoComponenteGigante());

        System.out.println("Comunidades por tamanho:");
        int k = 1;
        for (List<Integer> comunidade : a.comunidadesOrdenadas()) {
            System.out.printf("  #%d (tam=%d): %s%n", k++, comunidade.size(), comunidade);
        }

        a.mesmaComunidade(0, 5);   // mesma componente em tinyG
        a.mesmaComunidade(0, 7);   // componentes diferentes
        a.mesmaComunidade(9, 12);  // mesma componente
    }
}
