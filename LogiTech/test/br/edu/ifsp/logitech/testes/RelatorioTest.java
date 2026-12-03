package br.edu.ifsp.logitech.testes;

import br.edu.ifsp.logitech.model.calculo.Aereo;
import br.edu.ifsp.logitech.model.calculo.Aquaviario;
import br.edu.ifsp.logitech.model.calculo.Ecologico;
import br.edu.ifsp.logitech.model.calculo.Economico;
import br.edu.ifsp.logitech.model.calculo.Rapido;
import br.edu.ifsp.logitech.model.calculo.ResultadoCalculo;
import br.edu.ifsp.logitech.model.calculo.Rodoviario;
import br.edu.ifsp.logitech.model.lote.Relatorio;
import br.edu.ifsp.logitech.model.transporte.Encomenda;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Testes básicos do T33 e o gabarito das três encomendas (8.2) do T37.
public class RelatorioTest {
    private static final double TOLERANCIA = 1e-9;

    // Dois itens: com um só, trocar += por = passaria despercebido (bug 1 da Livraria).
    @Test
    public void somaAsValidas() {
        Relatorio relatorio = new Relatorio();

        relatorio.registrarValida(new ResultadoCalculo(1445.00, 23.33, 31.00));
        relatorio.registrarValida(new ResultadoCalculo(2425.50, 136.40, 67.20));

        assertEquals(3870.50, relatorio.getCustoTotal(), TOLERANCIA);
        assertEquals(98.20, relatorio.getCo2Total(), TOLERANCIA);
        assertEquals(2, relatorio.getValidas());
        assertEquals(0, relatorio.getRejeitadas());
    }

    // RN 11: (23,33 + 136,40) / 2 = 79,865, arredondado só no fim.
    @Test
    public void tempoMedioArredondaSoNoFim() {
        Relatorio relatorio = new Relatorio();

        relatorio.registrarValida(new ResultadoCalculo(1445.00, 23.33, 31.00));
        relatorio.registrarValida(new ResultadoCalculo(2425.50, 136.40, 67.20));

        assertEquals(79.87, relatorio.getTempoMedio(), TOLERANCIA);
    }

    @Test
    public void rejeitadaNaoEntraNosTotaisNemNaMedia() {
        Relatorio relatorio = new Relatorio();

        relatorio.registrarRejeitada();
        relatorio.registrarValida(new ResultadoCalculo(100.00, 10.00, 5.00));
        relatorio.registrarRejeitada();

        assertEquals(100.00, relatorio.getCustoTotal(), TOLERANCIA);
        assertEquals(10.00, relatorio.getTempoMedio(), TOLERANCIA);
        assertEquals(5.00, relatorio.getCo2Total(), TOLERANCIA);
        assertEquals(1, relatorio.getValidas());
        assertEquals(2, relatorio.getRejeitadas());
    }

    // 8.2 e RN 12, do cálculo de cada encomenda até os totais. Tempo médio: 165,53 / 3 = 55,1767 -> 55,18.
    @Test
    public void gabaritoDasTresEncomendas() {
        Relatorio relatorio = new Relatorio();
        Encomenda rodoviaria = new Encomenda(1, new Rodoviario(), 500, 1000, "A", "B", new Economico());
        Encomenda aerea = new Encomenda(2, new Aereo(), 500, 1000, "A", "B", new Rapido());
        Encomenda aquaviaria = new Encomenda(3, new Aquaviario(), 2000, 3000, "A", "B", new Ecologico());

        relatorio.registrarValida(rodoviaria.calcular(rodoviaria.getPerfilPedido()));
        relatorio.registrarValida(aerea.calcular(aerea.getPerfilPedido()));
        relatorio.registrarValida(aquaviaria.calcular(aquaviaria.getPerfilPedido()));

        assertEquals(11220.50, relatorio.getCustoTotal(), TOLERANCIA);
        assertEquals(55.18, relatorio.getTempoMedio(), TOLERANCIA);
        assertEquals(444.35, relatorio.getCo2Total(), TOLERANCIA);
        assertEquals(3, relatorio.getValidas());
        assertEquals(0, relatorio.getRejeitadas());
    }

    @Test
    public void semValidasOTempoMedioEZero() {
        Relatorio relatorio = new Relatorio();

        relatorio.registrarRejeitada();

        assertEquals(0, relatorio.getTempoMedio(), TOLERANCIA);
        assertEquals(0, relatorio.getValidas());
        assertEquals(1, relatorio.getRejeitadas());
    }
}
