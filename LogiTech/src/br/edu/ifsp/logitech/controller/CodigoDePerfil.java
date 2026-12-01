package br.edu.ifsp.logitech.controller;

import br.edu.ifsp.logitech.model.calculo.interfaces.Perfil;

public class CodigoDePerfil {
    private String codigo;
    private Perfil perfil;

    public CodigoDePerfil(String codigo, Perfil perfil) {
        this.codigo = codigo;
        this.perfil = perfil;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public Perfil getPerfil() {
        return this.perfil;
    }
}
