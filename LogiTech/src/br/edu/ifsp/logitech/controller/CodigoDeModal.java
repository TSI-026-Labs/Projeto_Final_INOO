package br.edu.ifsp.logitech.controller;

import br.edu.ifsp.logitech.model.calculo.Modal;

public class CodigoDeModal {
    private String codigo;
    private Modal modal;

    public CodigoDeModal(String codigo, Modal modal) {
        this.codigo = codigo;
        this.modal = modal;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public Modal getModal() {
        return this.modal;
    }
}
