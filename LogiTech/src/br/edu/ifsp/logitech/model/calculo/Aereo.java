package br.edu.ifsp.logitech.model.calculo;

public class Aereo extends Modal {

    @Override
    protected double custoPorKm() {
        return 4.00;
    }

    @Override
    protected double custoPorKg() {
        return 2.50;
    }

    @Override
    protected double velocidade() {
        return 800;
    }

    @Override
    protected double manuseio() {
        return 6;
    }

    @Override
    protected double fatorEmissao() {
        return 0.602;
    }

    @Override
    protected double capacidadeMaxima() {
        return 5000;
    }
}
