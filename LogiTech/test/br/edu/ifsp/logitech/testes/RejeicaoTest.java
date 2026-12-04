package br.edu.ifsp.logitech.testes;

import br.edu.ifsp.logitech.model.lote.Rejeicao;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RejeicaoTest {

    @Test
    public void guardaIdentificadorEMotivo() {
        Rejeicao rejeicao = new Rejeicao("LINHA4", "formato invalido");

        assertEquals("LINHA4", rejeicao.getIdentificador());
        assertEquals("formato invalido", rejeicao.getMotivo());
    }
}
