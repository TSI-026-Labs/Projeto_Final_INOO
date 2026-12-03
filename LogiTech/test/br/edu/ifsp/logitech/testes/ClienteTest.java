package br.edu.ifsp.logitech.testes;

import br.edu.ifsp.logitech.model.aviso.Aviso;
import br.edu.ifsp.logitech.model.aviso.Cliente;
import br.edu.ifsp.logitech.model.status.EmTransito;
import br.edu.ifsp.logitech.model.status.Entregue;
import br.edu.ifsp.logitech.model.transporte.Posicao;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

// 2.2.4 e 8.7 ("Cópias"). Texto da mensagem decidido no T32.
public class ClienteTest {

    @Test
    public void umaMensagemPorMudancaDeStatus() {
        Cliente cliente = new Cliente();

        cliente.statusMudou(new Aviso(1, new EmTransito(), new Posicao(-23.5, -46.6), 31.00));
        cliente.statusMudou(new Aviso(1, new Entregue(), null, 35.65));

        List<String> mensagens = cliente.getMensagens();
        assertEquals(2, mensagens.size());
        assertEquals("Encomenda 1: status EM_TRANSITO", mensagens.get(0));
        assertEquals("Encomenda 1: status ENTREGUE", mensagens.get(1));
    }

    @Test
    public void clienteNovoComecaSemMensagens() {
        Cliente cliente = new Cliente();

        assertTrue(cliente.getMensagens().isEmpty());
    }

    @Test
    public void alterarAListaDevolvidaNaoMudaOQueOClienteGuardou() {
        Cliente cliente = new Cliente();
        cliente.statusMudou(new Aviso(3, new EmTransito(), null, 67.20));

        List<String> copia = cliente.getMensagens();
        copia.clear();

        assertEquals(1, cliente.getMensagens().size());
        assertEquals("Encomenda 3: status EM_TRANSITO", cliente.getMensagens().get(0));
    }
}
