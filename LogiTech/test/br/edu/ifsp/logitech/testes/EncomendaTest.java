package br.edu.ifsp.logitech.testes;

import br.edu.ifsp.logitech.model.calculo.Aereo;
import br.edu.ifsp.logitech.model.calculo.Modal;
import br.edu.ifsp.logitech.model.calculo.Rapido;
import br.edu.ifsp.logitech.model.calculo.interfaces.Perfil;
import br.edu.ifsp.logitech.model.transporte.Encomenda;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

public class EncomendaTest {

    @Test
    public void guardaOsDadosDoPedido() {
        Modal modal = new Aereo();
        Perfil perfil = new Rapido();

        Encomenda encomenda = new Encomenda(2, modal, 500, 1000, "Sao Paulo", "Manaus", perfil);

        assertEquals(2, encomenda.getId());
        assertSame(modal, encomenda.getModal());
        assertEquals(500, encomenda.getPeso(), 1e-9);
        assertEquals(1000, encomenda.getDistancia(), 1e-9);
        assertEquals("Sao Paulo", encomenda.getOrigem());
        assertEquals("Manaus", encomenda.getDestino());
        assertSame(perfil, encomenda.getPerfilPedido());
    }
}
