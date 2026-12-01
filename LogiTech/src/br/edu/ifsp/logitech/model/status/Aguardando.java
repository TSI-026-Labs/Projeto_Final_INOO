package br.edu.ifsp.logitech.model.status;

public class Aguardando extends Status {

    @Override
    public Status iniciarTransito() {
        return new EmTransito();
    }

    @Override
    public String getNome() {
        return "AGUARDANDO";
    }
}
