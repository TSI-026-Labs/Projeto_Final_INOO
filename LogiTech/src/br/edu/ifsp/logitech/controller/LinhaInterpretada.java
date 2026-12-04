package br.edu.ifsp.logitech.controller;

import br.edu.ifsp.logitech.model.lote.Rejeicao;
import br.edu.ifsp.logitech.model.transporte.Encomenda;

import java.util.Objects;

// Resultado de uma linha do lote: válida (com encomenda), rejeitada (com rejeição)
// ou em branco (sem nenhum dos dois).
public class LinhaInterpretada {
    private Encomenda encomenda;
    private Rejeicao rejeicao;

    public LinhaInterpretada() {
        this.encomenda = null;
        this.rejeicao = null;
    }

    public LinhaInterpretada(Encomenda encomenda) {
        this.encomenda = Objects.requireNonNull(encomenda);
        this.rejeicao = null;
    }

    public LinhaInterpretada(Rejeicao rejeicao) {
        this.encomenda = null;
        this.rejeicao = Objects.requireNonNull(rejeicao);
    }

    public boolean ehValida() {
        return this.encomenda != null;
    }

    public boolean ehEmBranco() {
        return this.encomenda == null && this.rejeicao == null;
    }

    public Encomenda getEncomenda() {
        return this.encomenda;
    }

    public Rejeicao getRejeicao() {
        return this.rejeicao;
    }
}
