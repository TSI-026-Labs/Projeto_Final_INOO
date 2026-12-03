package br.edu.ifsp.logitech.testes;

import br.edu.ifsp.logitech.model.aviso.Aviso;
import br.edu.ifsp.logitech.model.status.EmTransito;
import br.edu.ifsp.logitech.model.status.Status;
import br.edu.ifsp.logitech.model.transporte.Posicao;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

// 2.1.4 e 2.2.4: o aviso guarda o que recebeu e só tem getters.
public class AvisoTest {
    private static final double TOLERANCIA = 1e-9;

    @Test
    public void guardaIdStatusPosicaoECo2() {
        Status status = new EmTransito();
        Posicao posicao = new Posicao(-23.5, -46.6);

        Aviso aviso = new Aviso(1, status, posicao, 31.00);

        assertEquals(1, aviso.getId());
        assertSame(status, aviso.getStatus());
        assertTrue(aviso.temPosicao());
        assertSame(posicao, aviso.getPosicao());
        assertEquals(31.00, aviso.getCo2(), TOLERANCIA);
    }

    @Test
    public void semPosicaoTemPosicaoRespondeNao() {
        Aviso aviso = new Aviso(1, new EmTransito(), null, 31.00);

        assertFalse(aviso.temPosicao());
        assertNull(aviso.getPosicao());
    }
}
