package br.edu.ifsp.logitech.testes;

import br.edu.ifsp.logitech.model.calculo.Aereo;
import br.edu.ifsp.logitech.model.calculo.Aquaviario;
import br.edu.ifsp.logitech.model.calculo.Ecologico;
import br.edu.ifsp.logitech.model.calculo.Economico;
import br.edu.ifsp.logitech.model.calculo.Modal;
import br.edu.ifsp.logitech.model.calculo.Rapido;
import br.edu.ifsp.logitech.model.calculo.Rodoviario;
import br.edu.ifsp.logitech.model.calculo.interfaces.Perfil;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PerfilTest {
    private static final double TOLERANCIA = 1e-9;
    // Os valores finais do gabarito estão arredondados para 2 casas, e o arredondamento é do T29.
    // Sem arredondar, o valor calculado fica a menos de meio centavo do gabarito.
    private static final double TOLERANCIA_DUAS_CASAS = 0.005;
    private static final double BASE = 100;

    @Test
    public void economicoNaBaseCem() {
        Perfil perfil = new Economico();

        assertEquals(85, perfil.aplicarFrete(BASE), TOLERANCIA);
        assertEquals(125, perfil.aplicarTempo(BASE), TOLERANCIA);
        assertEquals(100, perfil.aplicarCo2(BASE), TOLERANCIA);
    }

    @Test
    public void rapidoNaBaseCem() {
        Perfil perfil = new Rapido();

        assertEquals(140, perfil.aplicarFrete(BASE), TOLERANCIA);
        assertEquals(80, perfil.aplicarTempo(BASE), TOLERANCIA);
        assertEquals(115, perfil.aplicarCo2(BASE), TOLERANCIA);
    }

    @Test
    public void ecologicoNaBaseCem() {
        Perfil perfil = new Ecologico();

        assertEquals(110, perfil.aplicarFrete(BASE), TOLERANCIA);
        assertEquals(110, perfil.aplicarTempo(BASE), TOLERANCIA);
        assertEquals(70, perfil.aplicarCo2(BASE), TOLERANCIA);
    }

    @Test
    public void gabaritoRodoviarioEconomico() {
        Modal modal = new Rodoviario();
        Perfil perfil = new Economico();

        assertEquals(1445.00, perfil.aplicarFrete(modal.freteBase(500, 1000)), TOLERANCIA_DUAS_CASAS);
        assertEquals(23.33, perfil.aplicarTempo(modal.tempoBase(1000)), TOLERANCIA_DUAS_CASAS);
        assertEquals(31.00, perfil.aplicarCo2(modal.co2Base(500, 1000)), TOLERANCIA_DUAS_CASAS);
    }

    @Test
    public void gabaritoAereoRapido() {
        Modal modal = new Aereo();
        Perfil perfil = new Rapido();

        assertEquals(7350.00, perfil.aplicarFrete(modal.freteBase(500, 1000)), TOLERANCIA_DUAS_CASAS);
        assertEquals(5.80, perfil.aplicarTempo(modal.tempoBase(1000)), TOLERANCIA_DUAS_CASAS);
        assertEquals(346.15, perfil.aplicarCo2(modal.co2Base(500, 1000)), TOLERANCIA_DUAS_CASAS);
    }

    @Test
    public void gabaritoAquaviarioEcologico() {
        Modal modal = new Aquaviario();
        Perfil perfil = new Ecologico();

        assertEquals(2425.50, perfil.aplicarFrete(modal.freteBase(2000, 3000)), TOLERANCIA_DUAS_CASAS);
        assertEquals(136.40, perfil.aplicarTempo(modal.tempoBase(3000)), TOLERANCIA_DUAS_CASAS);
        assertEquals(67.20, perfil.aplicarCo2(modal.co2Base(2000, 3000)), TOLERANCIA_DUAS_CASAS);
    }

    @Test
    public void milQuilosExatosSemSobretaxaComEconomico() {
        Modal modal = new Rodoviario();
        Perfil perfil = new Economico();

        assertEquals(467.50, perfil.aplicarFrete(modal.freteBase(1000, 100)), TOLERANCIA_DUAS_CASAS);
        assertEquals(4.58, perfil.aplicarTempo(modal.tempoBase(100)), TOLERANCIA_DUAS_CASAS);
        assertEquals(6.20, perfil.aplicarCo2(modal.co2Base(1000, 100)), TOLERANCIA_DUAS_CASAS);
    }

    @Test
    public void acimaDeMilQuilosComSobretaxaComEconomico() {
        Modal modal = new Rodoviario();
        Perfil perfil = new Economico();

        assertEquals(491.23, perfil.aplicarFrete(modal.freteBase(1001, 100)), TOLERANCIA_DUAS_CASAS);
        assertEquals(4.58, perfil.aplicarTempo(modal.tempoBase(100)), TOLERANCIA_DUAS_CASAS);
        assertEquals(6.21, perfil.aplicarCo2(modal.co2Base(1001, 100)), TOLERANCIA_DUAS_CASAS);
    }

    @Test
    public void sobretaxaComDistanciaZeroComEconomico() {
        Modal modal = new Aquaviario();
        Perfil perfil = new Economico();

        assertEquals(267.75, perfil.aplicarFrete(modal.freteBase(2000, 0)), TOLERANCIA_DUAS_CASAS);
        assertEquals(30.00, perfil.aplicarTempo(modal.tempoBase(0)), TOLERANCIA_DUAS_CASAS);
        assertEquals(0.00, perfil.aplicarCo2(modal.co2Base(2000, 0)), TOLERANCIA_DUAS_CASAS);
    }
}
