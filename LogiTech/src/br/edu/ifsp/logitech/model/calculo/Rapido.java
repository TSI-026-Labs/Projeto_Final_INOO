package br.edu.ifsp.logitech.model.calculo;

public class Rapido extends PerfilPorMultiplicadores {
    private static final double MULTIPLICADOR_FRETE = 1.40;
    private static final double MULTIPLICADOR_TEMPO = 0.80;
    private static final double MULTIPLICADOR_CO2 = 1.15;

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
