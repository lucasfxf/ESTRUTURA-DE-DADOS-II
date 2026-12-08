import java.util.ArrayList;
import java.util.List;

public class Questao05 {
    static class ArvoreAVL {
        private static class No {
            int valor;
            int altura = 1;
            No esquerda, direita;

            No(int valor) {
                this.valor = valor;
            }
        }

        private No raiz;

        private int altura(No no) {
            return no == null ? 0 : no.altura;
        }

        private void atualizarAltura(No no) {
            no.altura = 1 + Math.max(altura(no.esquerda), altura(no.direita));
        }

        private int fb(No no) {
            return no == null ? 0 : altura(no.direita) - altura(no.esquerda);
        }

        private No rotacaoDireita(No y) {
            No x = y.esquerda;
            No meio = x.direita;
            x.direita = y;
            y.esquerda = meio;
            atualizarAltura(y);
            atualizarAltura(x);
            return x;
        }

        private No rotacaoEsquerda(No x) {
            No y = x.direita;
            No meio = y.esquerda;
            y.esquerda = x;
            x.direita = meio;
            atualizarAltura(x);
            atualizarAltura(y);
            return y;
        }

        private No balancear(No no) {
            atualizarAltura(no);
            int fator = fb(no);

            if (fator < -1) {
                if (fb(no.esquerda) > 0) {
                    System.out.println("Rotacao LR no no " + no.valor);
                    no.esquerda = rotacaoEsquerda(no.esquerda);
                } else {
                    System.out.println("Rotacao LL no no " + no.valor);
                }
                return rotacaoDireita(no);
            }

            if (fator > 1) {
                if (fb(no.direita) < 0) {
                    System.out.println("Rotacao RL no no " + no.valor);
                    no.direita = rotacaoDireita(no.direita);
                } else {
                    System.out.println("Rotacao RR no no " + no.valor);
                }
                return rotacaoEsquerda(no);
            }

            return no;
        }

        public void inserir(int valor) {
            raiz = inserir(raiz, valor);
        }

        private No inserir(No no, int valor) {
            if (no == null) return new No(valor);
            if (valor < no.valor) no.esquerda = inserir(no.esquerda, valor);
            else if (valor > no.valor) no.direita = inserir(no.direita, valor);
            else return no;
            return balancear(no);
        }

        public void remover(int valor) {
            raiz = remover(raiz, valor);
        }

        private No remover(No no, int valor) {
            if (no == null) return null;
            if (valor < no.valor) {
                no.esquerda = remover(no.esquerda, valor);
            } else if (valor > no.valor) {
                no.direita = remover(no.direita, valor);
            } else {
                if (no.esquerda == null) return no.direita;
                if (no.direita == null) return no.esquerda;
                No sucessor = no.direita;
                while (sucessor.esquerda != null) sucessor = sucessor.esquerda;
                no.valor = sucessor.valor;
                no.direita = remover(no.direita, sucessor.valor);
            }
            return balancear(no);
        }

        private void pre(No no, List<Integer> lista) {
            if (no == null) return;
            lista.add(no.valor);
            pre(no.esquerda, lista);
            pre(no.direita, lista);
        }

        private void em(No no, List<Integer> lista) {
            if (no == null) return;
            em(no.esquerda, lista);
            lista.add(no.valor);
            em(no.direita, lista);
        }

        private void pos(No no, List<Integer> lista) {
            if (no == null) return;
            pos(no.esquerda, lista);
            pos(no.direita, lista);
            lista.add(no.valor);
        }

        public void mostrarPercursos() {
            List<Integer> pre = new ArrayList<>();
            List<Integer> em = new ArrayList<>();
            List<Integer> pos = new ArrayList<>();
            pre(raiz, pre);
            em(raiz, em);
            pos(raiz, pos);
            System.out.println("Pre-ordem:  " + pre);
            System.out.println("Em ordem:   " + em);
            System.out.println("Pos-ordem:  " + pos);
        }

        public void mostrarArvore() {
            if (raiz == null) {
                System.out.println("Arvore vazia");
                return;
            }
            System.out.println("Raiz: " + raiz.valor);
            mostrarFilho(raiz.esquerda, "", true, raiz.direita == null);
            mostrarFilho(raiz.direita, "", false, true);
        }

        private void mostrarFilho(No no, String espacos, boolean esquerda, boolean ultimo) {
            if (no == null) return;
            System.out.println(espacos + (ultimo ? "\\-- " : "|-- ")
                    + (esquerda ? "E: " : "D: ") + no.valor);
            String seguintes = espacos + (ultimo ? "    " : "|   ");
            mostrarFilho(no.esquerda, seguintes, true, no.direita == null);
            mostrarFilho(no.direita, seguintes, false, true);
        }
    }

    public static void main(String[] args) {
        ArvoreAVL arvore = new ArvoreAVL();
        int[] valores = {10, 20, 15, 25, 30, 16, 18, 19};

        System.out.println("QUESTAO 5 - AVL");
        for (int valor : valores) {
            System.out.println("Inserindo " + valor);
            arvore.inserir(valor);
        }

        System.out.println("\nAntes da remocao:");
        arvore.mostrarArvore();

        System.out.println("\nRemovendo 30:");
        arvore.remover(30);

        System.out.println("\nArvore final:");
        arvore.mostrarArvore();
        arvore.mostrarPercursos();
    }
}
