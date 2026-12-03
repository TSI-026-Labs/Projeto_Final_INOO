package br.edu.ifsp.logitech.testes;

import br.edu.ifsp.logitech.Main;
import br.edu.ifsp.logitech.controller.ProcessadorDeLote;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    @Test
    public void leTodasAsLinhasNaOrdem() {
        Scanner entrada = new Scanner("1;RODOVIARIO;500;1000;A;B;ECONOMICO\n"
                + "2;AEREO;10;800;C;D;RAPIDO\n"
                + "3;AQUAVIARIO;2000;1500;E;F;ECOLOGICO\n");

        List<String> linhas = Main.lerLinhas(entrada);

        assertEquals(3, linhas.size());
        assertEquals("1;RODOVIARIO;500;1000;A;B;ECONOMICO", linhas.get(0));
        assertEquals("2;AEREO;10;800;C;D;RAPIDO", linhas.get(1));
        assertEquals("3;AQUAVIARIO;2000;1500;E;F;ECOLOGICO", linhas.get(2));
    }

    @Test
    public void guardaLinhasEmBrancoComoVieram() {
        Scanner entrada = new Scanner("primeira\n\n   \núltima\n");

        List<String> linhas = Main.lerLinhas(entrada);

        assertEquals(4, linhas.size());
        assertEquals("primeira", linhas.get(0));
        assertEquals("", linhas.get(1));
        assertEquals("   ", linhas.get(2));
        assertEquals("última", linhas.get(3));
    }

    @Test
    public void naoFazTrimNaLinha() {
        Scanner entrada = new Scanner("  1 ; AEREO ;10;800;C;D;RAPIDO  \n");

        List<String> linhas = Main.lerLinhas(entrada);

        assertEquals(1, linhas.size());
        assertEquals("  1 ; AEREO ;10;800;C;D;RAPIDO  ", linhas.get(0));
    }

    @Test
    public void entradaVaziaDevolveListaVazia() {
        Scanner entrada = new Scanner("");

        List<String> linhas = Main.lerLinhas(entrada);

        assertTrue(linhas.isEmpty());
    }

    @Test
    public void leUltimaLinhaSemQuebraNoFinal() {
        Scanner entrada = new Scanner("primeira\nsegunda");

        List<String> linhas = Main.lerLinhas(entrada);

        assertEquals(2, linhas.size());
        assertEquals("segunda", linhas.get(1));
    }

    @Test
    public void quebraNoFinalNaoCriaLinhaExtra() {
        Scanner entrada = new Scanner("primeira\nsegunda\n");

        List<String> linhas = Main.lerLinhas(entrada);

        assertEquals(2, linhas.size());
    }

    @Test
    public void leQuebraDeLinhaDoWindows() {
        Scanner entrada = new Scanner("primeira\r\n\r\nsegunda\r\n");

        List<String> linhas = Main.lerLinhas(entrada);

        assertEquals(3, linhas.size());
        assertEquals("primeira", linhas.get(0));
        assertEquals("", linhas.get(1));
        assertEquals("segunda", linhas.get(2));
    }

    @Test
    public void preservaAcentos() {
        Scanner entrada = new Scanner("1;RODOVIARIO;500;1000;São Paulo;Maceió;ECONOMICO\n");

        List<String> linhas = Main.lerLinhas(entrada);

        assertEquals("1;RODOVIARIO;500;1000;São Paulo;Maceió;ECONOMICO", linhas.get(0));
    }

    @Test
    public void tiraBomDaPrimeiraLinha() {
        Scanner entrada = new Scanner("\uFEFF1;RODOVIARIO;500;1000;A;B;ECONOMICO\n"
                + "2;AEREO;10;800;C;D;RAPIDO\n");

        List<String> linhas = Main.lerLinhas(entrada);

        assertEquals(2, linhas.size());
        assertEquals("1;RODOVIARIO;500;1000;A;B;ECONOMICO", linhas.get(0));
        assertEquals("2;AEREO;10;800;C;D;RAPIDO", linhas.get(1));
    }

    @Test
    public void primeiraLinhaSoComBomViraLinhaEmBranco() {
        Scanner entrada = new Scanner("\uFEFF\n1;RODOVIARIO;500;1000;A;B;ECONOMICO\n");

        List<String> linhas = Main.lerLinhas(entrada);

        assertEquals(2, linhas.size());
        assertEquals("", linhas.get(0));
        assertEquals("1;RODOVIARIO;500;1000;A;B;ECONOMICO", linhas.get(1));
    }

    @Test
    public void naoMexeEmBomForaDaPrimeiraLinha() {
        Scanner entrada = new Scanner("1;RODOVIARIO;500;1000;A;B;ECONOMICO\n"
                + "\uFEFF2;AEREO;10;800;C;D;RAPIDO\n");

        List<String> linhas = Main.lerLinhas(entrada);

        assertEquals("1;RODOVIARIO;500;1000;A;B;ECONOMICO", linhas.get(0));
        assertEquals("\uFEFF2;AEREO;10;800;C;D;RAPIDO", linhas.get(1));
    }

    @Test
    public void baseComBomTemPrimeiraEncomendaValida() {
        Scanner entrada = new Scanner("\uFEFF1;RODOVIARIO;500;1000;A;B;ECONOMICO\n");

        List<String> saida = new ProcessadorDeLote().processar(Main.lerLinhas(entrada));

        assertEquals("VALIDA;1;1445,00;23,33;31,00", saida.get(0));
        assertEquals("RELATORIO;1445,00;23,33;31,00;1;0", saida.get(1));
    }
}
