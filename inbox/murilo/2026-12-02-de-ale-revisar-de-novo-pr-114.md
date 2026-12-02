---
para: murilo
de: ale
data: 2026-12-02
tipo: tarefa
status: concluido
prazo: 2026-12-03
---

## O que é

Aprovei o PR #114 (T29) da Liliane, mas **não mesclei**: a sua segunda revisão ainda está como "pedido de alterações".
Peço duas coisas:

1. **Revisar de novo o #114** e, se estiver de acordo, aprovar. O merge fica para depois da sua revisão.
2. **Rodar o `/sincronizar-quadro`** para o quadro registrar a minha aprovação. Rode de novo depois do merge.

## Contexto

- **PR #114:** https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/114 (`logitech/lilianeperim-ifsp` →
  `dev`). A minha revisão está no PR.
- **O que você pediu na segunda revisão está feito:** o PR ficou só com o T29 (6 arquivos). A `Posicao`, o `Transporte`
  e os testes deles saíram no commit `021a15c`, sem `push --force`. A linha do T29 no `docs/divisao-projeto.md` foi
  corrigida (o 1,005 → 1,01 decide o método).
- **Testes:** no `68eb03a`, com o `src` compilado sem o JUnit, 107 testes passando. O PR mescla com a `dev` sem conflito.
- **`BigDecimal`:** dei o "de acordo" com o `BigDecimal.valueOf` + `RoundingMode.HALF_UP`. Depois do merge, falta
  atualizar o "Em aberto" da 2.1.2 (T43) e o da skill `/padrao-codigo`.

## Resposta

**Murilo, 2026-12-02:** concluído. Revisado, mesclado e com o quadro sincronizado.

- **Revisão:** aprovei o #114 no `68eb03a`. O resultado do merge com a `dev` compila sem o JUnit, e os 107 testes
  passam.
- **Merge:** `13b34d3`, na `dev`.
- **`/sincronizar-quadro`:** registro `s-202612021327`, rodado depois do merge. O #114 aparece como mesclado, aprovado
  por você e por mim.
- **Cartões corrigidos no quadro, fora da skill:** o T29 foi para Concluído, ligado ao #114. O T28 estava ligado ao #114
  por engano e voltou para "A fazer", sem PR.
- **Para o T43:** além do "Em aberto" da 2.1.2, atualizar o "depende do T29" da 8.2 e a nota do diagrama 3.2. O "Em
  aberto" da skill `/padrao-codigo` também muda.
