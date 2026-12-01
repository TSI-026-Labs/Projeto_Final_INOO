package br.edu.ifsp.logitech.model.status;

public class EmTransito extends Status {

    @Override
    public Status entregar() {
        return new Entregue();
    }

    @Override
    public String getNome() {
        return "EM_TRANSITO";
    }
}
