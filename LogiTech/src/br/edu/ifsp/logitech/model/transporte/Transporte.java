package br.edu.ifsp.logitech.model.transporte;

import br.edu.ifsp.logitech.model.aviso.Aviso;
import br.edu.ifsp.logitech.model.aviso.interfaces.InteressadoEmPosicao;
import br.edu.ifsp.logitech.model.aviso.interfaces.InteressadoEmStatus;
import br.edu.ifsp.logitech.model.calculo.ResultadoCalculo;
import br.edu.ifsp.logitech.model.calculo.interfaces.Perfil;
import br.edu.ifsp.logitech.model.status.Aguardando;
import br.edu.ifsp.logitech.model.status.Status;

import java.util.ArrayList;
import java.util.List;

// 5.2.4: o transporte é o sujeito do Observer. Conhece só as duas interfaces, nunca as classes dos interessados.
public class Transporte {
    private Encomenda encomenda;
    private Status status;
    private Posicao posicao;
    private Perfil perfilVigente;
    private List<InteressadoEmStatus> interessadosEmStatus = new ArrayList<>();
    private List<InteressadoEmPosicao> interessadosEmPosicao = new ArrayList<>();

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
        this.avisarMudancaDeStatus();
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
        this.avisarMudancaDePosicao();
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

    // 6.3, decisão 7: ignora o null e o interessado que já está na lista. O contains compara o próprio objeto, porque
    // os interessados não sobrescrevem equals; assim ninguém recebe o mesmo aviso duas vezes.
    public void adicionarInteressadoEmStatus(InteressadoEmStatus interessado) {
        if (interessado == null || this.interessadosEmStatus.contains(interessado)) {
            return;
        }
        this.interessadosEmStatus.add(interessado);
    }

    public void removerInteressadoEmStatus(InteressadoEmStatus interessado) {
        this.interessadosEmStatus.remove(interessado);
    }

    public void adicionarInteressadoEmPosicao(InteressadoEmPosicao interessado) {
        if (interessado == null || this.interessadosEmPosicao.contains(interessado)) {
            return;
        }
        this.interessadosEmPosicao.add(interessado);
    }

    public void removerInteressadoEmPosicao(InteressadoEmPosicao interessado) {
        this.interessadosEmPosicao.remove(interessado);
    }

    // 6.3, decisões 4 e 5: o estado já mudou, e um único aviso vai para todos, com o CO₂ do perfil vigente (2.1.4).
    // 6.3, decisão 6: percorre uma cópia da lista, para um interessado poder se remover dentro do statusMudou.
    private void avisarMudancaDeStatus() {
        Aviso aviso = this.montarAviso();
        for (InteressadoEmStatus interessado : new ArrayList<>(this.interessadosEmStatus)) {
            interessado.statusMudou(aviso);
        }
    }

    private void avisarMudancaDePosicao() {
        Aviso aviso = this.montarAviso();
        for (InteressadoEmPosicao interessado : new ArrayList<>(this.interessadosEmPosicao)) {
            interessado.posicaoMudou(aviso);
        }
    }

    private Aviso montarAviso() {
        return new Aviso(this.encomenda.getId(), this.status, this.posicao, this.calcularAtual().getCo2());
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
