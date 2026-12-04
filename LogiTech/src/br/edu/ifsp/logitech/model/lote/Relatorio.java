package br.edu.ifsp.logitech.model.lote;

import br.edu.ifsp.logitech.model.calculo.ResultadoCalculo;

// Acumula os totais do lote enquanto as linhas passam, sem guardar a lista de resultados (uma passagem, O(n)).
public class Relatorio {
    private double custoTotal;
    private double somaTempos;
    private double co2Total;
    private int validas;
    private int rejeitadas;

    // O resultado já vem arredondado (2.1.2), e os totais somam esses valores (RN 5).
    public void registrarValida(ResultadoCalculo resultado) {
        this.custoTotal += resultado.getFrete();
        this.somaTempos += resultado.getTempo();
        this.co2Total += resultado.getCo2();
        this.validas++;
    }

    // A rejeitada só é contada: não entra nos totais nem na média (RN 6).
    public void registrarRejeitada() {
        this.rejeitadas++;
    }

    // A média é arredondada só aqui, no fim (RN 5). Sem válidas, vale 0, sem divisão por zero.
    public double getTempoMedio() {
        if (this.validas == 0) {
            return 0;
        }
        return ResultadoCalculo.arredondar(this.somaTempos / this.validas);
    }

    public double getCustoTotal() {
        return this.custoTotal;
    }

    public double getCo2Total() {
        return this.co2Total;
    }

    public int getValidas() {
        return this.validas;
    }

    public int getRejeitadas() {
        return this.rejeitadas;
    }
}
