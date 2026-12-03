package br.edu.ifsp.logitech.model.calculo;

public class Ecologico extends PerfilPorMultiplicadores {
    private static final double MULTIPLICADOR_FRETE = 1.10;
    private static final double MULTIPLICADOR_TEMPO = 1.10;
    private static final double MULTIPLICADOR_CO2 = 0.70;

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
