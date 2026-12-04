package br.edu.ifsp.logitech.testes;

import br.edu.ifsp.logitech.controller.ProcessadorDeLote;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Tabela da 8.4 (T35 e T41). O programa inteiro, com o < entrada.txt, é conferido pelos arquivos de LogiTech/lote.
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

    // RN 11: o n do LINHA<n> é a linha física, então as duas em branco contam.
    @Test
    public void linhasEmBrancoContamNoNumeroDaLinha() {
        List<String> linhas = new ArrayList<>();
        linhas.add("");
        linhas.add("   ");
        linhas.add("abc");

        List<String> saida = new ProcessadorDeLote().processar(linhas);

        assertEquals(2, saida.size());
        assertEquals("REJEITADA;LINHA3;formato invalido", saida.get(0));
        assertEquals("RELATORIO;0,00;0,00;0,00;0;1", saida.get(1));
    }

    // Um caso por motivo da 8.3 e um ID ilegível: nenhuma exceção e nenhuma divisão por zero.
    @Test
    public void loteSoComInvalidasDeTodosOsMotivos() {
        List<String> linhas = new ArrayList<>();
        linhas.add("1;RODOVIARIO;10;10;A;B");
        linhas.add("2;ZZZ;10;10;A;B;ECONOMICO");
        linhas.add("3;RODOVIARIO;10;10;A;B;LUXO");
        linhas.add("4;RODOVIARIO;10;10;A;;ECONOMICO");
        linhas.add("5;RODOVIARIO;-5;10;A;B;ECONOMICO");
        linhas.add("6;RODOVIARIO;10;-1;A;B;ECONOMICO");
        linhas.add("7;AEREO;6000;10;A;B;RAPIDO");
        linhas.add("x;ZZZ;-1;-1;;;ECONOMICO");

        List<String> saida = new ProcessadorDeLote().processar(linhas);

        assertEquals(9, saida.size());
        assertEquals("REJEITADA;1;formato invalido", saida.get(0));
        assertEquals("REJEITADA;2;codigo inexistente", saida.get(1));
        assertEquals("REJEITADA;3;codigo inexistente", saida.get(2));
        assertEquals("REJEITADA;4;rota invalida", saida.get(3));
        assertEquals("REJEITADA;5;peso invalido", saida.get(4));
        assertEquals("REJEITADA;6;distancia invalida", saida.get(5));
        assertEquals("REJEITADA;7;capacidade excedida", saida.get(6));
        assertEquals("REJEITADA;LINHA8;formato invalido", saida.get(7));
        assertEquals("RELATORIO;0,00;0,00;0,00;0;8", saida.get(8));
    }

    // 1.000.000 km é a maior distância da base secreta (RN 6).
    @Test
    public void distanciaGrandeSaiSemSeparadorDeMilhar() {
        List<String> linhas = new ArrayList<>();
        linhas.add("9;RODOVIARIO;1;1000000;A;B;ECONOMICO");

        List<String> saida = new ProcessadorDeLote().processar(linhas);

        assertEquals(2, saida.size());
        assertEquals("VALIDA;9;1275000,34;20835,83;62,00", saida.get(0));
        assertEquals("RELATORIO;1275000,34;20835,83;62,00;1;0", saida.get(1));
    }
}
