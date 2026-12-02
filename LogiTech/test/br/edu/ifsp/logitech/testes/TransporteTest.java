package br.edu.ifsp.logitech.testes;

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

// Casos da 8.5 (status e posição) e da 8.6 (troca de perfil e simulação). O caso da 8.6 "nenhum aviso a ninguém" e
// os da 8.7 entram com os interessados (T32 e T40).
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
        Status antes = transporte.getStatus();

        assertFalse(transporte.entregar());
        assertSame(antes, transporte.getStatus());
        assertEquals("AGUARDANDO", transporte.getStatus().getNome());
    }

    @Test
    public void iniciarTransitoEmTransitoERejeitadoENadaMuda() {
        Transporte transporte = this.novoTransporte();
        transporte.iniciarTransito();
        Status antes = transporte.getStatus();

        assertFalse(transporte.iniciarTransito());
        assertSame(antes, transporte.getStatus());
        assertEquals("EM_TRANSITO", transporte.getStatus().getNome());
    }

    @Test
    public void emEntregueAsDuasTransicoesSaoRejeitadas() {
        Transporte transporte = this.transporteEntregue();
        Status antes = transporte.getStatus();

        assertFalse(transporte.iniciarTransito());
        assertFalse(transporte.entregar());
        assertSame(antes, transporte.getStatus());
        assertEquals("ENTREGUE", transporte.getStatus().getNome());
    }

    // ---------- 8.5 Posição ----------

    @Test
    public void primeiraPosicaoEAceita() {
        Transporte transporte = this.novoTransporte();

        assertTrue(transporte.atualizarPosicao(-23.5, -46.6));
        assertTrue(transporte.temPosicao());
        assertEquals(-23.5, transporte.getPosicao().getLatitude(), 1e-9);
        assertEquals(-46.6, transporte.getPosicao().getLongitude(), 1e-9);
    }

    @Test
    public void limitesInclusivosSaoAceitos() {
        Transporte transporte = this.novoTransporte();

        assertTrue(transporte.atualizarPosicao(90, 180));
        assertTrue(transporte.atualizarPosicao(-90, -180));
        assertEquals(-90, transporte.getPosicao().getLatitude(), 1e-9);
        assertEquals(-180, transporte.getPosicao().getLongitude(), 1e-9);
    }

    @Test
    public void latitudeForaDoIntervaloERejeitadaSemPosicaoAnterior() {
        Transporte transporte = this.novoTransporte();

        assertFalse(transporte.atualizarPosicao(90.0001, 0));
        assertFalse(transporte.temPosicao());
    }

    @Test
    public void parInteiroERejeitadoEAPosicaoAnteriorContinua() {
        Transporte transporte = this.novoTransporte();
        transporte.atualizarPosicao(-23.5, -46.6);
        Posicao anterior = transporte.getPosicao();

        assertFalse(transporte.atualizarPosicao(0, 180.5));
        assertSame(anterior, transporte.getPosicao());
        assertEquals(-23.5, transporte.getPosicao().getLatitude(), 1e-9);
    }

    @Test
    public void nanOuInfinitySaoRejeitadosEAPosicaoAnteriorContinua() {
        Transporte transporte = this.novoTransporte();
        transporte.atualizarPosicao(-23.5, -46.6);
        Posicao anterior = transporte.getPosicao();

        assertFalse(transporte.atualizarPosicao(Double.NaN, 0));
        assertFalse(transporte.atualizarPosicao(0, Double.NaN));
        assertFalse(transporte.atualizarPosicao(Double.POSITIVE_INFINITY, 0));
        assertFalse(transporte.atualizarPosicao(0, Double.NEGATIVE_INFINITY));
        assertSame(anterior, transporte.getPosicao());
    }

    @Test
    public void mesmaPosicaoEAceitaSemTrocarOObjeto() {
        Transporte transporte = this.novoTransporte();
        transporte.atualizarPosicao(-23.5, -46.6);
        Posicao anterior = transporte.getPosicao();

        assertTrue(transporte.atualizarPosicao(-23.5, -46.6));
        assertSame(anterior, transporte.getPosicao());
    }

    @Test
    public void posicaoNovaSubstituiAAnterior() {
        Transporte transporte = this.novoTransporte();
        transporte.atualizarPosicao(-23.5, -46.6);

        assertTrue(transporte.atualizarPosicao(-8.0, -34.9));
        assertEquals(-8.0, transporte.getPosicao().getLatitude(), 1e-9);
        assertEquals(-34.9, transporte.getPosicao().getLongitude(), 1e-9);
    }

    @Test
    public void posicaoPodeMudarEmEntregue() {
        Transporte transporte = this.transporteEntregue();

        assertTrue(transporte.atualizarPosicao(-8.0, -34.9));
        assertTrue(transporte.temPosicao());
        assertEquals("ENTREGUE", transporte.getStatus().getNome());
    }

    // ---------- 8.6 Troca de perfil (sem calcularAtual) ----------

    @Test
    public void perfilVigenteComecaIgualAoPedido() {
        Perfil pedido = new Economico();
        Transporte transporte = new Transporte(this.novaEncomenda(pedido));

        assertSame(pedido, transporte.getPerfilVigente());
    }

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

        transporte.trocarPerfil(new Rapido());
        transporte.trocarPerfil(ecologico);

        assertSame(ecologico, transporte.getPerfilVigente());
    }

    @Test
    public void trocaParaOProprioPerfilVigenteEAceita() {
        Perfil pedido = new Economico();
        Transporte transporte = new Transporte(this.novaEncomenda(pedido));

        assertTrue(transporte.trocarPerfil(pedido));
        assertSame(pedido, transporte.getPerfilVigente());
    }

    @Test
    public void trocaEmEntregueERejeitadaEOPerfilNaoMuda() {
        Transporte transporte = this.transporteEntregue();
        Perfil antes = transporte.getPerfilVigente();

        assertFalse(transporte.trocarPerfil(new Rapido()));
        assertSame(antes, transporte.getPerfilVigente());
    }

    @Test
    public void trocaParaNullERejeitadaEOPerfilNaoMuda() {
        Transporte transporte = this.novoTransporte();
        Perfil antes = transporte.getPerfilVigente();

        assertFalse(transporte.trocarPerfil(null));
        assertSame(antes, transporte.getPerfilVigente());
    }

    @Test
    public void trocarOPerfilDeUmTransporteNaoMudaOutroDaMesmaEncomenda() {
        Perfil pedido = new Economico();
        Encomenda encomenda = this.novaEncomenda(pedido);
        Transporte primeiro = new Transporte(encomenda);
        Transporte segundo = new Transporte(encomenda);

        primeiro.trocarPerfil(new Rapido());

        assertSame(pedido, segundo.getPerfilVigente());
        this.confereValores(1445.00, 23.33, 31.00, segundo.calcularAtual());
        this.confereValores(2380.00, 14.93, 35.65, primeiro.calcularAtual());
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
        transporte.iniciarTransito();

        assertTrue(transporte.trocarPerfil(new Ecologico()));
        this.confereValores(1870.00, 20.53, 21.70, transporte.calcularAtual());
    }

    @Test
    public void trocaRejeitadaEmEntregueNaoMudaOsValoresAtuais() {
        Transporte transporte = this.transporteEntregue();

        assertFalse(transporte.trocarPerfil(new Rapido()));
        this.confereValores(1445.00, 23.33, 31.00, transporte.calcularAtual());
    }

    @Test
    public void simularNaoMudaOPerfilVigenteNemOsValoresAtuais() {
        Transporte transporte = this.novoTransporte();
        Perfil antes = transporte.getPerfilVigente();

        this.confereValores(2380.00, 14.93, 35.65, transporte.simular(new Rapido()));
        assertSame(antes, transporte.getPerfilVigente());
        this.confereValores(1445.00, 23.33, 31.00, transporte.calcularAtual());
    }

    @Test
    public void simularEPermitidoEmEntregue() {
        Transporte transporte = this.transporteEntregue();

        this.confereValores(1870.00, 20.53, 21.70, transporte.simular(new Ecologico()));
        assertEquals("ENTREGUE", transporte.getStatus().getNome());
    }

    // Exemplo percorrido da 6.2, passo a passo, no mesmo transporte.
    @Test
    public void exemploPercorridoDaSecao62() {
        Transporte transporte = this.novoTransporte();
        this.confereValores(1445.00, 23.33, 31.00, transporte.calcularAtual());

        assertTrue(transporte.trocarPerfil(new Rapido()));
        this.confereValores(2380.00, 14.93, 35.65, transporte.calcularAtual());

        assertTrue(transporte.iniciarTransito());
        this.confereValores(2380.00, 14.93, 35.65, transporte.calcularAtual());

        assertTrue(transporte.trocarPerfil(new Ecologico()));
        this.confereValores(1870.00, 20.53, 21.70, transporte.calcularAtual());

        this.confereValores(2380.00, 14.93, 35.65, transporte.simular(new Rapido()));
        this.confereValores(1870.00, 20.53, 21.70, transporte.calcularAtual());

        assertTrue(transporte.entregar());
        this.confereValores(1870.00, 20.53, 21.70, transporte.calcularAtual());

        assertFalse(transporte.trocarPerfil(new Rapido()));
        this.confereValores(1870.00, 20.53, 21.70, transporte.calcularAtual());

        this.confereValores(1445.00, 23.33, 31.00, transporte.simular(new Economico()));
        this.confereValores(1870.00, 20.53, 21.70, transporte.calcularAtual());
        assertEquals("ENTREGUE", transporte.getStatus().getNome());
    }
}
