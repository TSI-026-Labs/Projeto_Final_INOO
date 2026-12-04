package br.edu.ifsp.logitech.view;

import br.edu.ifsp.logitech.model.calculo.ResultadoCalculo;
import br.edu.ifsp.logitech.model.lote.Rejeicao;
import br.edu.ifsp.logitech.model.lote.Relatorio;

import java.util.Locale;

// Monta as linhas da saída no formato da RN 11. Não calcula, não arredonda e não imprime.
public class FormatadorDeSaida {
    private static final String SEPARADOR = ";";
    private static final String PREFIXO_VALIDA = "VALIDA";
    private static final String PREFIXO_REJEITADA = "REJEITADA";
    private static final String PREFIXO_RELATORIO = "RELATORIO";

    public String formatarValida(int id, ResultadoCalculo resultado) {
        return PREFIXO_VALIDA
                + SEPARADOR + id
                + SEPARADOR + this.numero(resultado.getFrete())
                + SEPARADOR + this.numero(resultado.getTempo())
                + SEPARADOR + this.numero(resultado.getCo2());
    }

    public String formatarRejeitada(Rejeicao rejeicao) {
        return PREFIXO_REJEITADA
                + SEPARADOR + rejeicao.getIdentificador()
                + SEPARADOR + rejeicao.getMotivo();
    }

    public String formatarRelatorio(Relatorio relatorio) {
        return PREFIXO_RELATORIO
                + SEPARADOR + this.numero(relatorio.getCustoTotal())
                + SEPARADOR + this.numero(relatorio.getTempoMedio())
                + SEPARADOR + this.numero(relatorio.getCo2Total())
                + SEPARADOR + relatorio.getValidas()
                + SEPARADOR + relatorio.getRejeitadas();
    }

    // Único String.format do projeto (2.2.6): vírgula decimal, 2 casas e sem separador de milhar.
    // O Locale é fixo para a saída não depender da máquina da banca.
    private String numero(double valor) {
        return String.format(Locale.forLanguageTag("pt-BR"), "%.2f", valor);
    }
}
