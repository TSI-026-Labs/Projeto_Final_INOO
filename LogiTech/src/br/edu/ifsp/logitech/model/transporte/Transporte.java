package br.edu.ifsp.logitech.model.transporte;

import br.edu.ifsp.logitech.model.calculo.ResultadoCalculo;
import br.edu.ifsp.logitech.model.calculo.interfaces.Perfil;
import br.edu.ifsp.logitech.model.status.Aguardando;
import br.edu.ifsp.logitech.model.status.Status;

// As duas listas de interessados, adicionar e remover, e o envio do Aviso entram com o T32 (PENDENTE abaixo).
public class Transporte {
    private Encomenda encomenda;
    private Status status;
    private Posicao posicao;
    private Perfil perfilVigente;

    public Transporte(Encomenda encomenda) {
        this.encomenda = encomenda;
        this.status = new Aguardando();
        this.posicao = null;
        this.perfilVigente = encomenda.getPerfilPedido();
    }

    public boolean iniciarTransito() {
        return this.aplicarTransicao(this.status.iniciarTransito());
    }

    public boolean entregar() {
        return this.aplicarTransicao(this.status.entregar());
    }

    // 6.3, decisão 3: os passos 4 a 9 da mudança de status ficam escritos uma vez só.
    // O status atual devolve a si mesmo quando rejeita, e o == pergunta se é o mesmo objeto, e não qual é o tipo.
    private boolean aplicarTransicao(Status proximo) {
        if (proximo == this.status) {
            return false;
        }
        this.status = proximo;
        // PENDENTE (T32): montar o Aviso com o status novo e avisar os interessados em status.
        return true;
    }

    // RN 7: o par inteiro é validado antes de criar a posição. RN 8: repetir a posição atual é aceito, sem aviso.
    public boolean atualizarPosicao(double lat, double lon) {
        if (!Posicao.posicaoValida(lat, lon)) {
            return false;
        }
        Posicao nova = new Posicao(lat, lon);
        if (this.temPosicao() && this.posicao.mesmaPosicao(nova)) {
            return true;
        }
        this.posicao = nova;
        // PENDENTE (T32): montar o Aviso com a posição nova e avisar os interessados em posição.
        return true;
    }

    // 6.2: quem decide se a troca pode é o status. A troca não avisa ninguém, aceita ou rejeitada.
    public boolean trocarPerfil(Perfil perfil) {
        if (perfil == null) {
            return false;
        }
        if (!this.status.permiteTrocaDePerfil()) {
            return false;
        }
        this.perfilVigente = perfil;
        return true;
    }

    // 2.1.3 e 6.2: os dois só chamam o cálculo da encomenda, que existe uma vez só.
    // A simulação não muda o perfil vigente, não avisa ninguém e vale em qualquer status, por isso não pergunta ao status.
    public ResultadoCalculo simular(Perfil perfil) {
        return this.encomenda.calcular(perfil);
    }

    public ResultadoCalculo calcularAtual() {
        return this.encomenda.calcular(this.perfilVigente);
    }

    public boolean temPosicao() {
        return this.posicao != null;
    }

    public Status getStatus() {
        return this.status;
    }

    public Posicao getPosicao() {
        return this.posicao;
    }

    public Perfil getPerfilVigente() {
        return this.perfilVigente;
    }
}
