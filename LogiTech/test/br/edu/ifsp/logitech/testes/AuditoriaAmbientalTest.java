package br.edu.ifsp.logitech.testes;

import br.edu.ifsp.logitech.model.aviso.AuditoriaAmbiental;
import br.edu.ifsp.logitech.model.aviso.Aviso;
import br.edu.ifsp.logitech.model.status.Aguardando;
import br.edu.ifsp.logitech.model.status.EmTransito;
import br.edu.ifsp.logitech.model.status.Entregue;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

// 2.2.4 e RN 8: a auditoria soma o CO₂ do aviso só quando o status conta para a auditoria.
public class AuditoriaAmbientalTest {
    private static final double TOLERANCIA = 1e-9;

    @Test
    public void auditoriaNovaComecaEmZero() {
        AuditoriaAmbiental auditoria = new AuditoriaAmbiental();

        assertEquals(0, auditoria.getCo2Auditado(), TOLERANCIA);
    }

    @Test
    public void avisosQueNaoSaoDeEntregaNaoSomam() {
        AuditoriaAmbiental auditoria = new AuditoriaAmbiental();

        auditoria.statusMudou(new Aviso(1, new Aguardando(), null, 31.00));
        auditoria.statusMudou(new Aviso(1, new EmTransito(), null, 31.00));

        assertEquals(0, auditoria.getCo2Auditado(), TOLERANCIA);
    }

    @Test
    public void avisoDeEntregaSomaOCo2QueVeioNoAviso() {
        AuditoriaAmbiental auditoria = new AuditoriaAmbiental();

        auditoria.statusMudou(new Aviso(1, new Entregue(), null, 35.65));

        assertEquals(35.65, auditoria.getCo2Auditado(), TOLERANCIA);
    }

    // Bug 1 da Livraria: o acumulador é testado com mais de um item. Valores das encomendas 1 e 3 do gabarito (8.7).
    @Test
    public void duasEntregasSomamAsDuas() {
        AuditoriaAmbiental auditoria = new AuditoriaAmbiental();

        auditoria.statusMudou(new Aviso(1, new Entregue(), null, 31.00));
        auditoria.statusMudou(new Aviso(1, new EmTransito(), null, 50.00));
        auditoria.statusMudou(new Aviso(3, new Entregue(), null, 67.20));

        assertEquals(98.20, auditoria.getCo2Auditado(), TOLERANCIA);
    }
}
