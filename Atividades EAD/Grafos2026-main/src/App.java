
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class App {

    static String localizarArquivo(String nome) {
        if (Files.exists(Paths.get(nome))) {
            return nome;
        }

        String outroCaminho = Paths.get("Grafos2026-main", nome).toString();

        if (Files.exists(Paths.get(outroCaminho))) {
            return outroCaminho;
        }

        throw new IllegalStateException("Arquivo não encontrado: " + nome);
    }

    static void carregarCidades(Grafo<Cidade> meuGrafo, HashMap<Integer, Cidade> cepCidades, String caminhoArquivo) throws IOException {
        try (BufferedReader br = Files.newBufferedReader(Paths.get(caminhoArquivo), StandardCharsets.UTF_8)) {
            String linha;

            while ((linha = br.readLine()) != null) {
                String[] campos = linha.split(",");
                String nome = campos[0].trim();
                String estado = campos[1].trim();
                int cep = Integer.parseInt(campos[2].trim());

                Cidade cidade = new Cidade(nome, estado, cep);
                meuGrafo.adicionarVertice(cidade);
                cepCidades.put(cep, cidade);
            }
        }
    }

    static void carregarArestas(Grafo<Cidade> meuGrafo, HashMap<Integer, Cidade> cepCidades, String caminhoArquivo, boolean direcionado) throws IOException {
        try (BufferedReader br = Files.newBufferedReader(Paths.get(caminhoArquivo), StandardCharsets.UTF_8)) {
            String linha;

            while ((linha = br.readLine()) != null) {
                String[] campos = linha.split(",");

                int cepOrigem = Integer.parseInt(campos[0].trim());
                int cepDestino = Integer.parseInt(campos[1].trim());
                int peso = Integer.parseInt(campos[2].trim());

                Cidade origem = cepCidades.get(cepOrigem);
                Cidade destino = cepCidades.get(cepDestino);

                meuGrafo.adicionarAresta(origem, destino, peso, direcionado);
            }
        }
    }

    static void menu() {
        System.out.println("\n1. Adicionar Vértice");
        System.out.println("2. Adicionar Aresta");
        System.out.println("3. Mostrar Grafo");
        System.out.println("4. Verificar Alcance");
        System.out.println("5. Busca em Profundidade DFS");
        System.out.println("6. Exploração em Largura BFS");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        Grafo<Cidade> grafo = new Grafo<>();
        HashMap<Integer, Cidade> cepCidades = new HashMap<>();

        int opcao;
        boolean direcionado = false;

        System.out.println("Tipo de grafo: 1. Não Direcionado  2. Direcionado");
        int tipoGrafo = scanner.nextInt();

        if (tipoGrafo == 2) {
            direcionado = true;
        }

        carregarCidades(grafo, cepCidades, localizarArquivo("cidades5.csv"));
        carregarArestas(grafo, cepCidades, localizarArquivo("arestas5.csv"), direcionado);

        do {
            menu();
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o nome da Cidade: ");
                    String nome = scanner.nextLine();

                    System.out.print("Digite o estado da Cidade: ");
                    String estado = scanner.nextLine();

                    System.out.print("Digite o CEP da Cidade: ");
                    int cep = scanner.nextInt();

                    Cidade cidade = new Cidade(nome, estado, cep);

                    if (grafo.adicionarVertice(cidade)) {
                        System.out.println("Vértice adicionado com sucesso.");
                        cepCidades.put(cep, cidade);
                    } else {
                        System.out.println("Vértice já existe.");
                    }
                    break;

                case 2:
                    System.out.print("Digite o vértice de origem: ");
                    int cepOrigem = scanner.nextInt();
                    Cidade origem = cepCidades.get(cepOrigem);
                    System.out.println("Origem selecionada: " + origem);

                    System.out.print("Digite o vértice de destino: ");
                    int cepDestino = scanner.nextInt();
                    Cidade destino = cepCidades.get(cepDestino);
                    System.out.println("Destino selecionado: " + destino);

                    System.out.print("Digite o peso da aresta: ");
                    int peso = scanner.nextInt();

                    if (grafo.adicionarAresta(origem, destino, peso, direcionado)) {
                        System.out.println("Aresta adicionada com sucesso.");
                    } else {
                        System.out.println("Erro ao adicionar aresta.");
                    }
                    break;

                case 3:
                    grafo.mostrarGrafo();
                    break;

                case 4:
                    System.out.print("Digite o vértice de origem: ");
                    int cepOrigemAlcance = scanner.nextInt();
                    Cidade origemAlcance = cepCidades.get(cepOrigemAlcance);

                    System.out.print("Digite o vértice de destino: ");
                    int cepDestinoAlcance = scanner.nextInt();
                    Cidade destinoAlcance = cepCidades.get(cepDestinoAlcance);

                    if (origemAlcance == null || destinoAlcance == null) {
                        System.out.println("Cidade não encontrada.");
                    } else if (grafo.alcance(origemAlcance, destinoAlcance)) {
                        System.out.println("Há um caminho entre " + origemAlcance + " e " + destinoAlcance);
                    } else {
                        System.out.println("Não há um caminho entre " + origemAlcance + " e " + destinoAlcance);
                    }
                    break;

                case 5:
                    System.out.println("DFS ainda não ativada no menu.");
                    break;

                case 6:
                    System.out.println("BFS ainda não ativada no menu.");
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        scanner.close();
    }
}
