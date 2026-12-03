package br.edu.ifsp.logitech.testes;

import br.edu.ifsp.logitech.model.aviso.AuditoriaAmbiental;
import br.edu.ifsp.logitech.model.aviso.CentralDeControle;
import br.edu.ifsp.logitech.model.aviso.Cliente;
import br.edu.ifsp.logitech.model.aviso.interfaces.InteressadoEmPosicao;
import br.edu.ifsp.logitech.model.aviso.interfaces.InteressadoEmStatus;
import br.edu.ifsp.logitech.model.calculo.Ecologico;
import br.edu.ifsp.logitech.model.calculo.Economico;
import br.edu.ifsp.logitech.model.calculo.Rapido;
import br.edu.ifsp.logitech.model.calculo.ResultadoCalculo;
import br.edu.ifsp.logitech.model.calculo.Rodoviario;
import br.edu.ifsp.logitech.model.calculo.interfaces.Perfil;
import br.edu.ifsp.logitech.model.status.Status;
import br.edu.ifsp.logitech.model.transporte.Encomenda;
import br.edu.ifsp.logitech.model.transporte.Posicao;
import br.edu.ifsp.logitech.model.transporte.Transporte;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

// Casos da 8.5 (status e posição) e o perfil vigente inicial (T31); troca de perfil, cálculo atual e simulação (T28);
// interessados e avisos do Transporte (T32); tabela da 8.6 com os valores da 8.2 e o exemplo percorrido da 6.2 (T39).
// A sequência da 8.7 fica no AvisosTest (T40).
public class TransporteTest {
    private static final double TOLERANCIA = 1e-9;

    // Encomenda de exemplo da 8.6: rodoviário, 500 kg, 1000 km, pedida em ECONOMICO.
    private Encomenda novaEncomenda(Perfil perfilPedido) {
        return new Encomenda(1, new Rodoviario(), 500, 1000, "Sao Paulo", "Recife", perfilPedido);
    }

    private Transporte novoTransporte() {
        return new Transporte(this.novaEncomenda(new Economico()));
    }

    private Transporte transporteEntregue() {
        Transporte transporte = this.novoTransporte();
        assertTrue(transporte.iniciarTransito());
        assertTrue(transporte.entregar());
        return transporte;
    }

    // 8.5: em toda rejeição, nenhum interessado recebe aviso. A central assina as duas listas e registra tudo o que
    // chega, então um log vazio quer dizer que ninguém foi avisado.
    private CentralDeControle assinarCentral(Transporte transporte) {
        CentralDeControle central = new CentralDeControle();
        transporte.adicionarInteressadoEmStatus(central);
        transporte.adicionarInteressadoEmPosicao(central);
        return central;
    }

    // ---------- 8.5 Status ----------

    @Test
    public void transporteNovoComecaAguardandoESemPosicao() {
        Transporte transporte = this.novoTransporte();

        assertEquals("AGUARDANDO", transporte.getStatus().getNome());
        assertFalse(transporte.temPosicao());
        assertNull(transporte.getPosicao());
    }

    @Test
    public void iniciarTransitoEmAguardandoEAceito() {
        Transporte transporte = this.novoTransporte();

        assertTrue(transporte.iniciarTransito());
        assertEquals("EM_TRANSITO", transporte.getStatus().getNome());
    }

    @Test
    public void entregarEmTransitoEAceito() {
        Transporte transporte = this.novoTransporte();
        transporte.iniciarTransito();

        assertTrue(transporte.entregar());
        assertEquals("ENTREGUE", transporte.getStatus().getNome());
    }

    @Test
    public void entregarEmAguardandoERejeitadoENadaMuda() {
        Transporte transporte = this.novoTransporte();
        CentralDeControle central = this.assinarCentral(transporte);
        Status antes = transporte.getStatus();

        assertFalse(transporte.entregar());
        assertSame(antes, transporte.getStatus());
        assertEquals("AGUARDANDO", transporte.getStatus().getNome());
        assertTrue(central.getLog().isEmpty());
    }

    @Test
    public void iniciarTransitoEmTransitoERejeitadoENadaMuda() {
        Transporte transporte = this.novoTransporte();
        transporte.iniciarTransito();
        CentralDeControle central = this.assinarCentral(transporte);
        Status antes = transporte.getStatus();

        assertFalse(transporte.iniciarTransito());
        assertSame(antes, transporte.getStatus());
        assertEquals("EM_TRANSITO", transporte.getStatus().getNome());
        assertTrue(central.getLog().isEmpty());
    }

    @Test
    public void emEntregueAsDuasTransicoesSaoRejeitadas() {
        Transporte transporte = this.transporteEntregue();
        CentralDeControle central = this.assinarCentral(transporte);
        Status antes = transporte.getStatus();

        assertFalse(transporte.iniciarTransito());
        assertFalse(transporte.entregar());
        assertSame(antes, transporte.getStatus());
        assertEquals("ENTREGUE", transporte.getStatus().getNome());
        assertTrue(central.getLog().isEmpty());
    }

    // ---------- 8.5 Posição ----------

    @Test
    public void primeiraPosicaoEAceita() {
        Transporte transporte = this.novoTransporte();

        assertTrue(transporte.atualizarPosicao(-23.5, -46.6));
        assertTrue(transporte.temPosicao());
        assertEquals(-23.5, transporte.getPosicao().getLatitude(), TOLERANCIA);
        assertEquals(-46.6, transporte.getPosicao().getLongitude(), TOLERANCIA);
    }

    @Test
    public void limitesInclusivosSaoAceitos() {
        Transporte transporte = this.novoTransporte();

        assertTrue(transporte.atualizarPosicao(90, 180));
        assertTrue(transporte.atualizarPosicao(-90, -180));
        assertEquals(-90, transporte.getPosicao().getLatitude(), TOLERANCIA);
        assertEquals(-180, transporte.getPosicao().getLongitude(), TOLERANCIA);
    }

    @Test
    public void latitudeForaDoIntervaloERejeitadaSemPosicaoAnterior() {
        Transporte transporte = this.novoTransporte();
        CentralDeControle central = this.assinarCentral(transporte);

        assertFalse(transporte.atualizarPosicao(90.0001, 0));
        assertFalse(transporte.temPosicao());
        assertTrue(central.getLog().isEmpty());
    }

    @Test
    public void parInteiroERejeitadoEAPosicaoAnteriorContinua() {
        Transporte transporte = this.novoTransporte();
        transporte.atualizarPosicao(-23.5, -46.6);
        CentralDeControle central = this.assinarCentral(transporte);
        Posicao anterior = transporte.getPosicao();

        assertFalse(transporte.atualizarPosicao(0, 180.5));
        assertSame(anterior, transporte.getPosicao());
        assertEquals(-23.5, transporte.getPosicao().getLatitude(), TOLERANCIA);
        assertTrue(central.getLog().isEmpty());
    }

    @Test
    public void nanOuInfinitySaoRejeitadosEAPosicaoAnteriorContinua() {
        Transporte transporte = this.novoTransporte();
        transporte.atualizarPosicao(-23.5, -46.6);
        CentralDeControle central = this.assinarCentral(transporte);
        Posicao anterior = transporte.getPosicao();

        assertFalse(transporte.atualizarPosicao(Double.NaN, 0));
        assertFalse(transporte.atualizarPosicao(0, Double.NaN));
        assertFalse(transporte.atualizarPosicao(Double.POSITIVE_INFINITY, 0));
        assertFalse(transporte.atualizarPosicao(0, Double.NEGATIVE_INFINITY));
        assertSame(anterior, transporte.getPosicao());
        assertTrue(central.getLog().isEmpty());
    }

    @Test
    public void mesmaPosicaoEAceitaSemTrocarOObjetoESemAviso() {
        Transporte transporte = this.novoTransporte();
        transporte.atualizarPosicao(-23.5, -46.6);
        CentralDeControle central = this.assinarCentral(transporte);
        Posicao anterior = transporte.getPosicao();

        assertTrue(transporte.atualizarPosicao(-23.5, -46.6));
        assertSame(anterior, transporte.getPosicao());
        assertTrue(central.getLog().isEmpty());
    }

    @Test
    public void posicaoNovaSubstituiAAnterior() {
        Transporte transporte = this.novoTransporte();
        transporte.atualizarPosicao(-23.5, -46.6);

        assertTrue(transporte.atualizarPosicao(-8.0, -34.9));
        assertEquals(-8.0, transporte.getPosicao().getLatitude(), TOLERANCIA);
        assertEquals(-34.9, transporte.getPosicao().getLongitude(), TOLERANCIA);
    }

    @Test
    public void posicaoPodeMudarEmEntregueEAvisaACentral() {
        Transporte transporte = this.transporteEntregue();
        CentralDeControle central = this.assinarCentral(transporte);

        assertTrue(transporte.atualizarPosicao(-8.0, -34.9));
        assertTrue(transporte.temPosicao());
        assertEquals("ENTREGUE", transporte.getStatus().getNome());
        assertEquals(1, central.getLog().size());
        assertEquals("POSICAO | encomenda 1 | ENTREGUE | posicao -8.0, -34.9", central.getLog().get(0));
    }

    // ---------- Perfil vigente ----------

    @Test
    public void perfilVigenteComecaIgualAoPedido() {
        Perfil pedido = new Economico();
        Transporte transporte = new Transporte(this.novaEncomenda(pedido));

        assertSame(pedido, transporte.getPerfilVigente());
    }

    // ---------- Troca de perfil (T28) ----------

    @Test
    public void trocaEmAguardandoEAceitaEMantemOStatus() {
        Transporte transporte = this.novoTransporte();
        Perfil rapido = new Rapido();

        assertTrue(transporte.trocarPerfil(rapido));
        assertSame(rapido, transporte.getPerfilVigente());
        assertEquals("AGUARDANDO", transporte.getStatus().getNome());
    }

    @Test
    public void trocaEmTransitoEAceita() {
        Transporte transporte = this.novoTransporte();
        transporte.iniciarTransito();
        Perfil ecologico = new Ecologico();

        assertTrue(transporte.trocarPerfil(ecologico));
        assertSame(ecologico, transporte.getPerfilVigente());
        assertEquals("EM_TRANSITO", transporte.getStatus().getNome());
    }

    @Test
    public void duasTrocasSeguidasValeAUltima() {
        Transporte transporte = this.novoTransporte();
        Perfil ecologico = new Ecologico();

        assertTrue(transporte.trocarPerfil(new Rapido()));
        assertTrue(transporte.trocarPerfil(ecologico));

        assertSame(ecologico, transporte.getPerfilVigente());
    }

    @Test
    public void trocaParaOProprioPerfilVigenteEAceitaSemMudarValoresNemAvisar() {
        Perfil pedido = new Economico();
        Transporte transporte = new Transporte(this.novaEncomenda(pedido));
        CentralDeControle central = this.assinarCentral(transporte);

        assertTrue(transporte.trocarPerfil(pedido));
        assertSame(pedido, transporte.getPerfilVigente());
        this.confereValores(1445.00, 23.33, 31.00, transporte.calcularAtual());
        assertTrue(central.getLog().isEmpty());
    }

    @Test
    public void trocaEmEntregueERejeitadaEOPerfilNaoMuda() {
        Transporte transporte = this.transporteEntregue();
        CentralDeControle central = this.assinarCentral(transporte);
        Perfil antes = transporte.getPerfilVigente();

        assertFalse(transporte.trocarPerfil(new Rapido()));
        assertSame(antes, transporte.getPerfilVigente());
        assertTrue(central.getLog().isEmpty());
    }

    @Test
    public void trocaParaNullERejeitadaEOPerfilNaoMuda() {
        Transporte transporte = this.novoTransporte();
        CentralDeControle central = this.assinarCentral(transporte);
        Perfil antes = transporte.getPerfilVigente();

        assertFalse(transporte.trocarPerfil(null));
        assertSame(antes, transporte.getPerfilVigente());
        assertTrue(central.getLog().isEmpty());
    }

    // ---------- Cálculo atual e simulação (T28): os dois só repassam o pedido à encomenda ----------

    private void confereMesmoResultado(ResultadoCalculo esperado, ResultadoCalculo obtido) {
        assertEquals(esperado.getFrete(), obtido.getFrete(), TOLERANCIA);
        assertEquals(esperado.getTempo(), obtido.getTempo(), TOLERANCIA);
        assertEquals(esperado.getCo2(), obtido.getCo2(), TOLERANCIA);
    }

    @Test
    public void calcularAtualUsaOPerfilVigenteDepoisDaTroca() {
        Encomenda encomenda = this.novaEncomenda(new Economico());
        Transporte transporte = new Transporte(encomenda);
        Perfil rapido = new Rapido();

        assertTrue(transporte.trocarPerfil(rapido));

        this.confereMesmoResultado(encomenda.calcular(rapido), transporte.calcularAtual());
    }

    @Test
    public void simularUsaOPerfilInformadoSemTrocarOVigente() {
        Perfil pedido = new Economico();
        Encomenda encomenda = this.novaEncomenda(pedido);
        Transporte transporte = new Transporte(encomenda);
        Perfil ecologico = new Ecologico();

        this.confereMesmoResultado(encomenda.calcular(ecologico), transporte.simular(ecologico));
        assertSame(pedido, transporte.getPerfilVigente());
    }

    // 7.5, decisão 2: a simulação devolve um ResultadoCalculo e não tem como responder false, por isso lança a exceção.
    @Test
    public void simularComNullLancaNullPointerExceptionSemTrocarOVigente() {
        Perfil pedido = new Economico();
        Transporte transporte = new Transporte(this.novaEncomenda(pedido));
        Perfil nenhum = null;

        try {
            transporte.simular(nenhum);
            fail("simular(null) deveria lançar NullPointerException");
        } catch (NullPointerException e) {
            // Esperado: o fail acima só roda se a exceção não vier.
        }
        assertSame(pedido, transporte.getPerfilVigente());
    }

    // ---------- 8.6 Troca de perfil e simulação, com os valores da 8.2 (T39) ----------

    private void confereValores(double frete, double tempo, double co2, ResultadoCalculo resultado) {
        assertEquals(frete, resultado.getFrete(), TOLERANCIA);
        assertEquals(tempo, resultado.getTempo(), TOLERANCIA);
        assertEquals(co2, resultado.getCo2(), TOLERANCIA);
    }

    @Test
    public void calcularAtualComecaComOPerfilPedido() {
        Transporte transporte = this.novoTransporte();

        this.confereValores(1445.00, 23.33, 31.00, transporte.calcularAtual());
    }

    @Test
    public void trocaParaRapidoEmAguardandoMudaOsValoresAtuais() {
        Transporte transporte = this.novoTransporte();

        assertTrue(transporte.trocarPerfil(new Rapido()));
        this.confereValores(2380.00, 14.93, 35.65, transporte.calcularAtual());
    }

    @Test
    public void trocaParaEcologicoEmTransitoMudaOsValoresAtuais() {
        Transporte transporte = this.novoTransporte();
        assertTrue(transporte.iniciarTransito());

        assertTrue(transporte.trocarPerfil(new Ecologico()));
        this.confereValores(1870.00, 20.53, 21.70, transporte.calcularAtual());
    }

    // O vigente antes da entrega é ECOLOGICO, e não o pedido: o teste distingue "não muda" de "volta ao pedido".
    @Test
    public void trocaRejeitadaEmEntregueNaoMudaOsValoresAtuais() {
        Transporte transporte = this.novoTransporte();
        assertTrue(transporte.trocarPerfil(new Ecologico()));
        assertTrue(transporte.iniciarTransito());
        assertTrue(transporte.entregar());

        assertFalse(transporte.trocarPerfil(new Rapido()));
        this.confereValores(1870.00, 20.53, 21.70, transporte.calcularAtual());
    }

    @Test
    public void simularRapidoDevolveOsValoresDeleENaoMudaOsAtuais() {
        Transporte transporte = this.novoTransporte();

        this.confereValores(2380.00, 14.93, 35.65, transporte.simular(new Rapido()));
        this.confereValores(1445.00, 23.33, 31.00, transporte.calcularAtual());
    }

    @Test
    public void simularEPermitidoEmEntregue() {
        Transporte transporte = this.transporteEntregue();

        this.confereValores(1870.00, 20.53, 21.70, transporte.simular(new Ecologico()));
        this.confereValores(1445.00, 23.33, 31.00, transporte.calcularAtual());
        assertEquals("ENTREGUE", transporte.getStatus().getNome());
    }

    // 8.6: o perfil não é status nem posição, então nem a simulação nem a troca avisam alguém.
    @Test
    public void simularNaoAvisaNinguem() {
        Transporte transporte = this.novoTransporte();
        CentralDeControle central = this.assinarCentral(transporte);

        transporte.simular(new Rapido());
        transporte.simular(new Ecologico());

        assertTrue(central.getLog().isEmpty());
    }

    // 8.6: o perfil vigente é atributo de instância do Transporte, e não static.
    @Test
    public void trocarOPerfilDeUmTransporteNaoMudaOutroDaMesmaEncomenda() {
        Perfil pedido = new Economico();
        Encomenda encomenda = this.novaEncomenda(pedido);
        Transporte primeiro = new Transporte(encomenda);
        Transporte segundo = new Transporte(encomenda);

        assertTrue(primeiro.trocarPerfil(new Rapido()));

        assertSame(pedido, segundo.getPerfilVigente());
        this.confereValores(1445.00, 23.33, 31.00, segundo.calcularAtual());
        this.confereValores(2380.00, 14.93, 35.65, primeiro.calcularAtual());
    }

    // Exemplo percorrido da 6.2, linha a linha, no mesmo transporte. Só as linhas 3 e 6 (status) avisam; as linhas 2,
    // 4, 5, 7 e 8 (perfil) não avisam ninguém, e na linha 6 a auditoria soma o CO₂ do ECOLOGICO vigente (21,70).
    @Test
    public void exemploPercorridoDaSecao62() {
        Transporte transporte = this.novoTransporte();
        CentralDeControle central = this.assinarCentral(transporte);
        AuditoriaAmbiental auditoria = new AuditoriaAmbiental();
        transporte.adicionarInteressadoEmStatus(auditoria);
        this.confereValores(1445.00, 23.33, 31.00, transporte.calcularAtual());

        assertTrue(transporte.trocarPerfil(new Rapido()));
        this.confereValores(2380.00, 14.93, 35.65, transporte.calcularAtual());
        assertEquals(0, central.getLog().size());

        assertTrue(transporte.iniciarTransito());
        this.confereValores(2380.00, 14.93, 35.65, transporte.calcularAtual());
        assertEquals(1, central.getLog().size());

        assertTrue(transporte.trocarPerfil(new Ecologico()));
        this.confereValores(1870.00, 20.53, 21.70, transporte.calcularAtual());

        this.confereValores(2380.00, 14.93, 35.65, transporte.simular(new Rapido()));
        this.confereValores(1870.00, 20.53, 21.70, transporte.calcularAtual());
        assertEquals(1, central.getLog().size());

        assertTrue(transporte.entregar());
        this.confereValores(1870.00, 20.53, 21.70, transporte.calcularAtual());
        assertEquals(2, central.getLog().size());
        assertEquals(21.70, auditoria.getCo2Auditado(), TOLERANCIA);

        assertFalse(transporte.trocarPerfil(new Rapido()));
        this.confereValores(1870.00, 20.53, 21.70, transporte.calcularAtual());

        this.confereValores(1445.00, 23.33, 31.00, transporte.simular(new Economico()));
        this.confereValores(1870.00, 20.53, 21.70, transporte.calcularAtual());
        assertEquals("ENTREGUE", transporte.getStatus().getNome());
        assertEquals(2, central.getLog().size());
        assertEquals(21.70, auditoria.getCo2Auditado(), TOLERANCIA);
    }

    // ---------- Interessados e avisos (T32; a sequência completa da 8.7 fica no AvisosTest, T40) ----------

    @Test
    public void transicaoAceitaAvisaOsInteressadosEmStatusComOStatusNovo() {
        Transporte transporte = this.novoTransporte();
        CentralDeControle central = new CentralDeControle();
        Cliente cliente = new Cliente();
        transporte.adicionarInteressadoEmStatus(central);
        transporte.adicionarInteressadoEmStatus(cliente);

        assertTrue(transporte.iniciarTransito());

        assertEquals(1, central.getLog().size());
        assertEquals("STATUS | encomenda 1 | EM_TRANSITO | sem posicao", central.getLog().get(0));
        assertEquals(1, cliente.getMensagens().size());
        assertEquals("Encomenda 1: status EM_TRANSITO", cliente.getMensagens().get(0));
    }

    // 2.1.4 e RN 8: o aviso leva o CO₂ do perfil vigente. Pedida em ECONOMICO (31,00) e trocada para RAPIDO antes da
    // entrega, a encomenda da 8.6 tem de chegar à auditoria com 35,65 (passo 6 da 8.7), e não com o 31,00 do pedido.
    @Test
    public void entregaAvisaAAuditoriaComOCo2DoPerfilVigente() {
        Transporte transporte = this.novoTransporte();
        AuditoriaAmbiental auditoria = new AuditoriaAmbiental();
        transporte.adicionarInteressadoEmStatus(auditoria);

        assertTrue(transporte.iniciarTransito());
        assertEquals(0, auditoria.getCo2Auditado(), TOLERANCIA);
        assertTrue(transporte.trocarPerfil(new Rapido()));
        assertTrue(transporte.entregar());

        assertEquals(35.65, auditoria.getCo2Auditado(), TOLERANCIA);
    }

    // 6.3, casos de borda: ENTREGUE só é alcançado uma vez, então a auditoria soma no máximo uma vez por transporte.
    @Test
    public void entregaRepetidaNaoSomaDeNovoNaAuditoria() {
        Transporte transporte = this.novoTransporte();
        AuditoriaAmbiental auditoria = new AuditoriaAmbiental();
        transporte.adicionarInteressadoEmStatus(auditoria);
        assertTrue(transporte.iniciarTransito());
        assertTrue(transporte.entregar());

        assertFalse(transporte.entregar());

        assertEquals(31.00, auditoria.getCo2Auditado(), TOLERANCIA);
    }

    @Test
    public void primeiraPosicaoAvisaOsInteressadosEmPosicao() {
        Transporte transporte = this.novoTransporte();
        CentralDeControle central = new CentralDeControle();
        transporte.adicionarInteressadoEmPosicao(central);

        assertTrue(transporte.atualizarPosicao(-23.5, -46.6));

        assertEquals(1, central.getLog().size());
        assertEquals("POSICAO | encomenda 1 | AGUARDANDO | posicao -23.5, -46.6", central.getLog().get(0));
    }

    @Test
    public void posicaoNaoAvisaQuemSoAssinouStatus() {
        Transporte transporte = this.novoTransporte();
        CentralDeControle central = new CentralDeControle();
        Cliente cliente = new Cliente();
        transporte.adicionarInteressadoEmStatus(central);
        transporte.adicionarInteressadoEmStatus(cliente);

        assertTrue(transporte.atualizarPosicao(-23.5, -46.6));

        assertTrue(central.getLog().isEmpty());
        assertTrue(cliente.getMensagens().isEmpty());
    }

    @Test
    public void statusNaoAvisaQuemSoAssinouPosicao() {
        Transporte transporte = this.novoTransporte();
        CentralDeControle central = new CentralDeControle();
        transporte.adicionarInteressadoEmPosicao(central);

        assertTrue(transporte.iniciarTransito());

        assertTrue(central.getLog().isEmpty());
    }

    @Test
    public void trocaDePerfilNaoAvisaNinguem() {
        Transporte transporte = this.novoTransporte();
        CentralDeControle central = new CentralDeControle();
        transporte.adicionarInteressadoEmStatus(central);
        transporte.adicionarInteressadoEmPosicao(central);

        assertTrue(transporte.trocarPerfil(new Rapido()));

        assertTrue(central.getLog().isEmpty());
    }

    // 6.3, decisão 7.
    @Test
    public void interessadoAdicionadoDuasVezesRecebeCadaAvisoUmaVez() {
        Transporte transporte = this.novoTransporte();
        Cliente cliente = new Cliente();
        CentralDeControle central = new CentralDeControle();
        transporte.adicionarInteressadoEmStatus(cliente);
        transporte.adicionarInteressadoEmStatus(cliente);
        transporte.adicionarInteressadoEmPosicao(central);
        transporte.adicionarInteressadoEmPosicao(central);

        assertTrue(transporte.iniciarTransito());
        assertTrue(transporte.atualizarPosicao(-23.5, -46.6));

        assertEquals(1, cliente.getMensagens().size());
        assertEquals(1, central.getLog().size());
    }

    @Test
    public void adicionarNullEIgnoradoEOsAvisosSeguem() {
        Transporte transporte = this.novoTransporte();
        Cliente cliente = new Cliente();
        InteressadoEmStatus nenhumEmStatus = null;
        InteressadoEmPosicao nenhumEmPosicao = null;
        transporte.adicionarInteressadoEmStatus(nenhumEmStatus);
        transporte.adicionarInteressadoEmPosicao(nenhumEmPosicao);
        transporte.adicionarInteressadoEmStatus(cliente);

        assertTrue(transporte.iniciarTransito());
        assertTrue(transporte.atualizarPosicao(-23.5, -46.6));

        assertEquals(1, cliente.getMensagens().size());
    }

    @Test
    public void interessadoRemovidoNaoRecebeMaisNada() {
        Transporte transporte = this.novoTransporte();
        Cliente cliente = new Cliente();
        CentralDeControle central = new CentralDeControle();
        transporte.adicionarInteressadoEmStatus(cliente);
        transporte.adicionarInteressadoEmPosicao(central);
        assertTrue(transporte.iniciarTransito());
        assertTrue(transporte.atualizarPosicao(-23.5, -46.6));

        transporte.removerInteressadoEmStatus(cliente);
        transporte.removerInteressadoEmPosicao(central);
        assertTrue(transporte.entregar());
        assertTrue(transporte.atualizarPosicao(-8.0, -34.9));

        assertEquals(1, cliente.getMensagens().size());
        assertEquals(1, central.getLog().size());
    }

    @Test
    public void removerQuemNaoEstaNaListaNaoMudaNada() {
        Transporte transporte = this.novoTransporte();
        Cliente assinante = new Cliente();
        transporte.adicionarInteressadoEmStatus(assinante);

        transporte.removerInteressadoEmStatus(new Cliente());
        transporte.removerInteressadoEmPosicao(new CentralDeControle());
        assertTrue(transporte.iniciarTransito());

        assertEquals(1, assinante.getMensagens().size());
    }

    // 6.3, decisão 6: o laço percorre uma cópia, então quem se remove recebe o aviso atual, e o seguinte não é pulado.
    @Test
    public void interessadoQueSeRemoveDentroDoAvisoRecebeSoOAtual() {
        Transporte transporte = this.novoTransporte();
        InteressadoQueCancelaAssinatura cancela = new InteressadoQueCancelaAssinatura(transporte);
        Cliente cliente = new Cliente();
        transporte.adicionarInteressadoEmStatus(cancela);
        transporte.adicionarInteressadoEmStatus(cliente);

        assertTrue(transporte.iniciarTransito());
        assertTrue(transporte.entregar());

        assertEquals(1, cancela.getAvisosRecebidos());
        assertEquals(2, cliente.getMensagens().size());
    }
}
