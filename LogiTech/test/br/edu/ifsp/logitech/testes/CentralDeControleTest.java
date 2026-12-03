package br.edu.ifsp.logitech.testes;

import br.edu.ifsp.logitech.model.aviso.Aviso;
import br.edu.ifsp.logitech.model.aviso.CentralDeControle;
import br.edu.ifsp.logitech.model.status.Aguardando;
import br.edu.ifsp.logitech.model.status.EmTransito;
import br.edu.ifsp.logitech.model.status.Entregue;
import br.edu.ifsp.logitech.model.transporte.Posicao;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

// 2.2.4 e 8.7 ("Conteúdo do log" e "Cópias"). Texto da linha decidido no T32.
public class CentralDeControleTest {

    @Test
    public void avisoDeStatusComPosicaoGeraUmaLinha() {
        CentralDeControle central = new CentralDeControle();

        central.statusMudou(new Aviso(1, new EmTransito(), new Posicao(-23.5, -46.6), 31.00));

        List<String> log = central.getLog();
        assertEquals(1, log.size());
        assertEquals("STATUS | encomenda 1 | EM_TRANSITO | posicao -23.5, -46.6", log.get(0));
    }

    @Test
    public void avisoDeStatusSemPosicaoIndicaQueNaoHaPosicao() {
        CentralDeControle central = new CentralDeControle();

        central.statusMudou(new Aviso(7, new EmTransito(), null, 31.00));

        assertEquals("STATUS | encomenda 7 | EM_TRANSITO | sem posicao", central.getLog().get(0));
    }

    @Test
    public void avisoDePosicaoGeraLinhaComOStatusAtual() {
        CentralDeControle central = new CentralDeControle();

        central.posicaoMudou(new Aviso(1, new Aguardando(), new Posicao(-23.5, -46.6), 31.00));

        assertEquals("POSICAO | encomenda 1 | AGUARDANDO | posicao -23.5, -46.6", central.getLog().get(0));
    }

    @Test
    public void umaLinhaPorAvisoNaOrdemEmQueChegaram() {
        CentralDeControle central = new CentralDeControle();

        central.posicaoMudou(new Aviso(1, new Aguardando(), new Posicao(-23.5, -46.6), 31.00));
        central.statusMudou(new Aviso(1, new EmTransito(), new Posicao(-23.5, -46.6), 31.00));
        central.statusMudou(new Aviso(1, new Entregue(), new Posicao(-8.0, -34.9), 35.65));

        List<String> log = central.getLog();
        assertEquals(3, log.size());
        assertEquals("POSICAO | encomenda 1 | AGUARDANDO | posicao -23.5, -46.6", log.get(0));
        assertEquals("STATUS | encomenda 1 | EM_TRANSITO | posicao -23.5, -46.6", log.get(1));
        assertEquals("STATUS | encomenda 1 | ENTREGUE | posicao -8.0, -34.9", log.get(2));
    }

    @Test
    public void centralNovaComecaSemLinhas() {
        CentralDeControle central = new CentralDeControle();

        assertTrue(central.getLog().isEmpty());
    }

    @Test
    public void alterarOLogDevolvidoNaoMudaOQueACentralGuardou() {
        CentralDeControle central = new CentralDeControle();
        central.statusMudou(new Aviso(1, new EmTransito(), null, 31.00));

        List<String> copia = central.getLog();
        copia.add("linha de fora");
        copia.remove(0);

        assertEquals(1, central.getLog().size());
        assertEquals("STATUS | encomenda 1 | EM_TRANSITO | sem posicao", central.getLog().get(0));
    }
}
