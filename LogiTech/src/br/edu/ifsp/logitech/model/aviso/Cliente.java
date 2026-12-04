package br.edu.ifsp.logitech.model.aviso;

import br.edu.ifsp.logitech.model.aviso.interfaces.InteressadoEmStatus;

import java.util.ArrayList;
import java.util.List;

// 2.2.4: uma mensagem por mudança de status. Texto decidido no T32: "Encomenda 1: status EM_TRANSITO".
public class Cliente implements InteressadoEmStatus {
    private List<String> mensagens = new ArrayList<>();

    @Override
    public void statusMudou(Aviso aviso) {
        this.mensagens.add("Encomenda " + aviso.getId() + ": status " + aviso.getStatus().getNome());
    }

    public List<String> getMensagens() {
        return new ArrayList<>(this.mensagens);
    }
}
