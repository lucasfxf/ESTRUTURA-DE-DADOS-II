import java.util.ArrayList;
import java.util.List;

public class Questao13 {
    static void mostrar(String titulo, int vertices, int[][] arestas, boolean direcionado) {
        int[][] adj = new int[vertices + 1][vertices + 1];
        int[][] inc = new int[vertices + 1][arestas.length];
        List<List<Integer>> lista = new ArrayList<>();

        for (int i = 0; i <= vertices; i++) lista.add(new ArrayList<>());
        for (int j = 0; j < arestas.length; j++) {
            int origem = arestas[j][0];
            int destino = arestas[j][1];
            adj[origem][destino] = 1;
            lista.get(origem).add(destino);
            inc[origem][j] = direcionado ? -1 : 1;
            inc[destino][j] = 1;

            if (!direcionado) {
                adj[destino][origem] = 1;
                lista.get(destino).add(origem);
            }
        }

        System.out.println("\n" + titulo);
        System.out.println("Matriz de adjacencia:");
        System.out.print("    ");
        for (int i = 1; i <= vertices; i++) System.out.printf("%3d", i);
        System.out.println();
        for (int i = 1; i <= vertices; i++) {
            System.out.printf("%3d ", i);
            for (int j = 1; j <= vertices; j++) System.out.printf("%3d", adj[i][j]);
            System.out.println();
        }

        System.out.println("Matriz de incidencia:");
        System.out.print("    ");
        for (int j = 0; j < arestas.length; j++) System.out.printf("%3s", "e" + (j + 1));
        System.out.println();
        for (int i = 1; i <= vertices; i++) {
            System.out.printf("%3d ", i);
            for (int j = 0; j < arestas.length; j++) System.out.printf("%3d", inc[i][j]);
            System.out.println();
        }

        System.out.println("Lista de adjacencia:");
        for (int i = 1; i <= vertices; i++) {
            lista.get(i).sort(Integer::compareTo);
            System.out.println(i + " -> " + lista.get(i));
        }
    }

    public static void main(String[] args) {
        int[][] a = {{1,2}, {1,4}, {2,5}, {4,5}, {2,3}};
        int[][] b = {{1,2}, {2,4}, {3,1}, {4,3}, {3,2}, {1,4}};

        mostrar("QUESTAO 13A - Nao direcionado", 5, a, false);
        mostrar("QUESTAO 13B - Direcionado", 4, b, true);
        System.out.println("\nIncidencia dirigida: -1 na origem, +1 no destino.");
    }
}
