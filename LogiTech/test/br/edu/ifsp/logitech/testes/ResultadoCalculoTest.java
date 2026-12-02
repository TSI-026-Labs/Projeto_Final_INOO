package br.edu.ifsp.logitech.testes;

import br.edu.ifsp.logitech.model.calculo.ResultadoCalculo;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ResultadoCalculoTest {
    private static final double TOLERANCIA = 1e-9;

    @Test
    public void arredondarSobeOCincoHalfUp() {
        assertEquals(2.13, ResultadoCalculo.arredondar(2.125), TOLERANCIA);
    }

    // 8.2: o double guarda 79.8649999999999948..., e o HALF_UP exato ainda dá 79,87 (2.1.2).
    @Test
    public void arredondarSetentaENoveOitocentosESessentaECinco() {
        assertEquals(79.87, ResultadoCalculo.arredondar(79.865), TOLERANCIA);
    }

    @Test
    public void arredondarUmVirgulaZeroZeroCinco() {
        assertEquals(1.01, ResultadoCalculo.arredondar(1.005), TOLERANCIA);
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
