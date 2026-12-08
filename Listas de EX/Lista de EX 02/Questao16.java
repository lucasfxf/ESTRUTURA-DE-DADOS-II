import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Questao16 {
    static final int INFINITO = 999999;
    static final int TOTAL = 7;
    static int[][] grafo = new int[TOTAL][TOTAL];

    static void aresta(char origem, char destino, int peso) {
        int a = origem - 'A';
        int b = destino - 'A';
        grafo[a][b] = peso;
        grafo[b][a] = peso;
    }

    public static void main(String[] args) {
        aresta('A','B',7);
        aresta('A','D',5);
        aresta('B','C',8);
        aresta('B','D',9);
        aresta('B','E',7);
        aresta('C','E',5);
        aresta('D','E',15);
        aresta('D','F',6);
        aresta('E','F',8);
        aresta('E','G',9);
        aresta('F','G',11);

        int[] dist = new int[TOTAL];
        int[] anterior = new int[TOTAL];
        boolean[] visitado = new boolean[TOTAL];
        for (int i = 0; i < TOTAL; i++) {
            dist[i] = INFINITO;
            anterior[i] = -1;
        }
        dist[0] = 0;

        for (int passo = 0; passo < TOTAL; passo++) {
            int atual = -1;
            for (int i = 0; i < TOTAL; i++) {
                if (!visitado[i] && (atual == -1 || dist[i] < dist[atual])) {
                    atual = i;
                }
            }
            if (atual == -1 || dist[atual] == INFINITO) break;
            visitado[atual] = true;

            for (int vizinho = 0; vizinho < TOTAL; vizinho++) {
                int peso = grafo[atual][vizinho];
                if (peso > 0 && !visitado[vizinho] && dist[atual] + peso < dist[vizinho]) {
                    dist[vizinho] = dist[atual] + peso;
                    anterior[vizinho] = atual;
                }
            }
        }

        System.out.println("QUESTAO 16 - Dijkstra a partir de A");
        System.out.println("Vertice | Distancia | Anterior (prev)");
        for (int i = 0; i < TOTAL; i++) {
            String prev = anterior[i] == -1 ? "-" : "" + (char)('A' + anterior[i]);
            System.out.printf("   %c    |    %2d     | %s%n", (char)('A' + i), dist[i], prev);
        }

        List<Character> caminho = new ArrayList<>();
        int destino = 'G' - 'A';
        for (int atual = destino; atual != -1; atual = anterior[atual]) {
            caminho.add((char)('A' + atual));
        }
        Collections.reverse(caminho);
        System.out.println("Menor caminho A -> G: " + caminho);
        System.out.println("Custo total: " + dist[destino]);
    }
}
