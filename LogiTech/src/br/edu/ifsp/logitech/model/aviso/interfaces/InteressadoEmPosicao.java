package br.edu.ifsp.logitech.model.aviso.interfaces;

import br.edu.ifsp.logitech.model.aviso.Aviso;

// 2.2.4: quem assina recebe só os avisos de mudança de posição (o SMS por região do cenário 4 entra por aqui).
public interface InteressadoEmPosicao {
    void posicaoMudou(Aviso aviso);
}
