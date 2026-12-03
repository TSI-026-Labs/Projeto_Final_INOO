package br.edu.ifsp.logitech.model.aviso;

import br.edu.ifsp.logitech.model.aviso.interfaces.InteressadoEmStatus;

// 2.2.4 e RN 8: soma o CO₂ das entregas. Quem diz se o aviso conta é o próprio status, sem testar qual status é
// (hoje só Entregue responde sim; o Cancelado do cenário 7 herda o "não" e a auditoria não muda).
public class AuditoriaAmbiental implements InteressadoEmStatus {
    private double co2Auditado;

    @Override
    public void statusMudou(Aviso aviso) {
        if (aviso.getStatus().contaParaAuditoria()) {
            this.co2Auditado += aviso.getCo2();
        }
    }

    public double getCo2Auditado() {
        return this.co2Auditado;
    }
}
