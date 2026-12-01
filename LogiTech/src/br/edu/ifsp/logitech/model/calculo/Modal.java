package br.edu.ifsp.logitech.model.calculo;

public abstract class Modal {
    private static final double LIMITE_CARGA_PESADA_KG = 1000;
    private static final double FATOR_SOBRETAXA = 1.05;
    private static final double KG_POR_TONELADA = 1000;

    public double freteBase(double peso, double distancia) {
        double frete = distancia * this.custoPorKm() + peso * this.custoPorKg();
        if (peso > LIMITE_CARGA_PESADA_KG) {
            frete = frete * FATOR_SOBRETAXA;
        }
        return frete;
    }

    public double tempoBase(double distancia) {
        return distancia / this.velocidade() + this.manuseio();
    }

    public double co2Base(double peso, double distancia) {
        return (peso / KG_POR_TONELADA) * distancia * this.fatorEmissao();
    }

    public boolean excedeCapacidade(double peso) {
        return peso > this.capacidadeMaxima();
    }

    protected abstract double custoPorKm();

    protected abstract double custoPorKg();

    protected abstract double velocidade();

    protected abstract double manuseio();

    protected abstract double fatorEmissao();

    protected abstract double capacidadeMaxima();
}
