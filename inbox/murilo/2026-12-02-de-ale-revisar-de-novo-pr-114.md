---
para: murilo
de: ale
data: 2026-12-02
tipo: tarefa
status: pendente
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
