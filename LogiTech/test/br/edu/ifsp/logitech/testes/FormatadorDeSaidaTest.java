package br.edu.ifsp.logitech.testes;

import br.edu.ifsp.logitech.model.calculo.ResultadoCalculo;
import br.edu.ifsp.logitech.model.lote.Rejeicao;
import br.edu.ifsp.logitech.model.lote.Relatorio;
import br.edu.ifsp.logitech.view.FormatadorDeSaida;
import org.junit.jupiter.api.Test;

import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FormatadorDeSaidaTest {

    @Test
    public void formataValidaComVirgulaEDuasCasas() {
        FormatadorDeSaida formatador = new FormatadorDeSaida();

        assertEquals("VALIDA;1;1445,00;23,33;31,00",
                formatador.formatarValida(1, new ResultadoCalculo(1445.0, 23.33, 31.0)));
    }

    @Test
    public void naoUsaSeparadorDeMilhar() {
        FormatadorDeSaida formatador = new FormatadorDeSaida();

        assertEquals("VALIDA;9;1275000,34;20835,83;62,00",
                formatador.formatarValida(9, new ResultadoCalculo(1275000.34, 20835.83, 62.0)));
    }

    // 8.3: com distância -0.0, o CO2 dá -0.0, e a saída não pode ser -0,00.
    @Test
    public void zeroNegativoSaiSemSinal() {
        FormatadorDeSaida formatador = new FormatadorDeSaida();

        assertEquals("VALIDA;7;3,40;2,50;0,00",
                formatador.formatarValida(7, new ResultadoCalculo(3.4, 2.5, -0.0)));
    }

    @Test
    public void formataRejeitadaComIdOuComNumeroDaLinha() {
        FormatadorDeSaida formatador = new FormatadorDeSaida();

        assertEquals("REJEITADA;2;peso invalido",
                formatador.formatarRejeitada(new Rejeicao("2", "peso invalido")));
        assertEquals("REJEITADA;LINHA4;formato invalido",
                formatador.formatarRejeitada(new Rejeicao("LINHA4", "formato invalido")));
    }

    @Test
    public void formataRelatorioDasTresDoGabarito() {
        FormatadorDeSaida formatador = new FormatadorDeSaida();
        Relatorio relatorio = new Relatorio();
        relatorio.registrarValida(new ResultadoCalculo(1445.00, 23.33, 31.00));
        relatorio.registrarValida(new ResultadoCalculo(7350.00, 5.80, 346.15));
        relatorio.registrarValida(new ResultadoCalculo(2425.50, 136.40, 67.20));

        assertEquals("RELATORIO;11220,50;55,18;444,35;3;0", formatador.formatarRelatorio(relatorio));
    }

    @Test
    public void formataRelatorioVazio() {
        FormatadorDeSaida formatador = new FormatadorDeSaida();

        assertEquals("RELATORIO;0,00;0,00;0,00;0;0", formatador.formatarRelatorio(new Relatorio()));
    }

    // Bug 12 da Livraria: a saída não pode depender do idioma da máquina da banca.
    @Test
    public void naoDependeDoIdiomaDaMaquina() {
        Locale original = Locale.getDefault();
        try {
            Locale.setDefault(Locale.US);
            FormatadorDeSaida formatador = new FormatadorDeSaida();

            assertEquals("VALIDA;1;1445,00;23,33;31,00",
                    formatador.formatarValida(1, new ResultadoCalculo(1445.0, 23.33, 31.0)));
        } finally {
            Locale.setDefault(original);
        }
    }
}
