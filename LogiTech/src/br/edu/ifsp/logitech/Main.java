package br.edu.ifsp.logitech;

import br.edu.ifsp.logitech.controller.ProcessadorDeLote;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    // Caractere invisível (U+FEFF) que alguns editores gravam no início de um arquivo UTF-8.
    private static final String BOM = "\uFEFF";

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        List<String> linhas = lerLinhas(entrada);

        ProcessadorDeLote processador = new ProcessadorDeLote();
        List<String> saida = processador.processar(linhas);
        for (String linha : saida) {
            System.out.println(linha);
        }
    }

    // Guarda cada linha como veio, inclusive as em branco, que contam na numeração LINHA<n> (RN 11).
    // A única exceção é o BOM no início do arquivo: ele é tirado da primeira linha, porque o trim não o remove
    // e o ID da primeira encomenda deixaria de ser um inteiro.
    public static List<String> lerLinhas(Scanner entrada) {
        List<String> linhas = new ArrayList<>();
        while (entrada.hasNextLine()) {
            String linha = entrada.nextLine();
            if (linhas.isEmpty() && linha.startsWith(BOM)) {
                linha = linha.substring(BOM.length());
            }
            linhas.add(linha);
        }
        return linhas;
    }
}
