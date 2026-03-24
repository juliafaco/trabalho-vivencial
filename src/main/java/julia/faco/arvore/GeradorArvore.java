package julia.faco.arvore;

import java.util.List;
import java.util.TreeSet;

public class GeradorArvore {
    public static TreeSet<String> construirArvore(List<String> lista) {

        TreeSet<String> arvore = new TreeSet<>(
                (a, b) -> a.compareToIgnoreCase(b)
        );

        for (int i = lista.size() - 1; i >= 0; i--) {
            arvore.add(lista.get(i));
        }

        return arvore;
    }
}
