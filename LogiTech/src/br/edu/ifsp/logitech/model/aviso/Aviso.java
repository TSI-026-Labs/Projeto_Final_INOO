package br.edu.ifsp.logitech.model.aviso;

import br.edu.ifsp.logitech.model.status.Status;
import br.edu.ifsp.logitech.model.transporte.Posicao;

// 2.1.4: retrato imutável de uma mudança, sem setters. O CO₂ já vem calculado com o perfil vigente no instante do
// aviso, e por isso não muda se o perfil do transporte mudar depois. Status e Posicao também não têm setters.
public class Aviso {
    private int id;
    private Status status;
    private Posicao posicao;
    private double co2;

    public Aviso(int id, Status status, Posicao posicao, double co2) {
        this.id = id;
        this.status = status;
        this.posicao = posicao;
        this.co2 = co2;
    }

    public int getId() {
        return this.id;
    }

    public Status getStatus() {
        return this.status;
    }

    // 3.7, item 2: a posição pode estar ausente (null por dentro); quem usa pergunta antes com temPosicao().
    public Posicao getPosicao() {
        return this.posicao;
    }

    public boolean temPosicao() {
        return this.posicao != null;
    }

    public double getCo2() {
        return this.co2;
    }
}
