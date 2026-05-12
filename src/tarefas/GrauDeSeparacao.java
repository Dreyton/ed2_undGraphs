package tarefas;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import base.Graph;
import base.In;
import breadth.BreadthFirstPaths;

/**
 * Tarefa 3 — Grau de Separação ("Bacon Number") usando BFS.
 *
 * <p>O grafo é lido de um arquivo onde cada linha tem o formato:
 * <pre>
 *   Pessoa|Conhecido1|Conhecido2|...
 * </pre>
 * Por exemplo:
 * <pre>
 *   Kevin Bacon|Tom Hanks|Meryl Streep
 *   Tom Hanks|Steven Spielberg|Meg Ryan
 * </pre>
 * Use {@code |} como separador. A leitura é feita em duas passadas:
 * <ol>
 *   <li>Primeira passada: descobrir todos os nomes únicos, mapeando cada nome
 *       a um índice (inteiro) e armazenando o nome de volta em {@code nomes[]}.</li>
 *   <li>Segunda passada: criar o {@link Graph} com tamanho conhecido e adicionar
 *       as arestas usando os índices.</li>
 * </ol>
 *
 * <p>Depois, {@link BreadthFirstPaths} dá a distância e o caminho mais curto
 * entre duas pessoas — exatamente o que se espera por um "grau de separação".
 */
public class GrauDeSeparacao {

    private final Graph G;
    private final Map<String, Integer> indices;
    private final String[] nomes;

    public GrauDeSeparacao(Graph G, Map<String, Integer> indices, String[] nomes) {
        this.G = G;
        this.indices = indices;
        this.nomes = nomes;
    }

    public Graph grafo() { return G; }
    public int indiceDe(String nome) { return indices.getOrDefault(nome, -1); }
    public String nomeDe(int v) { return nomes[v]; }
    public int numPessoas() { return G.V(); }

    /**
     * Lê o arquivo no formato descrito e devolve uma instância pronta.
     *
     * @param path caminho do arquivo
     * @return grafo de relações com índice de nomes
     */
    public static GrauDeSeparacao carregar(String path) {
        // Primeira passada — coletar nomes únicos
        Map<String, Integer> indices = new HashMap<>();
        In in = new In(new File(path));
        while (in.hasNextLine()) {
            String linha = in.readLine();
            if (linha == null || linha.isBlank()) continue;
            // TODO: separar a linha por "|" (use String.split("\\|"))
            // e para cada nome ainda não presente em `indices`, atribuir
            // o próximo índice (indices.size()).
        }
        in.close();

        String[] nomes = new String[indices.size()];
        for (Map.Entry<String, Integer> e : indices.entrySet()) {
            nomes[e.getValue()] = e.getKey();
        }

        // Segunda passada — adicionar arestas
        Graph G = new Graph(indices.size());
        in = new In(new File(path));
        while (in.hasNextLine()) {
            String linha = in.readLine();
            if (linha == null || linha.isBlank()) continue;
            // TODO: separar por "|"; o primeiro elemento é a pessoa origem;
            // para cada um dos demais, adicionar aresta entre os índices
            // correspondentes (G.addEdge).
        }
        in.close();

        return new GrauDeSeparacao(G, indices, nomes);
    }

    /**
     * Imprime na saída padrão a distância e o caminho mais curto entre
     * {@code origem} e {@code destino}. Se algum nome não estiver no grafo
     * ou não houver caminho, imprima uma mensagem explicativa.
     *
     * @param origem  nome da pessoa de origem
     * @param destino nome da pessoa de destino
     */
    public void grauEntre(String origem, String destino) {
        int s = indiceDe(origem);
        int t = indiceDe(destino);
        if (s < 0) { System.out.println("Não conheço: " + origem); return; }
        if (t < 0) { System.out.println("Não conheço: " + destino); return; }

        // TODO: instanciar BreadthFirstPaths(G, s). Se !hasPathTo(t),
        // imprimir "Sem conexão". Caso contrário, imprimir distTo(t) e o
        // caminho traduzido de volta para nomes (separados por " -> ").
    }

    public static void main(String[] args) {
        GrauDeSeparacao gs = GrauDeSeparacao.carregar("data/atores-mini.txt");
        System.out.println("Pessoas no grafo: " + gs.numPessoas());

        gs.grauEntre("Kevin Bacon", "Marlon Brando");
        gs.grauEntre("Kevin Bacon", "James Dean");
        gs.grauEntre("Kevin Bacon", "Billy Crystal");
        gs.grauEntre("Kevin Bacon", "Pessoa Inexistente");
    }
}
