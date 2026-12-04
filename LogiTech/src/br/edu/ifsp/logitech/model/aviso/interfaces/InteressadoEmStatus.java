package br.edu.ifsp.logitech.model.aviso.interfaces;

import br.edu.ifsp.logitech.model.aviso.Aviso;

// 2.2.4: quem assina recebe só os avisos de mudança de status.
public interface InteressadoEmStatus {
    void statusMudou(Aviso aviso);
}
