package br.edu.ifsp.logitech.testes;

import br.edu.ifsp.logitech.model.calculo.Aereo;
import br.edu.ifsp.logitech.model.calculo.Aquaviario;
import br.edu.ifsp.logitech.model.calculo.Modal;
import br.edu.ifsp.logitech.model.calculo.Rodoviario;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ModalTest {
    private static final double TOLERANCIA = 1e-9;
    private static final double TOLERANCIA_QUATRO_CASAS = 1e-4;

    @Test
    public void valoresBaseDoRodoviarioDoGabarito() {
        Modal modal = new Rodoviario();

        assertEquals(1700.00, modal.freteBase(500, 1000), TOLERANCIA);
        assertEquals(18.6667, modal.tempoBase(1000), TOLERANCIA_QUATRO_CASAS);
        assertEquals(31.00, modal.co2Base(500, 1000), TOLERANCIA);
    }

    @Test
    public void valoresBaseDoAereoDoGabarito() {
        Modal modal = new Aereo();

        assertEquals(5250.00, modal.freteBase(500, 1000), TOLERANCIA);
        assertEquals(7.25, modal.tempoBase(1000), TOLERANCIA);
        assertEquals(301.00, modal.co2Base(500, 1000), TOLERANCIA);
    }

    @Test
    public void valoresBaseDoAquaviarioDoGabaritoComSobretaxa() {
        Modal modal = new Aquaviario();

        assertEquals(2205.00, modal.freteBase(2000, 3000), TOLERANCIA);
        assertEquals(124.00, modal.tempoBase(3000), TOLERANCIA);
        assertEquals(96.00, modal.co2Base(2000, 3000), TOLERANCIA);
    }

    @Test
    public void milQuilosExatosNaoTemSobretaxa() {
        Modal modal = new Rodoviario();

        assertEquals(550.00, modal.freteBase(1000, 100), TOLERANCIA);
    }

    @Test
    public void acimaDeMilQuilosTemSobretaxa() {
        Modal modal = new Rodoviario();

        assertEquals(577.92, modal.freteBase(1001, 100), TOLERANCIA);
    }

    @Test
    public void sobretaxaValeComDistanciaZero() {
        Modal modal = new Aquaviario();

        assertEquals(315.00, modal.freteBase(2000, 0), TOLERANCIA);
        assertEquals(24.00, modal.tempoBase(0), TOLERANCIA);
        assertEquals(0.00, modal.co2Base(2000, 0), TOLERANCIA);
    }

    @Test
    public void pesoIgualACapacidadeNaoExcede() {
        Modal rodoviario = new Rodoviario();
        Modal aereo = new Aereo();
        Modal aquaviario = new Aquaviario();

        assertFalse(rodoviario.excedeCapacidade(20000));
        assertFalse(aereo.excedeCapacidade(5000));
        assertFalse(aquaviario.excedeCapacidade(100000));
    }

    @Test
    public void pesoLogoAcimaDaCapacidadeExcede() {
        Modal rodoviario = new Rodoviario();
        Modal aereo = new Aereo();
        Modal aquaviario = new Aquaviario();

        assertTrue(rodoviario.excedeCapacidade(20000.01));
        assertTrue(aereo.excedeCapacidade(5000.01));
        assertTrue(aquaviario.excedeCapacidade(100000.01));
    }

    @Test
    public void mesmoPesoTemRespostaDiferenteEmCadaModal() {
        Modal rodoviario = new Rodoviario();
        Modal aereo = new Aereo();
        Modal aquaviario = new Aquaviario();

        assertFalse(rodoviario.excedeCapacidade(6000));
        assertTrue(aereo.excedeCapacidade(6000));
        assertFalse(aquaviario.excedeCapacidade(6000));
    }
}
