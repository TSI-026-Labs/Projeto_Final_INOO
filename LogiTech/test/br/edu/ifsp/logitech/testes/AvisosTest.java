package br.edu.ifsp.logitech.testes;

import br.edu.ifsp.logitech.model.aviso.AuditoriaAmbiental;
import br.edu.ifsp.logitech.model.aviso.CentralDeControle;
import br.edu.ifsp.logitech.model.aviso.Cliente;
import br.edu.ifsp.logitech.model.calculo.Aquaviario;
import br.edu.ifsp.logitech.model.calculo.Ecologico;
import br.edu.ifsp.logitech.model.calculo.Economico;
import br.edu.ifsp.logitech.model.calculo.Rapido;
import br.edu.ifsp.logitech.model.calculo.Rodoviario;
import br.edu.ifsp.logitech.model.transporte.Encomenda;
import br.edu.ifsp.logitech.model.transporte.Transporte;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

// 8.7 (T40): avisos automáticos com o Transporte e os três interessados assinando, como no exemplo percorrido da 6.3.
// Os casos de cada classe sozinha ficam no AvisoTest, CentralDeControleTest, ClienteTest e AuditoriaAmbientalTest, e os
// do Transporte com um interessado de cada vez no TransporteTest (T32).
public class AvisosTest {
    private static final double TOLERANCIA = 1e-9;

    // Encomenda de exemplo da 8.6: rodoviário, 500 kg, 1000 km, pedida em ECONOMICO (CO₂ 31,00; 35,65 em RAPIDO).
    private Transporte transporteDoExemplo() {
        return new Transporte(new Encomenda(1, new Rodoviario(), 500, 1000, "Sao Paulo", "Recife", new Economico()));
    }

    // Encomenda 3 do gabarito (RN 12): aquaviário, 2000 kg, 3000 km, pedida em ECOLOGICO (CO₂ 67,20).
    private Transporte transporteDaEncomenda3() {
        return new Transporte(new Encomenda(3, new Aquaviario(), 2000, 3000, "Santos", "Belem", new Ecologico()));
    }

    // Quantas linhas a central tem, quantas mensagens o cliente recebeu e quanto a auditoria somou.
    private void confereContagens(int linhas, int mensagens, double co2, CentralDeControle central, Cliente cliente,
                                  AuditoriaAmbiental auditoria) {
        assertEquals(linhas, central.getLog().size());
        assertEquals(mensagens, cliente.getMensagens().size());
        assertEquals(co2, auditoria.getCo2Auditado(), TOLERANCIA);
    }

    // Tabela da 8.7, passo a passo, com o aviso montado em cada passo conferido pelo log (6.3, "Exemplo percorrido").
    @Test
    public void sequenciaDaSecao87ComOsTresInteressados() {
        Transporte transporte = this.transporteDoExemplo();
        CentralDeControle central = new CentralDeControle();
        Cliente cliente = new Cliente();
        AuditoriaAmbiental auditoria = new AuditoriaAmbiental();
        transporte.adicionarInteressadoEmStatus(central);
        transporte.adicionarInteressadoEmPosicao(central);
        transporte.adicionarInteressadoEmStatus(cliente);
        transporte.adicionarInteressadoEmStatus(auditoria);

        // Passo 1: a primeira posição avisa só a central.
        assertTrue(transporte.atualizarPosicao(-23.5, -46.6));
        this.confereContagens(1, 0, 0, central, cliente, auditoria);
        assertEquals("POSICAO | encomenda 1 | AGUARDANDO | posicao -23.5, -46.6", central.getLog().get(0));

        // Passo 2: a mesma posição não é mudança.
        assertTrue(transporte.atualizarPosicao(-23.5, -46.6));
        this.confereContagens(1, 0, 0, central, cliente, auditoria);

        // Passo 3: EM_TRANSITO avisa os três; a auditoria não soma, porque EmTransito não conta.
        assertTrue(transporte.iniciarTransito());
        this.confereContagens(2, 1, 0, central, cliente, auditoria);
        assertEquals("STATUS | encomenda 1 | EM_TRANSITO | posicao -23.5, -46.6", central.getLog().get(1));
        assertEquals("Encomenda 1: status EM_TRANSITO", cliente.getMensagens().get(0));

        // Passo 4: repetir a transição é rejeitado e não avisa.
        assertFalse(transporte.iniciarTransito());
        this.confereContagens(2, 1, 0, central, cliente, auditoria);

        // Passo 5: a troca de perfil não avisa.
        assertTrue(transporte.trocarPerfil(new Rapido()));
        this.confereContagens(2, 1, 0, central, cliente, auditoria);

        // Passo 6: ENTREGUE avisa os três, e a auditoria soma o CO₂ do vigente (RAPIDO), e não o 31,00 do pedido.
        assertTrue(transporte.entregar());
        this.confereContagens(3, 2, 35.65, central, cliente, auditoria);
        assertEquals("STATUS | encomenda 1 | ENTREGUE | posicao -23.5, -46.6", central.getLog().get(2));
        assertEquals("Encomenda 1: status ENTREGUE", cliente.getMensagens().get(1));

        // Passo 7: a posição muda depois da entrega; só a central recebe.
        assertTrue(transporte.atualizarPosicao(-8.0, -34.9));
        this.confereContagens(4, 2, 35.65, central, cliente, auditoria);
        assertEquals("POSICAO | encomenda 1 | ENTREGUE | posicao -8.0, -34.9", central.getLog().get(3));
    }

    // 8.7 e bug 1 da Livraria: a mesma auditoria assina dois transportes entregues e soma os dois (31,00 + 67,20).
    @Test
    public void doisTransportesEntreguesSomamNaMesmaAuditoria() {
        Transporte primeiro = this.transporteDoExemplo();
        Transporte terceiro = this.transporteDaEncomenda3();
        AuditoriaAmbiental auditoria = new AuditoriaAmbiental();
        primeiro.adicionarInteressadoEmStatus(auditoria);
        terceiro.adicionarInteressadoEmStatus(auditoria);

        assertTrue(primeiro.iniciarTransito());
        assertTrue(terceiro.iniciarTransito());
        assertEquals(0, auditoria.getCo2Auditado(), TOLERANCIA);
        assertTrue(primeiro.entregar());
        assertEquals(31.00, auditoria.getCo2Auditado(), TOLERANCIA);
        assertTrue(terceiro.entregar());

        assertEquals(98.20, auditoria.getCo2Auditado(), TOLERANCIA);
    }

    // 8.7, "Conteúdo do log": a linha traz ID, status e coordenadas, e indica quando ainda não há posição.
    @Test
    public void logIndicaQueNaoHaPosicaoAntesDaPrimeira() {
        Transporte transporte = this.transporteDaEncomenda3();
        CentralDeControle central = new CentralDeControle();
        transporte.adicionarInteressadoEmStatus(central);
        transporte.adicionarInteressadoEmPosicao(central);

        assertTrue(transporte.iniciarTransito());
        assertTrue(transporte.atualizarPosicao(-1.45, -48.5));

        List<String> log = central.getLog();
        assertEquals(2, log.size());
        assertEquals("STATUS | encomenda 3 | EM_TRANSITO | sem posicao", log.get(0));
        assertEquals("POSICAO | encomenda 3 | EM_TRANSITO | posicao -1.45, -48.5", log.get(1));
    }

    // 8.7, "Interessado removido", e cenário 8 (troca de assinatura, 6.3): sem recriar o transporte, o cliente removido
    // não recebe mais nada, o novo passa a receber, e os outros interessados seguem recebendo.
    @Test
    public void clienteRemovidoNaoRecebeMaisEONovoPassaAReceber() {
        Transporte transporte = this.transporteDoExemplo();
        CentralDeControle central = new CentralDeControle();
        Cliente antigo = new Cliente();
        Cliente novo = new Cliente();
        AuditoriaAmbiental auditoria = new AuditoriaAmbiental();
        transporte.adicionarInteressadoEmStatus(central);
        transporte.adicionarInteressadoEmStatus(antigo);
        transporte.adicionarInteressadoEmStatus(auditoria);
        assertTrue(transporte.iniciarTransito());

        transporte.removerInteressadoEmStatus(antigo);
        transporte.adicionarInteressadoEmStatus(novo);
        assertTrue(transporte.entregar());

        assertEquals(1, antigo.getMensagens().size());
        assertEquals("Encomenda 1: status EM_TRANSITO", antigo.getMensagens().get(0));
        assertEquals(1, novo.getMensagens().size());
        assertEquals("Encomenda 1: status ENTREGUE", novo.getMensagens().get(0));
        assertEquals(2, central.getLog().size());
        assertEquals(31.00, auditoria.getCo2Auditado(), TOLERANCIA);
    }

    // 8.7, "Cópias": mexer nas listas devolvidas não muda o que a central e o cliente guardaram.
    @Test
    public void alterarAsListasDevolvidasNaoMudaOQueOsInteressadosGuardaram() {
        Transporte transporte = this.transporteDoExemplo();
        CentralDeControle central = new CentralDeControle();
        Cliente cliente = new Cliente();
        transporte.adicionarInteressadoEmStatus(central);
        transporte.adicionarInteressadoEmStatus(cliente);
        assertTrue(transporte.iniciarTransito());

        central.getLog().clear();
        cliente.getMensagens().add("mensagem de fora");
        assertTrue(transporte.entregar());

        assertEquals(2, central.getLog().size());
        assertEquals("STATUS | encomenda 1 | EM_TRANSITO | sem posicao", central.getLog().get(0));
        assertEquals(2, cliente.getMensagens().size());
        assertEquals("Encomenda 1: status ENTREGUE", cliente.getMensagens().get(1));
    }

    // 8.7, "Aviso imutável" (2.1.4): depois do aviso de ENTREGUE, simular outros perfis e tentar trocar o perfil não
    // mudam o valor que a auditoria já somou. A entrega foi com RAPIDO (35,65), e as simulações dariam 31,00 e 21,70.
    @Test
    public void simulacaoDepoisDaEntregaNaoMudaOQueAAuditoriaSomou() {
        Transporte transporte = this.transporteDoExemplo();
        AuditoriaAmbiental auditoria = new AuditoriaAmbiental();
        transporte.adicionarInteressadoEmStatus(auditoria);
        assertTrue(transporte.trocarPerfil(new Rapido()));
        assertTrue(transporte.iniciarTransito());
        assertTrue(transporte.entregar());
        assertEquals(35.65, auditoria.getCo2Auditado(), TOLERANCIA);

        assertEquals(31.00, transporte.simular(new Economico()).getCo2(), TOLERANCIA);
        assertEquals(21.70, transporte.simular(new Ecologico()).getCo2(), TOLERANCIA);
        assertFalse(transporte.trocarPerfil(new Ecologico()));

        assertEquals(35.65, auditoria.getCo2Auditado(), TOLERANCIA);
        assertEquals(35.65, transporte.calcularAtual().getCo2(), TOLERANCIA);
    }
}
