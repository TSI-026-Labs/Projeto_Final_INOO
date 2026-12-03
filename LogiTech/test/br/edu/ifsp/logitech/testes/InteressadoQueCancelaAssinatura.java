package br.edu.ifsp.logitech.testes;

import br.edu.ifsp.logitech.model.aviso.Aviso;
import br.edu.ifsp.logitech.model.aviso.interfaces.InteressadoEmStatus;
import br.edu.ifsp.logitech.model.transporte.Transporte;

// Interessado só para o TransporteTest: cancela a própria assinatura dentro do statusMudou (6.3, decisão 6).
public class InteressadoQueCancelaAssinatura implements InteressadoEmStatus {
    private Transporte transporte;
    private int avisosRecebidos;

    public InteressadoQueCancelaAssinatura(Transporte transporte) {
        this.transporte = transporte;
    }

    @Override
    public void statusMudou(Aviso aviso) {
        this.avisosRecebidos++;
        this.transporte.removerInteressadoEmStatus(this);
    }

    public int getAvisosRecebidos() {
        return this.avisosRecebidos;
    }
}
