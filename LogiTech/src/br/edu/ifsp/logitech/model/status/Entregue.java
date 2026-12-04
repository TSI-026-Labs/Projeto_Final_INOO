package br.edu.ifsp.logitech.model.status;

public class Entregue extends Status {

    @Override
    public boolean permiteTrocaDePerfil() {
        return false;
    }

    @Override
    public boolean contaParaAuditoria() {
        return true;
    }

    @Override
    public String getNome() {
        return "ENTREGUE";
    }
}
