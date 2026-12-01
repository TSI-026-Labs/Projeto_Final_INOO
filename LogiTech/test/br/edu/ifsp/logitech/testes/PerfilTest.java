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
    public void perfilAplicadoAoValorBaseDeCadaModalDoGabarito() {
        Modal rodoviario = new Rodoviario();
        Modal aereo = new Aereo();
        Modal aquaviario = new Aquaviario();
        Perfil economico = new Economico();
        Perfil rapido = new Rapido();
        Perfil ecologico = new Ecologico();

        assertEquals(1445.00, economico.aplicarFrete(rodoviario.freteBase(500, 1000)), TOLERANCIA);
        assertEquals(7350.00, rapido.aplicarFrete(aereo.freteBase(500, 1000)), TOLERANCIA);
        assertEquals(5.80, rapido.aplicarTempo(aereo.tempoBase(1000)), TOLERANCIA);
        assertEquals(2425.50, ecologico.aplicarFrete(aquaviario.freteBase(2000, 3000)), TOLERANCIA);
        assertEquals(67.20, ecologico.aplicarCo2(aquaviario.co2Base(2000, 3000)), TOLERANCIA);
    }
}
