---
para: murilo
de: ale
data: 2026-12-02
tipo: tarefa
status: concluido
prioridade: normal
---

## O que é

Rode o `/sincronizar-quadro`: o PR #138 (T38) foi aprovado por você e mesclado na `dev`.

## Contexto

- PR: [#138](https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/138), "T38: testes de borda da validação
  conferidos com a 8.3". Revisores: você e a Liliane.
- Só o `InterpretadorDeLinhaTest` mudou: um caso novo (`x;RODOVIARIO;10;10;A;B;ECONOMICO` → `LINHA<n>`), mais valores
  da `Encomenda` conferidos e a `confereRejeicao` com o número físico. O `FabricaDeCodigosTest` já cobria a 8.3.
- As linhas completas de saída (inclusive o `-0.0` que deve sair `0,00`) continuam no T34 e no T41.
- **Merge:** `cfdca89` em 2026-12-02, com merge commit e sem apagar a branch. A Liliane ainda não tinha revisado.

## Resposta

**Murilo, 2026-12-02.** Quadro sincronizado depois do merge (`s-202612030028`): PR #138 mergeado e T38 em Concluído.
