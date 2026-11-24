import java.util.*;

public class Grafo<T> {

    public HashMap<T, LinkedList<Aresta<T>>> meuGrafo;
    ArrayList<T> visitados;

    public Grafo() {
        this.meuGrafo = new HashMap<>();
    }

    public boolean adicionarVertice(T vertice) {
        if (!meuGrafo.containsKey(vertice)) {
            meuGrafo.put(vertice, new LinkedList<>());
            return true;
        }
        return false;
    }

    public boolean adicionarAresta(T origem, T destino, int peso, boolean direcionado) {
        if (meuGrafo.containsKey(origem) && meuGrafo.containsKey(destino)) {
            meuGrafo.get(origem).add(new Aresta<>(destino, peso));
            if (!direcionado) {
                meuGrafo.get(destino).add(new Aresta<>(origem, peso));
            }
            return true;
        }
        return false;
    }

    public void mostrarGrafo() {
        for (Map.Entry<T, LinkedList<Aresta<T>>> registro : meuGrafo.entrySet()) {
            T vertice = registro.getKey();
            LinkedList<Aresta<T>> arestas = registro.getValue();
            System.out.print("Vértice " + vertice + ": ");
            for (Aresta<T> aresta : arestas) {
                System.out.print("-> (Destino: " + aresta.vertice + ", Peso: " + aresta.peso + ") ");
            }
            System.out.println("\n");
        }
    }

    public boolean alcance(T origem, T destino) {
        if (!meuGrafo.containsKey(origem) || !meuGrafo.containsKey(destino)) {
            return false;
        }
        visitados = new ArrayList<>();
        return existeCaminho(origem, destino, visitados);
    }

    private boolean existeCaminho(T verticeAtual, T destino, ArrayList<T> visitados) {
        if (verticeAtual.equals(destino)) {
            return true;
        }
        visitados.add(verticeAtual);
        LinkedList<Aresta<T>> adjacencias = meuGrafo.get(verticeAtual);
        if (adjacencias != null) {
            for (Aresta<T> aresta : adjacencias) {
                if (!visitados.contains(aresta.vertice)
                        && existeCaminho(aresta.vertice, destino, visitados)) {
                    return true;
                }
            }
        }
        return false;
    }

    public List<T> buscaEmProfundidade(T verticeInicial) {
        visitados = new ArrayList<>();
        if (meuGrafo.containsKey(verticeInicial)) {
            explorarDFS(verticeInicial, visitados);
        }
        return visitados;
    }

    private void explorarDFS(T verticeAtual, ArrayList<T> visitados) {
        visitados.add(verticeAtual);
        LinkedList<Aresta<T>> adjacencias = meuGrafo.get(verticeAtual);
        if (adjacencias != null) {
            for (Aresta<T> aresta : adjacencias) {
                if (!visitados.contains(aresta.vertice)) {
                    explorarDFS(aresta.vertice, visitados);
                }
            }
        }
    }

    public List<T> exploracaoEmLargura(T verticeInicial) {
        Queue<T> fila = new LinkedList<>();
        HashMap<T, T> predecessores = new HashMap<>();
        visitados = new ArrayList<>();
        if (!meuGrafo.containsKey(verticeInicial)) {
            return visitados;
        }
        fila.add(verticeInicial);
        while (!fila.isEmpty()) {
            T verticeAtual = fila.poll();
            visitados.add(verticeAtual);
            LinkedList<Aresta<T>> adjacencias = meuGrafo.get(verticeAtual);
            if (adjacencias != null) {
                for (Aresta<T> aresta : adjacencias) {
                    if (!visitados.contains(aresta.vertice) && !fila.contains(aresta.vertice)) {
                        fila.add(aresta.vertice);
                        predecessores.put(aresta.vertice, verticeAtual);
                    }
                }
            }
        }
        System.out.println(predecessores);
        System.out.println("Rotas até o vértice inicial:");
        for (Map.Entry<T, T> entry : predecessores.entrySet()) {
            System.out.println("Vértice: " + entry.getKey() + " <- Predecessor: " + entry.getValue());
        }
        return visitados;
    }
}
