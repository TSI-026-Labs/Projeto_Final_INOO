package br.edu.ifsp.logitech.model.calculo;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class ResultadoCalculo {
    public static final int CASAS_DECIMAIS = 2;

    private double frete;
    private double tempo;
    private double co2;

    // 2.1.2: todo resultado passa por este construtor, então o lote, o transporte e a simulação arredondam no mesmo
    // ponto, sempre depois do perfil (RN 5).
    public ResultadoCalculo(double frete, double tempo, double co2) {
        this.frete = arredondar(frete);
        this.tempo = arredondar(tempo);
        this.co2 = arredondar(co2);
    }

    // Único ponto do arredondamento (2.1.2): 2 casas, HALF_UP.
    // BigDecimal.valueOf parte do valor decimal que o double representa (1.005), e não do binário (1.00499999...),
    // então o HALF_UP é exato: 1,005 vira 1,01. Com Math.round(valor * 100) / 100.0 sairia 1,0.
    // Infinity e NaN voltam como vieram: o BigDecimal lançaria NumberFormatException, e uma distância enorme que
    // passa pela validação não pode derrubar o lote.
    public static double arredondar(double valor) {
        if (!Double.isFinite(valor)) {
            return valor;
        }
        return BigDecimal.valueOf(valor).setScale(CASAS_DECIMAIS, RoundingMode.HALF_UP).doubleValue();
    }

    public double getFrete() {
        return this.frete;
    }

    public double getTempo() {
        return this.tempo;
    }

    public double getCo2() {
        return this.co2;
    }
}
