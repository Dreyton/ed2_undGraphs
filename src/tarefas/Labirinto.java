package tarefas;

import java.io.File;

import base.Graph;
import base.In;
import depth.DepthFirstPaths;

/**
 * Tarefa 2 (parte 2) — Resolver um labirinto modelando-o como grafo.
 *
 * <p>O labirinto é lido de um arquivo no formato:
 * <pre>
 *   linhas colunas
 *   #######
 *   #S....#
 *   #.###.#
 *   #...#.#
 *   ###.#E#
 *   #######
 * </pre>
 * onde {@code #} é parede, {@code .} é caminho livre, {@code S} é o início
 * (start) e {@code E} é o fim (end). O labirinto está em
 * {@code data/labirinto-pequeno.txt}.
 *
 * <p>Cada célula livre vira um vértice (id = {@code linha * colunas + coluna}).
 * Duas células livres ortogonalmente adjacentes (acima/abaixo/esquerda/direita)
 * têm uma aresta entre si.
 *
 * <p>Depois de construir o grafo, use {@link DepthFirstPaths} (sua implementação
 * da parte 1) para verificar se há caminho entre S e E, e para reconstruí-lo.
 * Imprima o labirinto com o caminho marcado com {@code *}.
 */
public class Labirinto {

    private final int linhas;
    private final int colunas;
    private final char[][] mapa;
    private final int idInicio;
    private final int idFim;
    private final Graph G;

    public Labirinto(int linhas, int colunas, char[][] mapa, int idInicio, int idFim, Graph G) {
        this.linhas = linhas;
        this.colunas = colunas;
        this.mapa = mapa;
        this.idInicio = idInicio;
        this.idFim = idFim;
        this.G = G;
    }

    public int idInicio() { return idInicio; }
    public int idFim()    { return idFim; }
    public Graph grafo()  { return G; }

    /**
     * Lê um labirinto do arquivo {@code path} e devolve uma instância pronta
     * (mapa carregado, S/E localizados, grafo de células construído).
     *
     * @param path caminho do arquivo
     * @return labirinto construído
     */
    public static Labirinto carregar(String path) {
        In in = new In(new File(path));
        int linhas = in.readInt();
        int colunas = in.readInt();
        // readLine para consumir o fim-de-linha após os dois ints
        in.readLine();

        char[][] mapa = new char[linhas][colunas];
        int idInicio = -1, idFim = -1;
        for (int i = 0; i < linhas; i++) {
            String linha = in.readLine();
            for (int j = 0; j < colunas; j++) {
                mapa[i][j] = linha.charAt(j);
                if (mapa[i][j] == 'S') idInicio = i * colunas + j;
                if (mapa[i][j] == 'E') idFim    = i * colunas + j;
            }
        }

        Graph G = new Graph(linhas * colunas);

        // TODO: percorrer todas as células (i, j) e, para cada célula que NÃO seja
        // parede (mapa[i][j] != '#'), adicionar arestas para as vizinhas livres à
        // direita (i, j+1) e abaixo (i+1, j). Não precisa adicionar para esquerda/
        // cima porque o grafo é não-dirigido. Cuidado com os limites.

        return new Labirinto(linhas, colunas, mapa, idInicio, idFim, G);
    }

    /**
     * Imprime o mapa com o caminho de S até E marcado com {@code *}.
     * Os caracteres S e E são preservados.
     *
     * @param caminho sequência de ids de células do caminho, ou null se não houver
     */
    public void imprimirComCaminho(Iterable<Integer> caminho) {
        char[][] saida = new char[linhas][colunas];
        for (int i = 0; i < linhas; i++) {
            System.arraycopy(mapa[i], 0, saida[i], 0, colunas);
        }
        if (caminho != null) {
            for (int id : caminho) {
                int i = id / colunas;
                int j = id % colunas;
                if (saida[i][j] == '.') saida[i][j] = '*';
            }
        }
        for (int i = 0; i < linhas; i++) {
            System.out.println(new String(saida[i]));
        }
    }

    public static void main(String[] args) {
        Labirinto lab = Labirinto.carregar("data/labirinto-pequeno.txt");
        System.out.println("Início = " + lab.idInicio() + ", Fim = " + lab.idFim());

        DepthFirstPaths dfs = new DepthFirstPaths(lab.grafo(), lab.idInicio());

        if (!dfs.hasPathTo(lab.idFim())) {
            System.out.println("Sem caminho de S até E.");
            lab.imprimirComCaminho(null);
            return;
        }

        Iterable<Integer> caminho = dfs.pathTo(lab.idFim());
        System.out.println("Caminho encontrado (DFS — não necessariamente o mais curto):");
        lab.imprimirComCaminho(caminho);
    }
}
