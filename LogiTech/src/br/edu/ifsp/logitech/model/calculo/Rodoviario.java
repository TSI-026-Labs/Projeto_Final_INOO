package br.edu.ifsp.logitech.model.calculo;

public class Rodoviario extends Modal {
    private static final double CUSTO_POR_KM = 1.50;
    private static final double CUSTO_POR_KG = 0.40;
    private static final double VELOCIDADE = 60;
    private static final double MANUSEIO = 2;
    private static final double FATOR_EMISSAO = 0.062;
    private static final double CAPACIDADE_MAXIMA = 20000;

    @Override
    protected double custoPorKm() {
        return CUSTO_POR_KM;
    }

    @Override
    protected double custoPorKg() {
        return CUSTO_POR_KG;
    }

    @Override
    protected double velocidade() {
        return VELOCIDADE;
    }

    @Override
    protected double manuseio() {
        return MANUSEIO;
    }

    @Override
    protected double fatorEmissao() {
        return FATOR_EMISSAO;
    }

    @Override
    protected double capacidadeMaxima() {
        return CAPACIDADE_MAXIMA;
    }
}
