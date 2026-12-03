package br.edu.ifsp.logitech.model.calculo;

public class Economico extends PerfilPorMultiplicadores {
    private static final double MULTIPLICADOR_FRETE = 0.85;
    private static final double MULTIPLICADOR_TEMPO = 1.25;
    private static final double MULTIPLICADOR_CO2 = 1.00;

    @Override
    protected double multiplicadorFrete() {
        return MULTIPLICADOR_FRETE;
    }

    @Override
    protected double multiplicadorTempo() {
        return MULTIPLICADOR_TEMPO;
    }

    @Override
    protected double multiplicadorCo2() {
        return MULTIPLICADOR_CO2;
    }
}
