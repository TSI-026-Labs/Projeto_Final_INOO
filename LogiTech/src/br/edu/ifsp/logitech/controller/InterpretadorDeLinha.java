package br.edu.ifsp.logitech.controller;

import br.edu.ifsp.logitech.model.calculo.Modal;
import br.edu.ifsp.logitech.model.calculo.interfaces.Perfil;
import br.edu.ifsp.logitech.model.lote.Rejeicao;
import br.edu.ifsp.logitech.model.transporte.Encomenda;

// Passos 3 a 6 da 6.1: separa os campos e valida na ordem da RN 6, parando no primeiro motivo.
// Nenhuma exceção sai daqui: a linha inválida volta como uma LinhaInterpretada com a Rejeicao.
public class InterpretadorDeLinha {
    private static final int MANTER_CAMPOS_VAZIOS = -1;
    private static final int NUMERO_DE_CAMPOS = 7;
    private static final String PREFIXO_LINHA = "LINHA";

    private static final int CAMPO_ID = 0;
    private static final int CAMPO_MODAL = 1;
    private static final int CAMPO_PESO = 2;
    private static final int CAMPO_DISTANCIA = 3;
    private static final int CAMPO_ORIGEM = 4;
    private static final int CAMPO_DESTINO = 5;
    private static final int CAMPO_PERFIL = 6;

    private static final String MOTIVO_FORMATO = "formato invalido";
    private static final String MOTIVO_CODIGO = "codigo inexistente";
    private static final String MOTIVO_ROTA = "rota invalida";
    private static final String MOTIVO_PESO = "peso invalido";
    private static final String MOTIVO_DISTANCIA = "distancia invalida";
    private static final String MOTIVO_CAPACIDADE = "capacidade excedida";

    private FabricaDeCodigos fabrica;

    public InterpretadorDeLinha() {
        this.fabrica = new FabricaDeCodigos();
    }

    public LinhaInterpretada interpretar(String linha, int numeroFisico) {
        if (linha.trim().isEmpty()) {
            return new LinhaInterpretada();
        }

        // O separador ";" só aparece aqui (4.2 e 7.12).
        // O -1 mantém os campos vazios do fim: "...;ECONOMICO;" tem 8 campos.
        String[] campos = linha.split(";", MANTER_CAMPOS_VAZIOS);
        for (int i = 0; i < campos.length; i++) {
            campos[i] = campos[i].trim();
        }

        // O ID vale mesmo com o número de campos errado (6.1, passo 4).
        boolean idInteiro = this.ehInteiro(campos[CAMPO_ID]);
        int id = 0;
        String identificador = PREFIXO_LINHA + numeroFisico;
        if (idInteiro) {
            id = Integer.parseInt(campos[CAMPO_ID]);
            identificador = String.valueOf(id);
        }

        if (campos.length != NUMERO_DE_CAMPOS
                || !idInteiro
                || !this.ehNumeroFinito(campos[CAMPO_PESO])
                || !this.ehNumeroFinito(campos[CAMPO_DISTANCIA])) {
            return this.rejeitar(identificador, MOTIVO_FORMATO);
        }

        String codigoModal = campos[CAMPO_MODAL];
        String codigoPerfil = campos[CAMPO_PERFIL];
        if (!this.fabrica.existeModal(codigoModal) || !this.fabrica.existePerfil(codigoPerfil)) {
            return this.rejeitar(identificador, MOTIVO_CODIGO);
        }

        String origem = campos[CAMPO_ORIGEM];
        String destino = campos[CAMPO_DESTINO];
        if (origem.isEmpty() || destino.isEmpty()) {
            return this.rejeitar(identificador, MOTIVO_ROTA);
        }

        double peso = Double.parseDouble(campos[CAMPO_PESO]);
        if (peso <= 0) {
            return this.rejeitar(identificador, MOTIVO_PESO);
        }

        double distancia = Double.parseDouble(campos[CAMPO_DISTANCIA]);
        if (distancia < 0) {
            return this.rejeitar(identificador, MOTIVO_DISTANCIA);
        }

        Modal modal = this.fabrica.criarModal(codigoModal);
        if (modal.excedeCapacidade(peso)) {
            return this.rejeitar(identificador, MOTIVO_CAPACIDADE);
        }

        Perfil perfil = this.fabrica.criarPerfil(codigoPerfil);
        Encomenda encomenda = new Encomenda(id, modal, peso, distancia, origem, destino, perfil);
        return new LinhaInterpretada(encomenda);
    }

    private LinhaInterpretada rejeitar(String identificador, String motivo) {
        return new LinhaInterpretada(new Rejeicao(identificador, motivo));
    }

    private boolean ehInteiro(String texto) {
        try {
            Integer.parseInt(texto);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // NaN e Infinity passam no parseDouble, mas não são números finitos (6.1).
    private boolean ehNumeroFinito(String texto) {
        try {
            return Double.isFinite(Double.parseDouble(texto));
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
