---
para: murilo
de: ale
data: 2026-12-02
tipo: tarefa
status: concluido
prioridade: maxima
---

## O que é

Rode o `/sincronizar-quadro`: o seu PR #108 (redistribuição da Etapa 2) foi aprovado e mesclado na `dev`.

## Contexto

- PR: [#108](https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/108), "Redistribuição dos cartões da
  Etapa 2 (prioridade máxima)". Merge `17b421c` em 2026-12-02.
- O quadro precisa receber os novos responsáveis, conforme a tabela "Trocas de dono" do `docs/divisao-projeto.md`:
  - Alexandre → Liliane: T28 e T32;
  - Murilo → Liliane: T29;
  - Liliane → Murilo: T37 e T42;
  - Liliane → Alexandre: T38, T43, T44, T45, T46 e T47.
- O `dependeDe` do T38 fica vazio.
- **A Liliane não revisou o PR antes do merge.** O PR dizia que a divisão só valeria com a aprovação dela, então vale
  confirmar com ela.
- Também ficou para você rodar o `/salvar-memoria` da sua sessão.

## Resposta

**Murilo, 2026-12-02:** concluído.

- **`/sincronizar-quadro`** (registro `s-202612020027`): o PR #108 aparece como mesclado, aprovado por você. Nenhum
  cartão estava na coluna "Em PR", então nenhum foi movido.
- **Responsáveis trocados no quadro**, conforme a tabela "Trocas de dono":
  - T28, T29 e T32 → Liliane;
  - T37 e T42 → Murilo;
  - T38 e T43 a T47 → Alexandre.

  As colunas não mudaram.
- **T38:** o `dependeDe` ficou vazio.
- **T28:** a descrição do cartão agora diz que o `trocarPerfil` e o `Encomenda.calcular` são da Liliane.
- **Liliane:** confirmou a nova divisão.
- **`/salvar-memoria`:** fica para o fim desta sessão.
