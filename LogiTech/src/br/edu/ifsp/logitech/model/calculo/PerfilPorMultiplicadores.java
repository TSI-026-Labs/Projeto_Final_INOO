package br.edu.ifsp.logitech.model.calculo;

import br.edu.ifsp.logitech.model.calculo.interfaces.Perfil;

public abstract class PerfilPorMultiplicadores implements Perfil {

    @Override
    public double aplicarFrete(double base) {
        return base * this.multiplicadorFrete();
    }

    @Override
    public double aplicarTempo(double base) {
        return base * this.multiplicadorTempo();
    }

    @Override
    public double aplicarCo2(double base) {
        return base * this.multiplicadorCo2();
    }

    protected abstract double multiplicadorFrete();

    protected abstract double multiplicadorTempo();

    protected abstract double multiplicadorCo2();
}
