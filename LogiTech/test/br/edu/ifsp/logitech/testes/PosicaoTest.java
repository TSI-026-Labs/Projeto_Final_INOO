package br.edu.ifsp.logitech.testes;

import br.edu.ifsp.logitech.model.transporte.Posicao;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

// Casos de posição da 8.5 que não dependem do Transporte. Os que dependem dele
// (par rejeitado mantém a posição anterior, posição aceita em ENTREGUE) ficam no TransporteTest.
public class PosicaoTest {
    private static final double TOLERANCIA = 1e-9;

    @Test
    public void guardaLatitudeELongitude() {
        Posicao posicao = new Posicao(-23.5, -46.6);

        assertEquals(-23.5, posicao.getLatitude(), TOLERANCIA);
        assertEquals(-46.6, posicao.getLongitude(), TOLERANCIA);
    }

    @Test
    public void limitesSaoInclusivos() {
        assertTrue(Posicao.posicaoValida(90, 180));
        assertTrue(Posicao.posicaoValida(-90, -180));
    }

    @Test
    public void posicaoComumEValida() {
        assertTrue(Posicao.posicaoValida(-23.5, -46.6));
        assertTrue(Posicao.posicaoValida(0, 0));
    }

    @Test
    public void latitudeForaDoIntervaloERejeitada() {
        assertFalse(Posicao.posicaoValida(90.0001, 0));
        assertFalse(Posicao.posicaoValida(-90.0001, 0));
    }

    @Test
    public void longitudeForaDoIntervaloRejeitaOParInteiro() {
        assertFalse(Posicao.posicaoValida(0, 180.5));
        assertFalse(Posicao.posicaoValida(0, -180.5));
    }

    @Test
    public void nanEmQualquerDosDoisERejeitado() {
        assertFalse(Posicao.posicaoValida(Double.NaN, 0));
        assertFalse(Posicao.posicaoValida(0, Double.NaN));
    }

    @Test
    public void infinityEmQualquerDosDoisERejeitado() {
        assertFalse(Posicao.posicaoValida(Double.POSITIVE_INFINITY, 0));
        assertFalse(Posicao.posicaoValida(Double.NEGATIVE_INFINITY, 0));
        assertFalse(Posicao.posicaoValida(0, Double.POSITIVE_INFINITY));
        assertFalse(Posicao.posicaoValida(0, Double.NEGATIVE_INFINITY));
    }

    @Test
    public void mesmaPosicaoComparaOParInteiro() {
        Posicao posicao = new Posicao(-23.5, -46.6);

        assertTrue(posicao.mesmaPosicao(new Posicao(-23.5, -46.6)));
        assertFalse(posicao.mesmaPosicao(new Posicao(-23.5, -46.7)));
        assertFalse(posicao.mesmaPosicao(new Posicao(-8.0, -46.6)));
    }

    @Test
    public void mesmaPosicaoComNullRespondeNao() {
        Posicao posicao = new Posicao(-23.5, -46.6);

        assertFalse(posicao.mesmaPosicao(null));
    }
}
