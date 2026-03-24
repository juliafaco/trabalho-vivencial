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
        StringBuilder sb = new StringBuilder();

        List<String> listaDePalavras = new ArrayList<>();
        Stack<TreeSet<String>> pilha = new Stack<>();

        for (String linha : listaDeLinhas){
            listaDePalavras = ProcessadorLinha.extrairPalavras(linha);
            pilha.add(GeradorArvore.construirArvore(listaDePalavras));
        }
//        System.out.println(stringToSHA1(stringToSHA1(stringToSHA1("amo") + stringToSHA1("disciplina")) + (stringToSHA1(stringToSHA1("Eu") + stringToSHA1("muito")) + stringToSHA1("essa"))));
        pilha.forEach(arvore -> sb.append(CalculadoraMerkle.geraHashArvore(arvore)).append("\n"));

        System.out.println(sb.toString());
    }
}