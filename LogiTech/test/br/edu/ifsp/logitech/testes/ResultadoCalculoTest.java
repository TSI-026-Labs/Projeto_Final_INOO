package br.edu.ifsp.logitech.testes;

import br.edu.ifsp.logitech.model.calculo.ResultadoCalculo;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ResultadoCalculoTest {
    private static final double TOLERANCIA = 1e-9;

    @Test
    public void arredondarSobeOCincoHalfUp() {
        assertEquals(2.13, ResultadoCalculo.arredondar(2.125), TOLERANCIA);
    }

    // 8.2: o literal 79.865 é guardado como 79.8649999999999948..., e o HALF_UP sobre o valor decimal dá 79,87.
    // Com Math.round daria 79,86.
    @Test
    public void arredondarOLiteralSetentaENoveOitocentosESessentaECinco() {
        assertEquals(79.87, ResultadoCalculo.arredondar(79.865), TOLERANCIA);
    }

    // RN 11: a média calculada no relatório é 79.86500000000001, um pouco acima de 79,865. Dá 79,87 com qualquer método.
    @Test
    public void arredondarAMediaCalculadaDoExemploDaRn11() {
        assertEquals(79.87, ResultadoCalculo.arredondar((23.33 + 136.40) / 2), TOLERANCIA);
    }

    // A vantagem do BigDecimal (2.1.2): 1.005 é guardado como 1.00499999..., e o Math.round daria 1,0.
    @Test
    public void arredondarUmVirgulaZeroZeroCinco() {
        assertEquals(1.01, ResultadoCalculo.arredondar(1.005), TOLERANCIA);
    }

    // Revisão do PR #114: o BigDecimal lança exceção com Infinity ou NaN, e o arredondar devolve o valor sem lançar.
    @Test
    public void arredondarValorNaoFinitoDevolveOValorSemExcecao() {
        assertEquals(Double.POSITIVE_INFINITY, ResultadoCalculo.arredondar(Double.POSITIVE_INFINITY));
        assertEquals(Double.NEGATIVE_INFINITY, ResultadoCalculo.arredondar(Double.NEGATIVE_INFINITY));
        assertTrue(Double.isNaN(ResultadoCalculo.arredondar(Double.NaN)));
    }

    @Test
    public void arredondarAbaixoDoCincoDesce() {
        assertEquals(2.12, ResultadoCalculo.arredondar(2.124), TOLERANCIA);
        assertEquals(23.33, ResultadoCalculo.arredondar(23.333333333), TOLERANCIA);
    }

    @Test
    public void arredondarMantemValorComDuasCasas() {
        assertEquals(1445.00, ResultadoCalculo.arredondar(1445.0), TOLERANCIA);
        assertEquals(50.00, ResultadoCalculo.arredondar(50.0), TOLERANCIA);
    }

    // 8.3: o CO2 com distância -0.0 dá -0.0, e a saída tem de ser 0,00. Sem delta, o assertEquals diferencia 0.0 de -0.0.
    @Test
    public void arredondarZeroNegativoViraZero() {
        assertEquals(0.0, ResultadoCalculo.arredondar(-0.0));
    }

    @Test
    public void construtorArredondaOsTresValores() {
        ResultadoCalculo resultado = new ResultadoCalculo(1445.0, 23.333333333, 30.995);

        assertEquals(1445.00, resultado.getFrete(), TOLERANCIA);
        assertEquals(23.33, resultado.getTempo(), TOLERANCIA);
        assertEquals(31.00, resultado.getCo2(), TOLERANCIA);
    }
}
