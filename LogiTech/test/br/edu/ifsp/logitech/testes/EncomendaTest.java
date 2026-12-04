package br.edu.ifsp.logitech.testes;

import br.edu.ifsp.logitech.model.calculo.Aereo;
import br.edu.ifsp.logitech.model.calculo.Aquaviario;
import br.edu.ifsp.logitech.model.calculo.Ecologico;
import br.edu.ifsp.logitech.model.calculo.Economico;
import br.edu.ifsp.logitech.model.calculo.Modal;
import br.edu.ifsp.logitech.model.calculo.Rapido;
import br.edu.ifsp.logitech.model.calculo.ResultadoCalculo;
import br.edu.ifsp.logitech.model.calculo.Rodoviario;
import br.edu.ifsp.logitech.model.calculo.interfaces.Perfil;
import br.edu.ifsp.logitech.model.transporte.Encomenda;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

public class EncomendaTest {
    private static final double TOLERANCIA = 1e-9;

    @Test
    public void guardaOsDadosDoPedido() {
        Modal modal = new Aereo();
        Perfil perfil = new Rapido();

        Encomenda encomenda = new Encomenda(2, modal, 500, 1000, "Sao Paulo", "Manaus", perfil);

        assertEquals(2, encomenda.getId());
        assertSame(modal, encomenda.getModal());
        assertEquals(500, encomenda.getPeso(), TOLERANCIA);
        assertEquals(1000, encomenda.getDistancia(), TOLERANCIA);
        assertEquals("Sao Paulo", encomenda.getOrigem());
        assertEquals("Manaus", encomenda.getDestino());
        assertSame(perfil, encomenda.getPerfilPedido());
    }

    // ---------- 8.2 Gabarito (RN 12): valores finais ----------

    // O tempo 23,33 também prova que o arredondamento vem depois do perfil (8.2): arredondar a base daria
    // 18,67 x 1,25 = 23,3375 -> 23,34.
    @Test
    public void gabaritoRodoviarioEconomico() {
        Encomenda encomenda = new Encomenda(1, new Rodoviario(), 500, 1000, "A", "B", new Economico());

        ResultadoCalculo resultado = encomenda.calcular(encomenda.getPerfilPedido());

        assertEquals(1445.00, resultado.getFrete(), TOLERANCIA);
        assertEquals(23.33, resultado.getTempo(), TOLERANCIA);
        assertEquals(31.00, resultado.getCo2(), TOLERANCIA);
    }

    @Test
    public void gabaritoAereoRapido() {
        Encomenda encomenda = new Encomenda(2, new Aereo(), 500, 1000, "A", "B", new Rapido());

        ResultadoCalculo resultado = encomenda.calcular(encomenda.getPerfilPedido());

        assertEquals(7350.00, resultado.getFrete(), TOLERANCIA);
        assertEquals(5.80, resultado.getTempo(), TOLERANCIA);
        assertEquals(346.15, resultado.getCo2(), TOLERANCIA);
    }

    @Test
    public void gabaritoAquaviarioEcologico() {
        Encomenda encomenda = new Encomenda(3, new Aquaviario(), 2000, 3000, "A", "B", new Ecologico());

        ResultadoCalculo resultado = encomenda.calcular(encomenda.getPerfilPedido());

        assertEquals(2425.50, resultado.getFrete(), TOLERANCIA);
        assertEquals(136.40, resultado.getTempo(), TOLERANCIA);
        assertEquals(67.20, resultado.getCo2(), TOLERANCIA);
    }

    // ---------- 8.2 Sobretaxa (2.1.1) e arredondamento (2.1.2) ----------

    @Test
    public void milQuilosExatosNaoTemSobretaxa() {
        Encomenda encomenda = new Encomenda(4, new Rodoviario(), 1000, 100, "A", "B", new Economico());

        ResultadoCalculo resultado = encomenda.calcular(encomenda.getPerfilPedido());

        assertEquals(467.50, resultado.getFrete(), TOLERANCIA);
        assertEquals(4.58, resultado.getTempo(), TOLERANCIA);
        assertEquals(6.20, resultado.getCo2(), TOLERANCIA);
    }

    @Test
    public void acimaDeMilQuilosTemSobretaxa() {
        Encomenda encomenda = new Encomenda(5, new Rodoviario(), 1001, 100, "A", "B", new Economico());

        ResultadoCalculo resultado = encomenda.calcular(encomenda.getPerfilPedido());

        assertEquals(491.23, resultado.getFrete(), TOLERANCIA);
        assertEquals(4.58, resultado.getTempo(), TOLERANCIA);
        assertEquals(6.21, resultado.getCo2(), TOLERANCIA);
    }

    @Test
    public void sobretaxaValeComDistanciaZero() {
        Encomenda encomenda = new Encomenda(6, new Aquaviario(), 2000, 0, "A", "B", new Economico());

        ResultadoCalculo resultado = encomenda.calcular(encomenda.getPerfilPedido());

        assertEquals(267.75, resultado.getFrete(), TOLERANCIA);
        assertEquals(30.00, resultado.getTempo(), TOLERANCIA);
        assertEquals(0.00, resultado.getCo2(), TOLERANCIA);
    }

    // Revisão do PR #114: a validação só exige número finito, e a distância máxima do double faz o frete estourar para
    // Infinity. O cálculo não pode lançar exceção (o lote continua); o que imprimir nesse caso fica para o grupo.
    @Test
    public void distanciaEnormeNaoLancaExcecao() {
        Encomenda encomenda = new Encomenda(8, new Rodoviario(), 10, Double.MAX_VALUE, "A", "B", new Rapido());

        ResultadoCalculo resultado = encomenda.calcular(encomenda.getPerfilPedido());

        assertEquals(Double.POSITIVE_INFINITY, resultado.getFrete());
    }

    // 8.3: distância -0.0 é válida, e o CO2 sai 0,00, e não -0,00. Sem delta, o assertEquals diferencia 0.0 de -0.0.
    @Test
    public void distanciaZeroNegativoDaCo2ZeroPositivo() {
        Encomenda encomenda = new Encomenda(7, new Rodoviario(), 10, -0.0, "A", "B", new Economico());

        ResultadoCalculo resultado = encomenda.calcular(encomenda.getPerfilPedido());

        assertEquals(3.40, resultado.getFrete(), TOLERANCIA);
        assertEquals(2.50, resultado.getTempo(), TOLERANCIA);
        assertEquals(0.0, resultado.getCo2());
    }

    // ---------- 8.2 A mesma encomenda com os três perfis ----------

    @Test
    public void mesmaEncomendaComOsTresPerfis() {
        Encomenda encomenda = new Encomenda(1, new Rodoviario(), 500, 1000, "A", "B", new Economico());

        ResultadoCalculo economico = encomenda.calcular(new Economico());
        ResultadoCalculo rapido = encomenda.calcular(new Rapido());
        ResultadoCalculo ecologico = encomenda.calcular(new Ecologico());

        assertEquals(1445.00, economico.getFrete(), TOLERANCIA);
        assertEquals(23.33, economico.getTempo(), TOLERANCIA);
        assertEquals(31.00, economico.getCo2(), TOLERANCIA);

        assertEquals(2380.00, rapido.getFrete(), TOLERANCIA);
        assertEquals(14.93, rapido.getTempo(), TOLERANCIA);
        assertEquals(35.65, rapido.getCo2(), TOLERANCIA);

        assertEquals(1870.00, ecologico.getFrete(), TOLERANCIA);
        assertEquals(20.53, ecologico.getTempo(), TOLERANCIA);
        assertEquals(21.70, ecologico.getCo2(), TOLERANCIA);
    }

    @Test
    public void calcularComOutroPerfilNaoMudaOPerfilPedido() {
        Perfil pedido = new Economico();
        Encomenda encomenda = new Encomenda(1, new Rodoviario(), 500, 1000, "A", "B", pedido);

        encomenda.calcular(new Rapido());

        assertSame(pedido, encomenda.getPerfilPedido());
    }
}
