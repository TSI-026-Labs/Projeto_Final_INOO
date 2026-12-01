package br.edu.ifsp.logitech.testes;

import br.edu.ifsp.logitech.controller.LinhaInterpretada;
import br.edu.ifsp.logitech.model.calculo.Aereo;
import br.edu.ifsp.logitech.model.calculo.Rapido;
import br.edu.ifsp.logitech.model.lote.Rejeicao;
import br.edu.ifsp.logitech.model.transporte.Encomenda;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

public class LinhaInterpretadaTest {

    @Test
    public void linhaEmBrancoNaoTemEncomendaNemRejeicao() {
        LinhaInterpretada linha = new LinhaInterpretada();

        assertTrue(linha.ehEmBranco());
        assertFalse(linha.ehValida());
        assertNull(linha.getEncomenda());
        assertNull(linha.getRejeicao());
    }

    @Test
    public void linhaValidaLevaAEncomenda() {
        Encomenda encomenda = new Encomenda(2, new Aereo(), 500, 1000, "Sao Paulo", "Manaus", new Rapido());

        LinhaInterpretada linha = new LinhaInterpretada(encomenda);

        assertTrue(linha.ehValida());
        assertFalse(linha.ehEmBranco());
        assertSame(encomenda, linha.getEncomenda());
        assertNull(linha.getRejeicao());
    }

    @Test
    public void linhaRejeitadaLevaARejeicao() {
        Rejeicao rejeicao = new Rejeicao("2", "peso invalido");

        LinhaInterpretada linha = new LinhaInterpretada(rejeicao);

        assertFalse(linha.ehValida());
        assertFalse(linha.ehEmBranco());
        assertSame(rejeicao, linha.getRejeicao());
        assertNull(linha.getEncomenda());
    }

    // Uma variável valendo null passa pelo compilador; o construtor a recusa logo na entrada (3.7, decisão 5).
    @Test
    public void encomendaNulaLancaExcecao() {
        Encomenda nenhuma = null;

        try {
            new LinhaInterpretada(nenhuma);
            fail("new LinhaInterpretada(null) deveria lançar NullPointerException");
        } catch (NullPointerException e) {
            // Esperado: o fail acima só roda se a exceção não vier.
        }
    }

    @Test
    public void rejeicaoNulaLancaExcecao() {
        Rejeicao nenhuma = null;

        try {
            new LinhaInterpretada(nenhuma);
            fail("new LinhaInterpretada(null) deveria lançar NullPointerException");
        } catch (NullPointerException e) {
            // Esperado: o fail acima só roda se a exceção não vier.
        }
    }
}
