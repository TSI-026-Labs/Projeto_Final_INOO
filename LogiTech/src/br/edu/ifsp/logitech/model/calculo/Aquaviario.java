package br.edu.ifsp.logitech.model.calculo;

public class Aquaviario extends Modal {

    @Override
    protected double custoPorKm() {
        return 0.60;
    }

    @Override
    protected double custoPorKg() {
        return 0.15;
    }

    @Override
    protected double velocidade() {
        return 30;
    }

    @Override
    protected double manuseio() {
        return 24;
    }

    @Override
    protected double fatorEmissao() {
        return 0.016;
    }

    @Override
    protected double capacidadeMaxima() {
        return 100000;
    }
}
