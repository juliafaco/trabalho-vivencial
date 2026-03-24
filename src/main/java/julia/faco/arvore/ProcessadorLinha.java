package julia.faco.arvore;

import java.util.ArrayList;
import java.util.List;

public class ProcessadorLinha {
    public static List<String> extrairPalavras(String linha) {
        List<String> listaDePalavras = new ArrayList<>();

        if (linha == null || linha.trim().isEmpty()) {
            return listaDePalavras;
        }

        String[] palavras = linha.split(" ");

        for (String palavra : palavras) {
            if (!palavra.isEmpty()) {
                listaDePalavras.add(palavra);
            }
        }

        return listaDePalavras;
    }
}
