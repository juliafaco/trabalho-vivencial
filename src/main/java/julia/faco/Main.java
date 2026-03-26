package julia.faco;

import julia.faco.arvore.CalculadoraMerkle;
import julia.faco.arvore.GeradorArvore;
import julia.faco.arvore.ProcessadorLinha;
import julia.faco.util.LeitorArquivo;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        List<String> listaDeLinhas = LeitorArquivo.lerArquivo("src/main/resources/teste.txt");

        List<String> listaDePalavras = new ArrayList<>();
        Stack<TreeSet<String>> pilha = new Stack<>();

        for (String linha : listaDeLinhas){
            listaDePalavras = ProcessadorLinha.extrairPalavras(linha);
            TreeSet<String> arvore = GeradorArvore.construirArvore(listaDePalavras);
            pilha.add(arvore);
        }

        StringBuilder sb = new StringBuilder();

        while (!pilha.isEmpty()) {
            TreeSet<String> arvoreDoTopo = pilha.pop();
            String hashGerado = CalculadoraMerkle.geraHashArvore(arvoreDoTopo);
            sb.append(hashGerado).append("\n");
        }

        System.out.println(sb.toString());
    }
}