package br.edu.ifsp.logitech.model.calculo;

public class Ecologico extends PerfilPorMultiplicadores {

    @Override
    protected double multiplicadorFrete() {
        return 1.10;
    }

    @Override
    protected double multiplicadorTempo() {
        return 1.10;
    }

    @Override
    protected double multiplicadorCo2() {
        return 0.70;
    }
}
