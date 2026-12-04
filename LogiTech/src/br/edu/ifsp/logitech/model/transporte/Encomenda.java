package br.edu.ifsp.logitech.model.transporte;

import br.edu.ifsp.logitech.model.calculo.Modal;
import br.edu.ifsp.logitech.model.calculo.ResultadoCalculo;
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

    // 2.1.3: a regra de cálculo existe uma vez só. O lote chama com o perfil pedido, e o transporte com o perfil vigente
    // ou com o perfil da simulação. Os valores base andam sem arredondar, e o ResultadoCalculo arredonda no fim (2.1.2).
    public ResultadoCalculo calcular(Perfil perfil) {
        double frete = perfil.aplicarFrete(this.modal.freteBase(this.peso, this.distancia));
        double tempo = perfil.aplicarTempo(this.modal.tempoBase(this.distancia));
        double co2 = perfil.aplicarCo2(this.modal.co2Base(this.peso, this.distancia));
        return new ResultadoCalculo(frete, tempo, co2);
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
