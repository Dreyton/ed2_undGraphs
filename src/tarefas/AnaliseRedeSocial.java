package tarefas;

import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import base.Graph;
import base.In;

/**
 * Tarefa 1 — Análise de uma Rede Social.
 *
 * <p>O grafo modela uma rede de amizades: cada vértice é uma pessoa
 * (identificada pelo índice 0..V-1) e cada aresta indica que duas pessoas
 * são amigas. O enunciado completo está em {@code tarefas/tarefa-01-rede-social.md}.
 *
 * <p>Reutilize APIs já existentes:
 * <ul>
 *   <li>{@link base.Graph#V()}, {@link base.Graph#E()}, {@link base.Graph#adj(int)},
 *       {@link base.Graph#degree(int)}</li>
 *   <li>{@link base.In} para ler o arquivo de fixture</li>
 * </ul>
 */
public class AnaliseRedeSocial {

    private final Graph G;

    public AnaliseRedeSocial(Graph G) {
        this.G = G;
    }

    /**
     * Retorna o vértice (pessoa) com o maior grau na rede.
     * Em caso de empate, retorne o de menor índice.
     *
     * @return índice do vértice mais popular, ou -1 se o grafo não tiver vértices
     */
    public int pessoaMaisPopular() {
        // TODO: percorrer 0..V-1 e usar G.degree(v) para encontrar o máximo.
        return -1;
    }

    /**
     * Retorna o grau médio da rede (2E / V). Use ponto flutuante.
     *
     * @return grau médio, ou 0.0 se o grafo não tiver vértices
     */
    public double grauMedio() {
        // TODO: lembre-se que em grafos não-dirigidos cada aresta contribui
        // para o grau de dois vértices.
        return 0.0;
    }

    /**
     * Retorna a lista de pessoas isoladas (grau 0).
     *
     * @return lista (possivelmente vazia) com os índices das pessoas isoladas
     */
    public List<Integer> pessoasIsoladas() {
        // TODO: percorrer 0..V-1 e coletar quem tem degree == 0.
        return new ArrayList<>();
    }

    /**
     * Retorna os amigos em comum entre {@code v} e {@code w}, isto é,
     * pessoas que são amigas de ambos.
     *
     * @param v primeira pessoa
     * @param w segunda pessoa
     * @return conjunto (possivelmente vazio) com os índices dos amigos em comum
     */
    public Set<Integer> amigosEmComum(int v, int w) {
        // TODO: construir um HashSet com os adjacentes de v e iterar sobre
        // os adjacentes de w testando contains(). Cuidado com v == w.
        return new HashSet<>();
    }

    /** Driver pronto — carrega o fixture e exibe resultados. */
    public static void main(String[] args) {
        In in = new In(new File("data/rede-social.txt"));
        Graph G = new Graph(in);
        AnaliseRedeSocial analise = new AnaliseRedeSocial(G);

        System.out.println("V = " + G.V() + ", E = " + G.E());
        System.out.println("Pessoa mais popular: " + analise.pessoaMaisPopular());
        System.out.printf("Grau médio: %.2f%n", analise.grauMedio());
        System.out.println("Pessoas isoladas: " + analise.pessoasIsoladas());
        System.out.println("Amigos em comum entre 0 e 1: " + analise.amigosEmComum(0, 1));
        System.out.println("Amigos em comum entre 0 e 2: " + analise.amigosEmComum(0, 2));
    }
}
