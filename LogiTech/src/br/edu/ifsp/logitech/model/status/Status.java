package br.edu.ifsp.logitech.model.status;

public abstract class Status {

    public Status iniciarTransito() {
        return this;
    }

    public Status entregar() {
        return this;
    }

    public boolean permiteTrocaDePerfil() {
        return true;
    }

    public boolean contaParaAuditoria() {
        return false;
    }

    public abstract String getNome();
}
