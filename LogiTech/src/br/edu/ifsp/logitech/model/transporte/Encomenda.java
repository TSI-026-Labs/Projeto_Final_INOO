package br.edu.ifsp.logitech.model.transporte;

import br.edu.ifsp.logitech.model.calculo.Modal;
import br.edu.ifsp.logitech.model.calculo.interfaces.Perfil;

public class Encomenda {
    private int id;
    private Modal modal;
    private double peso;
    private double distancia;
    private String origem;
    private String destino;
    private Perfil perfilPedido;

    public Encomenda(int id, Modal modal, double peso, double distancia, String origem, String destino,
                     Perfil perfilPedido) {
        this.id = id;
        this.modal = modal;
        this.peso = peso;
        this.distancia = distancia;
        this.origem = origem;
        this.destino = destino;
        this.perfilPedido = perfilPedido;
    }

    public int getId() {
        return this.id;
    }

    public Modal getModal() {
        return this.modal;
    }

    public double getPeso() {
        return this.peso;
    }

    public double getDistancia() {
        return this.distancia;
    }

    public String getOrigem() {
        return this.origem;
    }

    public String getDestino() {
        return this.destino;
    }

    public Perfil getPerfilPedido() {
        return this.perfilPedido;
    }
}
