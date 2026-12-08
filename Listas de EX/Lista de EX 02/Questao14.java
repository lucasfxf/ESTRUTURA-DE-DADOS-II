import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Questao14 {
    static List<Integer>[] grafo;

    static void aresta(int origem, int destino) {
        grafo[origem].add(destino);
    }

    static void dfs(int atual, boolean[] visitado, List<Integer> resultado) {
        visitado[atual] = true;
        resultado.add(atual);
        for (int vizinho : grafo[atual]) {
            if (!visitado[vizinho]) dfs(vizinho, visitado, resultado);
        }
    }

    static List<Integer> bfs(int inicio) {
        boolean[] visitado = new boolean[10];
        Queue<Integer> fila = new LinkedList<>();
        List<Integer> resultado = new ArrayList<>();
        fila.add(inicio);
        visitado[inicio] = true;

        while (!fila.isEmpty()) {
            int atual = fila.poll();
            resultado.add(atual);
            for (int vizinho : grafo[atual]) {
                if (!visitado[vizinho]) {
                    visitado[vizinho] = true;
                    fila.add(vizinho);
                }
            }
        }
        return resultado;
    }

    @SuppressWarnings("unchecked")
    public static void main(String[] args) {
        grafo = (List<Integer>[]) new List[10];
        for (int i = 1; i <= 9; i++) grafo[i] = new ArrayList<>();

        // Arestas orientadas conforme a figura da questao 14.
        aresta(1,2); aresta(1,3);
        aresta(2,4);
        aresta(3,9);
        aresta(4,5); aresta(4,7);
        aresta(5,3); aresta(5,7);
        aresta(6,2); aresta(6,7);
        aresta(7,8); aresta(7,9);
        aresta(8,6); aresta(8,9);

        for (int i = 1; i <= 9; i++) grafo[i].sort(Integer::compareTo);
        List<Integer> resultadoDFS = new ArrayList<>();
        dfs(1, new boolean[10], resultadoDFS);

        System.out.println("QUESTAO 14 - A partir do vertice 1");
        System.out.println("DFS (profundidade): " + resultadoDFS);
        System.out.println("BFS (largura):      " + bfs(1));
        System.out.println("Vizinhos em ordem crescente; apenas seguindo as setas.");
    }
}
