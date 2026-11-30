package br.edu.ifsp.logitech;

import br.edu.ifsp.logitech.controller.ProcessadorDeLote;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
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
    public static List<String> lerLinhas(Scanner entrada) {
        List<String> linhas = new ArrayList<>();
        while (entrada.hasNextLine()) {
            linhas.add(entrada.nextLine());
        }
        return linhas;
    }
}
