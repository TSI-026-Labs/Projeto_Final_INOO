package br.edu.ifsp.logitech.controller;

import br.edu.ifsp.logitech.model.calculo.Aereo;
import br.edu.ifsp.logitech.model.calculo.Aquaviario;
import br.edu.ifsp.logitech.model.calculo.Ecologico;
import br.edu.ifsp.logitech.model.calculo.Economico;
import br.edu.ifsp.logitech.model.calculo.Modal;
import br.edu.ifsp.logitech.model.calculo.Rapido;
import br.edu.ifsp.logitech.model.calculo.Rodoviario;
import br.edu.ifsp.logitech.model.calculo.interfaces.Perfil;

import java.util.ArrayList;
import java.util.List;

// Único lugar que compara o código de modal ou de perfil (2.2.6). Um modal ou perfil novo é uma linha no construtor.
public class FabricaDeCodigos {
    private static final int NAO_ENCONTRADO = -1;

    private List<CodigoDeModal> modais = new ArrayList<>();
    private List<CodigoDePerfil> perfis = new ArrayList<>();

    public FabricaDeCodigos() {
        this.modais.add(new CodigoDeModal("RODOVIARIO", new Rodoviario()));
        this.modais.add(new CodigoDeModal("AEREO", new Aereo()));
        this.modais.add(new CodigoDeModal("AQUAVIARIO", new Aquaviario()));

        this.perfis.add(new CodigoDePerfil("ECONOMICO", new Economico()));
        this.perfis.add(new CodigoDePerfil("RAPIDO", new Rapido()));
        this.perfis.add(new CodigoDePerfil("ECOLOGICO", new Ecologico()));
    }

    public boolean existeModal(String codigo) {
        return this.indiceDoModal(codigo) != NAO_ENCONTRADO;
    }

    public boolean existePerfil(String codigo) {
        return this.indiceDoPerfil(codigo) != NAO_ENCONTRADO;
    }

    // Pré-condição: existeModal(codigo) devolveu true. A exceção denuncia um uso errado da fábrica (6.1).
    public Modal criarModal(String codigo) {
        int indice = this.indiceDoModal(codigo);
        if (indice == NAO_ENCONTRADO) {
            throw new IllegalArgumentException("Codigo de modal inexistente: " + codigo);
        }
        return this.modais.get(indice).getModal();
    }

    // Pré-condição: existePerfil(codigo) devolveu true. A exceção denuncia um uso errado da fábrica (6.1).
    public Perfil criarPerfil(String codigo) {
        int indice = this.indiceDoPerfil(codigo);
        if (indice == NAO_ENCONTRADO) {
            throw new IllegalArgumentException("Codigo de perfil inexistente: " + codigo);
        }
        return this.perfis.get(indice).getPerfil();
    }

    // Compara com equals: o código diferencia maiúsculas de minúsculas (RN 4).
    private int indiceDoModal(String codigo) {
        for (int i = 0; i < this.modais.size(); i++) {
            if (this.modais.get(i).getCodigo().equals(codigo)) {
                return i;
            }
        }
        return NAO_ENCONTRADO;
    }

    private int indiceDoPerfil(String codigo) {
        for (int i = 0; i < this.perfis.size(); i++) {
            if (this.perfis.get(i).getCodigo().equals(codigo)) {
                return i;
            }
        }
        return NAO_ENCONTRADO;
    }
}
