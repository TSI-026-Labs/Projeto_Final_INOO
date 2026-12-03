package br.edu.ifsp.logitech.controller;

import br.edu.ifsp.logitech.model.calculo.ResultadoCalculo;
import br.edu.ifsp.logitech.model.lote.Relatorio;
import br.edu.ifsp.logitech.model.transporte.Encomenda;
import br.edu.ifsp.logitech.view.FormatadorDeSaida;

import java.util.ArrayList;
import java.util.List;

// Passos 2 e 7 a 9 da 6.1: percorre as linhas uma vez e devolve a saída, sem imprimir.
public class ProcessadorDeLote {
    private InterpretadorDeLinha interpretador;
    private FormatadorDeSaida formatador;

    public ProcessadorDeLote() {
        this.interpretador = new InterpretadorDeLinha();
        this.formatador = new FormatadorDeSaida();
    }

    // Sem try/catch: a linha inválida chega como uma Rejeicao, e não como exceção (6.1).
    // O relatório é local, para cada lote começar do zero.
    public List<String> processar(List<String> linhas) {
        Relatorio relatorio = new Relatorio();
        List<String> saida = new ArrayList<>();
        int numeroFisico = 0;

        for (String linha : linhas) {
            // Conta também as linhas em branco, por causa do LINHA<n> (RN 11).
            numeroFisico++;
            LinhaInterpretada interpretada = this.interpretador.interpretar(linha, numeroFisico);

            if (interpretada.ehValida()) {
                Encomenda encomenda = interpretada.getEncomenda();
                ResultadoCalculo resultado = encomenda.calcular(encomenda.getPerfilPedido());
                relatorio.registrarValida(resultado);
                saida.add(this.formatador.formatarValida(encomenda.getId(), resultado));
            } else if (!interpretada.ehEmBranco()) {
                relatorio.registrarRejeitada();
                saida.add(this.formatador.formatarRejeitada(interpretada.getRejeicao()));
            }
        }

        saida.add(this.formatador.formatarRelatorio(relatorio));
        return saida;
    }
}
