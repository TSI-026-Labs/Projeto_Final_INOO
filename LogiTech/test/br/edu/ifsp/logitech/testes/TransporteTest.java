package br.edu.ifsp.logitech.testes;

import br.edu.ifsp.logitech.model.calculo.Economico;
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

// Casos da 8.5 (status e posição) e o perfil vigente inicial (T31). Os da 8.5 "nenhum interessado recebe aviso" e os
// da 8.7 entram com os interessados (T32 e T40).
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
        assertEquals(-23.5, transporte.getPosicao().getLatitude(), TOLERANCIA);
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
        assertEquals(-8.0, transporte.getPosicao().getLatitude(), TOLERANCIA);
        assertEquals(-34.9, transporte.getPosicao().getLongitude(), TOLERANCIA);
    }

    @Test
    public void posicaoPodeMudarEmEntregue() {
        Transporte transporte = this.transporteEntregue();

        assertTrue(transporte.atualizarPosicao(-8.0, -34.9));
        assertTrue(transporte.temPosicao());
        assertEquals("ENTREGUE", transporte.getStatus().getNome());
    }

    // ---------- Perfil vigente ----------

    @Test
    public void perfilVigenteComecaIgualAoPedido() {
        Perfil pedido = new Economico();
        Transporte transporte = new Transporte(this.novaEncomenda(pedido));

        assertSame(pedido, transporte.getPerfilVigente());
    }
}
