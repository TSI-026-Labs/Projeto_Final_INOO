package br.edu.ifsp.logitech.model.aviso;

import br.edu.ifsp.logitech.model.aviso.interfaces.InteressadoEmPosicao;
import br.edu.ifsp.logitech.model.aviso.interfaces.InteressadoEmStatus;

import java.util.ArrayList;
import java.util.List;

// 2.2.4: uma linha de log por aviso, de status ou de posição. Texto decidido no T32:
// STATUS | encomenda 1 | EM_TRANSITO | posicao -23.5, -46.6   (ou "sem posicao" quando ainda não há posição)
// As coordenadas são concatenadas como double, então o texto não depende do Locale da máquina.
public class CentralDeControle implements InteressadoEmStatus, InteressadoEmPosicao {
    private static final String EVENTO_STATUS = "STATUS";
    private static final String EVENTO_POSICAO = "POSICAO";
    private static final String SEPARADOR = " | ";

    private List<String> log = new ArrayList<>();

    @Override
    public void statusMudou(Aviso aviso) {
        this.log.add(this.montarLinha(EVENTO_STATUS, aviso));
    }

    @Override
    public void posicaoMudou(Aviso aviso) {
        this.log.add(this.montarLinha(EVENTO_POSICAO, aviso));
    }

    // O formato da linha fica escrito uma vez só, para os dois tipos de evento.
    private String montarLinha(String evento, Aviso aviso) {
        return evento + SEPARADOR + "encomenda " + aviso.getId() + SEPARADOR + aviso.getStatus().getNome()
                + SEPARADOR + this.descreverPosicao(aviso);
    }

    // 3.7, item 2: pergunta temPosicao() antes de ler a posição, em vez de receber um null.
    private String descreverPosicao(Aviso aviso) {
        if (!aviso.temPosicao()) {
            return "sem posicao";
        }
        return "posicao " + aviso.getPosicao().getLatitude() + ", " + aviso.getPosicao().getLongitude();
    }

    public List<String> getLog() {
        return new ArrayList<>(this.log);
    }
}
