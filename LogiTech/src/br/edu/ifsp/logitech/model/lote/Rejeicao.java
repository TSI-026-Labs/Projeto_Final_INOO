package br.edu.ifsp.logitech.model.lote;

public class Rejeicao {
    private String identificador;
    private String motivo;

    public Rejeicao(String identificador, String motivo) {
        this.identificador = identificador;
        this.motivo = motivo;
    }

    public String getIdentificador() {
        return this.identificador;
    }

    public String getMotivo() {
        return this.motivo;
    }
}
