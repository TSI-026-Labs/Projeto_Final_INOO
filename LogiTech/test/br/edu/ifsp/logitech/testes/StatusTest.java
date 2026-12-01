package br.edu.ifsp.logitech.testes;

import br.edu.ifsp.logitech.model.status.Aguardando;
import br.edu.ifsp.logitech.model.status.EmTransito;
import br.edu.ifsp.logitech.model.status.Entregue;
import br.edu.ifsp.logitech.model.status.Status;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class StatusTest {

    @Test
    public void cadaStatusTemONomeDaRegra() {
        Status aguardando = new Aguardando();
        Status emTransito = new EmTransito();
        Status entregue = new Entregue();

        assertEquals("AGUARDANDO", aguardando.getNome());
        assertEquals("EM_TRANSITO", emTransito.getNome());
        assertEquals("ENTREGUE", entregue.getNome());
    }

    @Test
    public void aguardandoAceitaIniciarTransito() {
        Status aguardando = new Aguardando();

        Status proximo = aguardando.iniciarTransito();

        assertNotSame(aguardando, proximo);
        assertEquals("EM_TRANSITO", proximo.getNome());
    }

    @Test
    public void emTransitoAceitaEntregar() {
        Status emTransito = new EmTransito();

        Status proximo = emTransito.entregar();

        assertNotSame(emTransito, proximo);
        assertEquals("ENTREGUE", proximo.getNome());
    }

    @Test
    public void sequenciaCompletaDaRegra() {
        Status status = new Aguardando();

        status = status.iniciarTransito();
        status = status.entregar();

        assertEquals("ENTREGUE", status.getNome());
    }

    @Test
    public void aguardandoRejeitaEntregarPorquePulaUmaEtapa() {
        Status aguardando = new Aguardando();

        Status resposta = aguardando.entregar();

        assertSame(aguardando, resposta);
        assertEquals("AGUARDANDO", resposta.getNome());
    }

    @Test
    public void emTransitoRejeitaIniciarTransitoPorqueRepeteOStatus() {
        Status emTransito = new EmTransito();

        Status resposta = emTransito.iniciarTransito();

        assertSame(emTransito, resposta);
        assertEquals("EM_TRANSITO", resposta.getNome());
    }

    @Test
    public void entregueRejeitaIniciarTransitoEEntregar() {
        Status entregue = new Entregue();

        assertSame(entregue, entregue.iniciarTransito());
        assertSame(entregue, entregue.entregar());
        assertEquals("ENTREGUE", entregue.getNome());
    }

    @Test
    public void trocaDePerfilSoAteAEntrega() {
        Status aguardando = new Aguardando();
        Status emTransito = new EmTransito();
        Status entregue = new Entregue();

        assertTrue(aguardando.permiteTrocaDePerfil());
        assertTrue(emTransito.permiteTrocaDePerfil());
        assertFalse(entregue.permiteTrocaDePerfil());
    }

    @Test
    public void soAEntregaContaParaAuditoria() {
        Status aguardando = new Aguardando();
        Status emTransito = new EmTransito();
        Status entregue = new Entregue();

        assertFalse(aguardando.contaParaAuditoria());
        assertFalse(emTransito.contaParaAuditoria());
        assertTrue(entregue.contaParaAuditoria());
    }
}
