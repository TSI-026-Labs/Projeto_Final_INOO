package br.edu.ifsp.logitech.model.calculo;

public class Rodoviario extends Modal {

    @Override
    protected double custoPorKm() {
        return 1.50;
    }

    @Override
    protected double custoPorKg() {
        return 0.40;
    }

    @Override
    protected double velocidade() {
        return 60;
    }

    @Override
    protected double manuseio() {
        return 2;
    }

    @Override
    protected double fatorEmissao() {
        return 0.062;
    }

    @Override
    protected double capacidadeMaxima() {
        return 20000;
    }
}
