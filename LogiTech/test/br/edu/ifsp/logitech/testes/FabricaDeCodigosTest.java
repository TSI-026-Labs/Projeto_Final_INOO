package br.edu.ifsp.logitech.testes;

import br.edu.ifsp.logitech.controller.FabricaDeCodigos;
import br.edu.ifsp.logitech.model.calculo.Modal;
import br.edu.ifsp.logitech.model.calculo.interfaces.Perfil;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

public class FabricaDeCodigosTest {
    private static final double TOLERANCIA = 1e-9;
    private static final double BASE = 100;

    // Protege a lista única de códigos: um código que entre só num dos métodos faz este teste falhar (8.3).
    @Test
    public void osSeisCodigosExistemESaoCriados() {
        FabricaDeCodigos fabrica = new FabricaDeCodigos();
        String[] modais = {"RODOVIARIO", "AEREO", "AQUAVIARIO"};
        String[] perfis = {"ECONOMICO", "RAPIDO", "ECOLOGICO"};

        for (String codigo : modais) {
            assertTrue(fabrica.existeModal(codigo));
            assertNotNull(fabrica.criarModal(codigo));
        }
        for (String codigo : perfis) {
            assertTrue(fabrica.existePerfil(codigo));
            assertNotNull(fabrica.criarPerfil(codigo));
        }
    }

    @Test
    public void codigosDesconhecidosVaziosOuEmMinusculasNaoExistem() {
        FabricaDeCodigos fabrica = new FabricaDeCodigos();

        assertFalse(fabrica.existeModal(""));
        assertFalse(fabrica.existeModal("rodoviario"));
        assertFalse(fabrica.existeModal("Aereo"));
        assertFalse(fabrica.existeModal("ZZZ"));
        assertFalse(fabrica.existeModal("ECONOMICO"));

        assertFalse(fabrica.existePerfil(""));
        assertFalse(fabrica.existePerfil("economico"));
        assertFalse(fabrica.existePerfil("Rapido"));
        assertFalse(fabrica.existePerfil("LUXO"));
        assertFalse(fabrica.existePerfil("AEREO"));
    }

    // A classe certa é conferida pelo cálculo, sem instanceof (8.3). Valores base do gabarito (8.2).
    @Test
    public void criarModalDevolveOModalDoCodigo() {
        FabricaDeCodigos fabrica = new FabricaDeCodigos();

        assertEquals(1700.00, fabrica.criarModal("RODOVIARIO").freteBase(500, 1000), TOLERANCIA);
        assertEquals(5250.00, fabrica.criarModal("AEREO").freteBase(500, 1000), TOLERANCIA);
        assertEquals(2205.00, fabrica.criarModal("AQUAVIARIO").freteBase(2000, 3000), TOLERANCIA);
    }

    @Test
    public void criarPerfilDevolveOPerfilDoCodigo() {
        FabricaDeCodigos fabrica = new FabricaDeCodigos();

        assertEquals(85, fabrica.criarPerfil("ECONOMICO").aplicarFrete(BASE), TOLERANCIA);
        assertEquals(140, fabrica.criarPerfil("RAPIDO").aplicarFrete(BASE), TOLERANCIA);
        assertEquals(110, fabrica.criarPerfil("ECOLOGICO").aplicarFrete(BASE), TOLERANCIA);
    }

    // Modais e perfis não têm atributos de instância, então a fábrica pode devolver sempre o mesmo objeto (2.2.6).
    @Test
    public void mesmoCodigoDevolveAMesmaInstancia() {
        FabricaDeCodigos fabrica = new FabricaDeCodigos();

        Modal modal = fabrica.criarModal("AEREO");
        Perfil perfil = fabrica.criarPerfil("RAPIDO");

        assertSame(modal, fabrica.criarModal("AEREO"));
        assertSame(perfil, fabrica.criarPerfil("RAPIDO"));
    }

    @Test
    public void criarModalComCodigoInexistenteLancaExcecao() {
        FabricaDeCodigos fabrica = new FabricaDeCodigos();

        try {
            fabrica.criarModal("ZZZ");
            fail("criarModal(\"ZZZ\") deveria lançar IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertEquals("Codigo de modal inexistente: ZZZ", e.getMessage());
        }
    }

    @Test
    public void criarPerfilComCodigoInexistenteLancaExcecao() {
        FabricaDeCodigos fabrica = new FabricaDeCodigos();

        try {
            fabrica.criarPerfil("ZZZ");
            fail("criarPerfil(\"ZZZ\") deveria lançar IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertEquals("Codigo de perfil inexistente: ZZZ", e.getMessage());
        }
    }
}
