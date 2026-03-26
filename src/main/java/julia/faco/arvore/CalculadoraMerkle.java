package julia.faco.arvore;

import julia.faco.util.GeradorHash;
import julia.faco.util.LeitorArquivo;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

public class CalculadoraMerkle {
    public static String geraHashArvore(TreeSet<String> arvore) {
        if (arvore == null || arvore.isEmpty()) {
            return null;
        }

        List<String> listaOrdenada = new ArrayList<>(arvore);
        return constroiHashRecursivo(listaOrdenada, 0, listaOrdenada.size() - 1);
    }

    private static String constroiHashRecursivo(List<String> lista, int inicio, int fim) {
        // 1. Lado inexistente (não aplica a hash para null)
        if (inicio > fim) {
            return null;
        }

        // 2. A MÁGICA ACONTECE AQUI: Arredondando para cima!
        // Isso faz com que a árvore simulada bata perfeitamente com a estrutura da sua AVL.
        int meio = (int) Math.ceil((inicio + fim) / 2.0);

        String valorP = lista.get(meio);
        String hashP = GeradorHash.stringToSHA1(valorP);

        // 3. Nó Folha: Retorna apenas o próprio hash
        if (inicio == fim) {
            return hashP;
        }

        // 4. Busca os hashes dos filhos (esquerda e direita)
        String hashA = constroiHashRecursivo(lista, inicio, meio - 1);
        String hashB = constroiHashRecursivo(lista, meio + 1, fim);

        // 5. Concatena os hashes reais que existem (ignora nuConcatena os hashes reais que existem (ignora nulos)
        StringBuilder combinacao = new StringBuilder();
        if (hashA != null) {
            combinacao.append(hashA);
        }
        if (hashB != null) {
            combinacao.append(hashB);
        }
        combinacao.append(hashP); // P sempre no final

        // 6. Retorna o hash envolvente da sub-árvore
        return GeradorHash.stringToSHA1(combinacao.toString());
    }
}
