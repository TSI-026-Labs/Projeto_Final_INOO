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
    // BigDecimal.valueOf parte do texto do double (79.865), e não do valor binário (79.86499999...), por isso o 5 sobe.
    // O -0.0 sai como 0.0, porque o BigDecimal não tem zero negativo (caso da distância -0.0 na 8.3).
    public static double arredondar(double valor) {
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
