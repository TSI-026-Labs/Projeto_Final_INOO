package br.edu.ifsp.logitech.testes;

import br.edu.ifsp.logitech.controller.ProcessadorDeLote;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Testes básicos do T35. O resto da tabela da 8.4 e o stress test ficam com o T41.
public class ProcessadorDeLoteTest {
    private static final String LINHA_RODOVIARIA = "1;RODOVIARIO;500;1000;Curitiba;Recife;ECONOMICO";
    private static final String LINHA_AQUAVIARIA = "3;AQUAVIARIO;2000;3000;Santos;Belem;ECOLOGICO";

    @Test
    public void processaOExemploCompletoDaRn11() {
        List<String> linhas = new ArrayList<>();
        linhas.add(LINHA_RODOVIARIA);
        linhas.add("2;AEREO;-5;1000;Sao Paulo;Manaus;RAPIDO");
        linhas.add("");
        linhas.add("abc");
        linhas.add(LINHA_AQUAVIARIA);

        List<String> saida = new ProcessadorDeLote().processar(linhas);

        assertEquals(5, saida.size());
        assertEquals("VALIDA;1;1445,00;23,33;31,00", saida.get(0));
        assertEquals("REJEITADA;2;peso invalido", saida.get(1));
        assertEquals("REJEITADA;LINHA4;formato invalido", saida.get(2));
        assertEquals("VALIDA;3;2425,50;136,40;67,20", saida.get(3));
        assertEquals("RELATORIO;3870,50;79,87;98,20;2;2", saida.get(4));
    }

    @Test
    public void listaVaziaDevolveSoORelatorioZerado() {
        List<String> saida = new ProcessadorDeLote().processar(new ArrayList<>());

        assertEquals(1, saida.size());
        assertEquals("RELATORIO;0,00;0,00;0,00;0;0", saida.get(0));
    }

    @Test
    public void linhaSoComEspacosNaoSaiNemConta() {
        List<String> linhas = new ArrayList<>();
        linhas.add("   ");

        List<String> saida = new ProcessadorDeLote().processar(linhas);

        assertEquals(1, saida.size());
        assertEquals("RELATORIO;0,00;0,00;0,00;0;0", saida.get(0));
    }

    @Test
    public void linhaInvalidaEntreDuasValidasNaoInterrompeOLote() {
        List<String> linhas = new ArrayList<>();
        linhas.add(LINHA_RODOVIARIA);
        linhas.add("5;AEREO");
        linhas.add(LINHA_AQUAVIARIA);

        List<String> saida = new ProcessadorDeLote().processar(linhas);

        assertEquals(4, saida.size());
        assertEquals("VALIDA;1;1445,00;23,33;31,00", saida.get(0));
        assertEquals("REJEITADA;5;formato invalido", saida.get(1));
        assertEquals("VALIDA;3;2425,50;136,40;67,20", saida.get(2));
        assertEquals("RELATORIO;3870,50;79,87;98,20;2;1", saida.get(3));
    }

    // 8.3, com a linha inteira: a distância -0.0 é válida, e o CO2 -0.0 tem de sair 0,00, também no relatório.
    @Test
    public void distanciaZeroNegativaSaiSemSinal() {
        List<String> linhas = new ArrayList<>();
        linhas.add("7;RODOVIARIO;10;-0.0;A;B;ECONOMICO");

        List<String> saida = new ProcessadorDeLote().processar(linhas);

        assertEquals(2, saida.size());
        assertEquals("VALIDA;7;3,40;2,50;0,00", saida.get(0));
        assertEquals("RELATORIO;3,40;2,50;0,00;1;0", saida.get(1));
    }

    @Test
    public void cadaLoteComecaComORelatorioZerado() {
        ProcessadorDeLote processador = new ProcessadorDeLote();
        List<String> linhas = new ArrayList<>();
        linhas.add(LINHA_RODOVIARIA);

        processador.processar(linhas);
        List<String> segundaSaida = processador.processar(linhas);

        assertEquals(2, segundaSaida.size());
        assertEquals("RELATORIO;1445,00;23,33;31,00;1;0", segundaSaida.get(1));
    }
}
