package br.edu.ifsp.logitech.model.calculo;

public class Economico extends PerfilPorMultiplicadores {

    @Override
    protected double multiplicadorFrete() {
        return 0.85;
    }

    @Override
    protected double multiplicadorTempo() {
        return 1.25;
    }

    @Override
    protected double multiplicadorCo2() {
        return 1.00;
    }
}
