package br.edu.ifsp.logitech.model.calculo;

public class Rapido extends PerfilPorMultiplicadores {

    @Override
    protected double multiplicadorFrete() {
        return 1.40;
    }

    @Override
    protected double multiplicadorTempo() {
        return 0.80;
    }

    @Override
    protected double multiplicadorCo2() {
        return 1.15;
    }
}
