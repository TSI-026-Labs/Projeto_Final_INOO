package br.edu.ifsp.logitech.testes;

import br.edu.ifsp.logitech.controller.InterpretadorDeLinha;
import br.edu.ifsp.logitech.controller.LinhaInterpretada;
import br.edu.ifsp.logitech.model.transporte.Encomenda;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

// Casos da 8.3 do Documento e os casos de borda da 6.1 que são do interpretador.
public class InterpretadorDeLinhaTest {
    private static final double TOLERANCIA = 1e-9;
    private static final double BASE = 100;
    // Número físico usado quando o caso não depende dele.
    private static final int LINHA = 9;

    private void confereRejeicao(String linha, String identificador, String motivo) {
        confereRejeicao(linha, LINHA, identificador, motivo);
    }

    // Recebe o número físico quando o caso confere o LINHA<n>.
    private void confereRejeicao(String linha, int numeroFisico, String identificador, String motivo) {
        LinhaInterpretada resultado = new InterpretadorDeLinha().interpretar(linha, numeroFisico);

        assertFalse(resultado.ehValida());
        assertFalse(resultado.ehEmBranco());
        assertEquals(identificador, resultado.getRejeicao().getIdentificador());
        assertEquals(motivo, resultado.getRejeicao().getMotivo());
    }

    private Encomenda confereValida(String linha) {
        LinhaInterpretada resultado = new InterpretadorDeLinha().interpretar(linha, LINHA);

        assertTrue(resultado.ehValida());
        assertFalse(resultado.ehEmBranco());
        return resultado.getEncomenda();
    }

    // Linha válida

    @Test
    public void linhaValidaCriaAEncomendaComOsDadosDaLinha() {
        Encomenda encomenda = confereValida("2;AEREO;500;1000;Sao Paulo;Manaus;RAPIDO");

        assertEquals(2, encomenda.getId());
        assertEquals(500, encomenda.getPeso(), TOLERANCIA);
        assertEquals(1000, encomenda.getDistancia(), TOLERANCIA);
        assertEquals("Sao Paulo", encomenda.getOrigem());
        assertEquals("Manaus", encomenda.getDestino());
        // Modal e perfil conferidos pelo cálculo, sem instanceof: AEREO dá 5250 e RAPIDO multiplica o frete por 1,4.
        assertEquals(5250.00, encomenda.getModal().freteBase(500, 1000), TOLERANCIA);
        assertEquals(140, encomenda.getPerfilPedido().aplicarFrete(BASE), TOLERANCIA);
    }

    // Linha em branco (RN 6)

    @Test
    public void linhaVaziaOuSoComEspacosEhEmBranco() {
        InterpretadorDeLinha interpretador = new InterpretadorDeLinha();

        assertTrue(interpretador.interpretar("", LINHA).ehEmBranco());
        assertTrue(interpretador.interpretar("   ", LINHA).ehEmBranco());
        assertTrue(interpretador.interpretar("\t", LINHA).ehEmBranco());
    }

    // Um caso por motivo (8.3)

    @Test
    public void camposAMenosEhFormatoInvalido() {
        confereRejeicao("7;RODOVIARIO;10;10;A;B", "7", "formato invalido");
    }

    @Test
    public void modalDesconhecidoEhCodigoInexistente() {
        confereRejeicao("7;ZZZ;10;10;A;B;ECONOMICO", "7", "codigo inexistente");
    }

    @Test
    public void perfilDesconhecidoEhCodigoInexistente() {
        confereRejeicao("7;RODOVIARIO;10;10;A;B;LUXO", "7", "codigo inexistente");
    }

    @Test
    public void destinoVazioEhRotaInvalida() {
        confereRejeicao("7;RODOVIARIO;10;10;A;;ECONOMICO", "7", "rota invalida");
    }

    @Test
    public void pesoNegativoEhPesoInvalido() {
        confereRejeicao("7;RODOVIARIO;-5;10;A;B;ECONOMICO", "7", "peso invalido");
    }

    @Test
    public void distanciaNegativaEhDistanciaInvalida() {
        confereRejeicao("7;RODOVIARIO;10;-1;A;B;ECONOMICO", "7", "distancia invalida");
    }

    @Test
    public void pesoAcimaDaCapacidadeEhCapacidadeExcedida() {
        confereRejeicao("7;AEREO;6000;10;A;B;RAPIDO", "7", "capacidade excedida");
    }

    // Ordem da validação: com mais de um problema, vale o primeiro motivo da RN 6 (8.3)

    @Test
    public void todosOsProblemasSaiFormatoComLinhaN() {
        confereRejeicao("x;ZZZ;-1;-1;;;ECONOMICO", 12, "LINHA12", "formato invalido");
    }

    @Test
    public void codigoVemAntesDeRotaEPeso() {
        confereRejeicao("7;ZZZ;-1;10;;B;ECONOMICO", "7", "codigo inexistente");
    }

    @Test
    public void rotaVemAntesDePeso() {
        confereRejeicao("7;AEREO;-1;10; ;B;RAPIDO", "7", "rota invalida");
    }

    @Test
    public void pesoVemAntesDeDistancia() {
        confereRejeicao("7;AEREO;-1;-5;A;B;RAPIDO", "7", "peso invalido");
    }

    @Test
    public void distanciaVemAntesDeCapacidade() {
        confereRejeicao("7;AEREO;6000;-5;A;B;RAPIDO", "7", "distancia invalida");
    }

    @Test
    public void formatoVemAntesDeCodigo() {
        confereRejeicao("7;ZZZ;NaN;10;A;B;ECONOMICO", "7", "formato invalido");
    }

    // Bordas de formato (8.3 e 6.1)

    @Test
    public void idLegivelComCamposAMenosSaiOId() {
        confereRejeicao("5;AEREO", "5", "formato invalido");
    }

    @Test
    public void textoSemSeparadorSaiLinhaN() {
        confereRejeicao("abc", 4, "LINHA4", "formato invalido");
    }

    // Só o ID está errado: o resto da linha é válido, e mesmo assim sai LINHA<n> (6.1).
    @Test
    public void idNaoInteiroSaiLinhaN() {
        confereRejeicao("x;RODOVIARIO;10;10;A;B;ECONOMICO", 3, "LINHA3", "formato invalido");
    }

    @Test
    public void oitoCamposEhFormatoInvalido() {
        confereRejeicao("7;RODOVIARIO;10;10;A;B;ECONOMICO;X", "7", "formato invalido");
    }

    @Test
    public void separadorNoFimCriaOitavoCampoVazio() {
        confereRejeicao("7;RODOVIARIO;10;10;A;B;ECONOMICO;", "7", "formato invalido");
    }

    @Test
    public void seteCamposComPerfilVazioEhCodigoInexistente() {
        confereRejeicao("7;RODOVIARIO;10;10;A;B;", "7", "codigo inexistente");
    }

    @Test
    public void soSeparadoresSaiLinhaN() {
        confereRejeicao(";;;;;;", "LINHA" + LINHA, "formato invalido");
    }

    @Test
    public void idComDecimalSaiLinhaN() {
        confereRejeicao("1.5;RODOVIARIO;10;10;A;B;ECONOMICO", "LINHA" + LINHA, "formato invalido");
    }

    @Test
    public void idAcimaDoMaiorIntSaiLinhaN() {
        confereRejeicao("2147483648;RODOVIARIO;10;10;A;B;ECONOMICO", "LINHA" + LINHA, "formato invalido");
    }

    // O ID é o int lido: os zeros à esquerda e o sinal + somem, na rejeição e na encomenda (anotado para o T43).
    @Test
    public void idComZerosOuSinalSaiComoInteiro() {
        confereRejeicao("007;ZZZ;10;10;A;B;ECONOMICO", "7", "codigo inexistente");
        confereRejeicao("+7;ZZZ;10;10;A;B;ECONOMICO", "7", "codigo inexistente");

        Encomenda encomenda = confereValida("007;RODOVIARIO;10;10;A;B;ECONOMICO");

        assertEquals(7, encomenda.getId());
    }

    @Test
    public void pesoNaNEhFormatoInvalido() {
        confereRejeicao("7;RODOVIARIO;NaN;10;A;B;ECONOMICO", "7", "formato invalido");
    }

    @Test
    public void infinitoEhFormatoInvalido() {
        confereRejeicao("7;RODOVIARIO;Infinity;10;A;B;ECONOMICO", "7", "formato invalido");
        confereRejeicao("7;RODOVIARIO;10;Infinity;A;B;ECONOMICO", "7", "formato invalido");
        confereRejeicao("7;RODOVIARIO;10;-Infinity;A;B;ECONOMICO", "7", "formato invalido");
    }

    @Test
    public void virgulaDecimalEhFormatoInvalido() {
        confereRejeicao("7;RODOVIARIO;10,5;10;A;B;ECONOMICO", "7", "formato invalido");
    }

    @Test
    public void notacaoCientificaEhAceita() {
        Encomenda encomenda = confereValida("7;RODOVIARIO;1e3;10;A;B;ECONOMICO");

        assertEquals(1000, encomenda.getPeso(), TOLERANCIA);
    }

    @Test
    public void sufixosDoJavaSaoAceitos() {
        Encomenda encomenda = confereValida("7;RODOVIARIO;10d;10f;A;B;ECONOMICO");

        assertEquals(10, encomenda.getPeso(), TOLERANCIA);
        assertEquals(10, encomenda.getDistancia(), TOLERANCIA);
    }

    @Test
    public void notacaoHexadecimalEhAceita() {
        Encomenda encomenda = confereValida("7;RODOVIARIO;0x1p3;10;A;B;ECONOMICO");

        assertEquals(8, encomenda.getPeso(), TOLERANCIA);
    }

    @Test
    public void espacosNasPontasDosCamposSaoRetirados() {
        Encomenda encomenda = confereValida("  7 ; RODOVIARIO ; 10 ; 10 ; A ; B ; ECONOMICO ");

        assertEquals(7, encomenda.getId());
        assertEquals(10, encomenda.getPeso(), TOLERANCIA);
        assertEquals(10, encomenda.getDistancia(), TOLERANCIA);
        assertEquals("A", encomenda.getOrigem());
        assertEquals("B", encomenda.getDestino());
        // Os códigos com espaço viram o modal e o perfil certos: RODOVIARIO dá 1700 (8.2) e ECONOMICO multiplica por 0,85.
        assertEquals(1700.00, encomenda.getModal().freteBase(500, 1000), TOLERANCIA);
        assertEquals(85, encomenda.getPerfilPedido().aplicarFrete(BASE), TOLERANCIA);
    }

    // Bordas de valor (8.3 e 6.1)

    @Test
    public void pesoZeroOuMenosZeroEhPesoInvalido() {
        confereRejeicao("7;RODOVIARIO;0;10;A;B;ECONOMICO", "7", "peso invalido");
        confereRejeicao("7;RODOVIARIO;-0;10;A;B;ECONOMICO", "7", "peso invalido");
    }

    @Test
    public void distanciaMenosZeroEhValida() {
        Encomenda encomenda = confereValida("7;RODOVIARIO;10;-0.0;A;B;ECONOMICO");

        assertEquals(0, encomenda.getDistancia(), TOLERANCIA);
    }

    @Test
    public void distanciaZeroEhValida() {
        Encomenda encomenda = confereValida("7;AQUAVIARIO;2000;0;A;B;ECONOMICO");

        assertEquals(2000, encomenda.getPeso(), TOLERANCIA);
        assertEquals(0, encomenda.getDistancia(), TOLERANCIA);
    }

    @Test
    public void codigosDiferenciamMaiusculasDeMinusculas() {
        confereRejeicao("7;Rodoviario;10;10;A;B;economico", "7", "codigo inexistente");
        confereRejeicao("7;rodoviario;10;10;A;B;ECONOMICO", "7", "codigo inexistente");
    }

    @Test
    public void origemSoComEspacosEhRotaInvalida() {
        confereRejeicao("7;RODOVIARIO;10;10;   ;B;ECONOMICO", "7", "rota invalida");
    }

    @Test
    public void origemIgualAoDestinoEhValida() {
        Encomenda encomenda = confereValida("7;RODOVIARIO;10;10;Recife;Recife;ECONOMICO");

        assertEquals("Recife", encomenda.getOrigem());
        assertEquals("Recife", encomenda.getDestino());
    }

    @Test
    public void pesoIgualACapacidadeEhValido() {
        Encomenda encomenda = confereValida("7;AEREO;5000;10;A;B;ECONOMICO");

        assertEquals(5000, encomenda.getPeso(), TOLERANCIA);
    }

    @Test
    public void pesoLogoAcimaDaCapacidadeEhCapacidadeExcedida() {
        confereRejeicao("7;AEREO;5000.01;10;A;B;ECONOMICO", "7", "capacidade excedida");
        confereRejeicao("7;AEREO;5001;10;A;B;ECONOMICO", "7", "capacidade excedida");
    }
}
